# ملف الشرح – أنماط التصميم في نظام إدارة الطلبات

## 1. State – إدارة حالة الطلب
**أين:** الحزمة `order`: الواجهة `OrderState`، الكلاس المجرد `BaseOrderState`، والحالات `PendingState`، `PaidState`، `ShippedState`، `DeliveredState`، `CancelledState`. الكلاس `Order` هو الـ Context: يحتفظ بالحالة الحالية ويفوّض إليها `pay()`، `ship()`، `deliver()`، `cancel()`.

**لماذا / ما المشكلة:** سلوك الطلب يعتمد كلياً على حالته (لا يمكن شحن طلب غير مدفوع، ولا إلغاء طلب تم شحنه). لو كُتب ذلك داخل `Order` لاحتجنا `switch` على الحالة داخل كل عملية، وأي حالة جديدة تعني تعديل كل هذه الشروط. مع State كل حالة تعرف فقط ما هو مسموح لها وإلى أين تنتقل. `BaseOrderState` يرفض كل العمليات افتراضياً (يطبع `[ERROR] ... Transition refused` ويُبقي الحالة كما هي)، وكل حالة تعيد تعريف العمليات المسموحة فقط:
Pending → (pay) Paid → (ship) Shipped → (deliver) Delivered، والإلغاء مسموح فقط من Pending و Paid (مع استرجاع المبلغ). الدالة `setState` بصلاحية package حتى لا يغيّر أحد من الخارج الحالة مباشرة.

## 2. Strategy – اختيار طريقة الدفع
**أين:** الحزمة `payment`: الواجهة `PaymentStrategy` بالدالة `pay(double amount)`، والتنفيذات `CardPayment` (ترفض المبلغ إذا تجاوز حد البطاقة)، `CashOnDelivery` (تضيف رسوم 5$)، و `PayPalAdapter`. الـ Context هو `Order` عبر الحقل `paymentStrategy` والدالة `setPaymentStrategy(...)`.

**لماذا / ما المشكلة:** عندنا عدة خوارزميات دفع، والعميل يختار بينها وقت التشغيل، ويجب إضافة طرق جديدة لاحقاً. الكود الذي ينفّذ الدفع (`PendingState.pay`) يستدعي فقط `order.getPaymentStrategy().pay(amount)` دون أي `if/else` أو `switch` على نوع الطريقة. حتى في `Main` الاختيار يتم من `Map` تربط رقم الخيار بمصنع (Supplier) للاستراتيجية بدلاً من `switch`. إضافة طريقة جديدة = كلاس جديد + سطر في الـ Map (مبدأ Open/Closed).
**تجربة التبديل:** في السيناريو 3 طلب Laptop بقيمة 1200$: بالبطاقة تُرفض (الحد 1000$) ويبقى الطلب PENDING، ثم نبدّل لنفس الطلب إلى PayPal فينجح الدفع وينتقل إلى PAID ثم SHIPPED.

## 3. Adapter – مكتبة PayPal الخارجية
**أين:** `ExternalPayPalLib` (الـ Adaptee) واجهتها `String makeTransaction(double value, String currency)` وتُرجع `"SUCCESS:PP-1001"` أو `"FAILURE:..."`، ولا يجوز تعديلها. `PayPalAdapter` (الـ Adapter) يطبّق `PaymentStrategy` (الـ Target)، ويحتوي داخله كائن من المكتبة.

**لماذا / ما المشكلة:** نظامنا يتوقع `boolean pay(double amount)` بينما المكتبة تعمل بطريقة مختلفة (عملة كمعامل إضافي ونتيجة نصية). الـ Adapter يترجم الاستدعاء (يمرر `"USD"`) ويترجم النتيجة (`startsWith("SUCCESS")` → `true/false`). بذلك تصبح PayPal استراتيجية ثالثة عادية، ولا يعرف `Order` ولا `CheckoutFacade` أنها تمر عبر Adapter.

## 4. Decorator – Logging و Caching لخدمة الطلبات
**أين:** الحزمة `orderservice`: الواجهة `OrderService` (Component)، الخدمة الأصلية `InMemoryOrderService`، الكلاس المجرد `OrderServiceDecorator` الذي يطبّق `OrderService` ويغلّف `OrderService` آخر، والـ Decorators: `LoggingOrderService` و `CachingOrderService`. التركيب في `Main`:
`new LoggingOrderService(new CachingOrderService(new InMemoryOrderService()))`.

**لماذا / ما المشكلة:** المطلوب إضافة Logging و Caching دون تعديل الكلاس الأصلي. الوراثة كانت ستُنتج كلاسات لكل تركيبة (Logging فقط، Caching فقط، الاثنين…). مع Decorator كل ميزة طبقة مستقلة نركّبها بأي ترتيب وقت التشغيل، والعميل يرى `OrderService` فقط. في المخرجات: أول `findOrder` يعطي `[CACHE] MISS` ويقرأ من التخزين، والثاني `[CACHE] HIT` دون لمس التخزين، وكل استدعاء يُسجَّل بـ `[LOG hh:mm:ss]`.

## 5. Facade – عملية الشراء
**أين:** الحزمة `checkout`: الخدمات `InventoryService`، `ShippingService`، `NotificationService`، والـ Facade `CheckoutFacade` بدالة واحدة `placeOrder(order)`.

**لماذا / ما المشكلة:** الشراء يحتاج تنسيق عدة خدمات بترتيب صحيح: فحص المخزون ← الدفع (عبر الـ PaymentStrategy المختارة، من خلال حالة الطلب) ← حجز المخزون ← الشحن ← الإشعار، مع تحديث حالة الطلب إلى SHIPPED. لو قام `Main` بذلك لأصبح مرتبطاً بكل الخدمات وتفاصيلها. الـ Facade يخفي هذا التعقيد: `Main` يستدعي `checkout.placeOrder(current)` مرة واحدة فقط (الخيار 9). وعند الفشل (منتج غير متوفر أو دفع مرفوض) يتوقف عند الخطوة المناسبة ويرسل إشعاراً، والطلب يبقى PENDING.

## 6. الفرق بين Strategy و Adapter في مشروعنا
| | Strategy | Adapter |
|---|---|---|
| **الهدف** | تبديل **الخوارزمية** (طريقة الدفع) وقت التشغيل | **تحويل واجهة** غير متوافقة إلى الواجهة المتوقعة |
| **المشكلة** | عدة طرق دفع لها نفس الواجهة ونريد الاختيار بينها دون شروط | مكتبة PayPal جاهزة ولا يمكن تعديلها وواجهتها مختلفة |
| **الكلاسات** | `PaymentStrategy` + `CardPayment` / `CashOnDelivery` / `PayPalAdapter`، والـ Context هو `Order` | `PayPalAdapter` (Adapter) ← `ExternalPayPalLib` (Adaptee)، والـ Target هو `PaymentStrategy` |
| **متى يُقرَّر** | وقت التشغيل بـ `setPaymentStrategy(...)` | وقت التصميم: الـ Adapter يغلّف المكتبة دائماً |
| **من يعرف به** | `Main` يختار الاستراتيجية | لا أحد: يُعامل كأي استراتيجية |

النمطان يعملان معاً: **Adapter** جعل PayPal *متوافقة* مع واجهة `PaymentStrategy`، و **Strategy** هو الذي *يستخدم* هذه الواجهة لتبديل طرق الدفع. Strategy يتعامل مع "أي خوارزمية نستخدم؟"، أما Adapter فيتعامل مع "كيف نجعل كلاساً موجوداً يتكلم بواجهتنا؟".
