# نظام إدارة الطلبات

تطبيق سطر أوامر بسيط مكتوب بلغة **Java** لمحاكاة دورة حياة طلبات متجر إلكتروني. يوضّح المشروع تطبيق خمسة أنماط تصميم: **State، Strategy، Adapter، Decorator، Facade**.

البيانات تجريبية ومحفوظة في الذاكرة فقط؛ لا يحتاج المشروع إلى قاعدة بيانات أو مكتبات خارجية.

## الفريق

**رقم المجموعة: 4**

| Full Name | Student ID 
| --- | --- | --- |
| Sidra Al-Muntaha Nidal Fathallah | 1723240409 
| Mohammad Aghyad Hossam Sabsabi | 1721141560 
| Sedra Khaled Yasin | 1722164919 
| Ahmad Hassan Al-Qalaih | 1722168362 
| Dunya Ghassan Hamada | 1723240420 


## المزايا

- إنشاء الطلبات واختيار المنتجات والكميات.
- تجربة الدفع بالبطاقة أو الدفع عند الاستلام أو PayPal.
- إدارة حالات الطلب والتحقق من الانتقالات المسموحة.
- تنفيذ عملية شراء متكاملة عبر واجهة موحّدة.
- عرض الطلبات مع تسجيل العمليات وتخزين مؤقت بسيط.

## المتطلبات والتشغيل

- **JDK 17 أو أحدث**.
- Windows أو Linux أو macOS.

شغّل الأمر من مجلد المشروع؛ سيُترجم ملفات Java ثم يبدأ التطبيق:

**Windows (PowerShell أو Command Prompt):**

```bat
.\run.bat
```

**Linux أو macOS:**

```sh
chmod +x run.sh
./run.sh
```

لا توجد حاجة إلى تثبيت اعتماديات إضافية.

## القائمة والعمليات

| الخيار | العملية |
|---|---|
| 1 | إنشاء طلب واختيار المنتج والكمية |
| 2 | اختيار طريقة الدفع |
| 3 | دفع قيمة الطلب |
| 4 | شحن الطلب |
| 5 | تسليم الطلب |
| 6 | إلغاء الطلب |
| 7 | عرض حالة طلب |
| 8 | الخروج |
| 9 | تنفيذ الشراء عبر `CheckoutFacade` |

طرق الدفع المتاحة: بطاقة مصرفية (حدّ تجريبي 1000$)، الدفع عند الاستلام (رسوم 5$)، وPayPal تجريبي.

## أنماط التصميم

| النمط | تطبيقه في المشروع | الغرض |
|---|---|---|
| **State** | `Order` وحالات الطلب في `src/order/` | تنظيم سلوك الطلب وانتقالاته بحسب حالته، ورفض العمليات غير المسموحة. |
| **Strategy** | `PaymentStrategy` وطرق الدفع في `src/payment/` | تبديل طريقة الدفع وقت التشغيل دون ربط منطق الطلب بنوع طريقة الدفع. |
| **Adapter** | `PayPalAdapter` و`ExternalPayPalLib` | تحويل واجهة مكتبة PayPal التجريبية لتتوافق مع `PaymentStrategy`. |
| **Decorator** | `LoggingOrderService` و`CachingOrderService` في `src/orderservice/` | إضافة التسجيل والتخزين المؤقت حول خدمة الطلبات دون تعديل الخدمة الأصلية. |
| **Facade** | `CheckoutFacade` في `src/checkout/` | تنسيق المخزون والدفع والشحن والإشعار خلف عملية شراء واحدة. |

تركيب Decorator المستخدم في التطبيق:

```java
new LoggingOrderService(
    new CachingOrderService(new InMemoryOrderService())
);
```

## مخطط UML

![مخطط أصناف نظام إدارة الطلبات](docs/uml_class_diagram.png)

لنسخة قابلة للتكبير، افتح [مخطط UML بصيغة SVG](docs/uml_class_diagram.svg).

## سيناريوهات التجربة

تتضمن الملفات التالية مدخلات جاهزة للتطبيق، كما تتوفر لقطات الشاشة ونصوص المخرجات في `docs/screenshots/`.

| السيناريو | ما يوضحه | المدخلات | لقطة الشاشة | المخرجات |
|---|---|---|---|---|
| البطاقة | شراء ناجح عبر Facade، ثم تسليم الطلب وعرضه | [1_card.txt](scenarios/1_card.txt) | [1_card.png](docs/screenshots/1_card.png) | [نص المخرجات](docs/screenshots/1_card_output.txt) |
| الدفع عند الاستلام | دورة الطلب من الإنشاء إلى التسليم | [2_cash_on_delivery.txt](scenarios/2_cash_on_delivery.txt) | [2_cash_on_delivery.png](docs/screenshots/2_cash_on_delivery.png) | [نص المخرجات](docs/screenshots/2_cash_on_delivery_output.txt) |
| PayPal وتبديل طريقة الدفع | رفض البطاقة ثم تبديل الطريقة إلى PayPal للطلب نفسه | [3_paypal_and_switch.txt](scenarios/3_paypal_and_switch.txt) | [3_paypal_and_switch.png](docs/screenshots/3_paypal_and_switch.png) | [نص المخرجات](docs/screenshots/3_paypal_and_switch_output.txt) |
| انتقالات غير صالحة | رفض بعض العمليات بحسب حالة الطلب، وتجربة نفاد المخزون | [4_invalid_transitions.txt](scenarios/4_invalid_transitions.txt) | [4_invalid_transitions.png](docs/screenshots/4_invalid_transitions.png) | [نص المخرجات](docs/screenshots/4_invalid_transitions_output.txt) |

لتشغيل ملف مدخلات بعد ترجمة المشروع، استخدم أحد الأوامر التالية من مجلد المشروع:

**Windows (PowerShell):**

```powershell
cmd /c "java -cp out app.Main < scenarios\1_card.txt"
```

**Linux أو macOS:**

```sh
java -cp out app.Main < scenarios/1_card.txt
```

استبدل `1_card` باسم السيناريو المطلوب. إذا لم يكن مجلد `out` موجودًا بعد، شغّل `run.bat` أو `./run.sh` أولًا لإعداد التطبيق.

## بنية المشروع

```text
src/
  app/          نقطة تشغيل التطبيق والقائمة
  checkout/     Facade وخدمات المخزون والشحن والإشعارات
  order/        الطلبات والكتالوج وحالات الطلب
  orderservice/ خدمات الطلبات والـ Decorators
  payment/      واجهة الدفع وطرق الدفع وPayPal Adapter
scenarios/      ملفات إدخال جاهزة للتجربة
docs/           مخطط UML ولقطات الشاشة ومخرجات السيناريوهات
run.bat         ترجمة وتشغيل على Windows
run.sh          ترجمة وتشغيل على Linux وmacOS
EXPLANATION.md  شرح تفصيلي لأنماط التصميم
```

## شرح الأنماط

لشرح تفصيلي لمواضع تطبيق كل نمط، والمشكلة التي يحلها، والفرق بين **Strategy** و**Adapter**، راجع [EXPLANATION.md](EXPLANATION.md).
