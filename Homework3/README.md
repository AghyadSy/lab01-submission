# Book API

**رقم المجموعة: 4**

| Full Name                        | Student ID |
| -------------------------------- | ---------- |
| Sidra Al-Muntaha Nidal Fathallah | 1723240409 |
| Mohammad Aghyad Hossam Sabsabi   | 1721141560 |
| Sedra Khaled Yasin               | 1722164919 |
| Ahmad Hassan Al-Qalaih           | 1722168362 |
| Dunya Ghassan Hamada             | 1723240420 |

---

REST API لإدارة الكتب بـ Java (Spring Boot + Maven)، يوضّح مبدأ الطبقات و CI و Docker.

## الطبقات

Controller → Service → Repository

| الطبقة     | الصنف                                       | المسؤولية                               |
| ---------- | ------------------------------------------- | --------------------------------------- |
| Controller | `BookController`                            | يستقبل طلب HTTP ويمرّره للـ Service فقط |
| Service    | `BookService` / `BookServiceImpl`           | قواعد العمل والتحقق                     |
| Repository | `BookRepository` / `InMemoryBookRepository` | تخزين الكتب في List داخل الذاكرة        |

الربط بين الطبقات عبر Interface وحقن الاعتمادية بالـ constructor، والـ Controller لا يصل إلى الـ Repository مباشرة.

## Endpoints

| الطلب                    | الوصف        | الاستجابة                                       |
| ------------------------ | ------------ | ----------------------------------------------- |
| `GET /api/books`         | عرض كل الكتب | 200                                             |
| `POST /api/books`        | إضافة كتاب   | 201، أو 400 مع رسالة إذا العنوان أو المؤلف فارغ |
| `DELETE /api/books/{id}` | حذف كتاب     | 204، أو 404 إذا غير موجود                       |

## خطوات التشغيل

المتطلبات: Docker Desktop.

```powershell
cd Homework3
docker compose up --build -d
```

ثم افتح: http://localhost:8080/api/books

للإيقاف: `docker compose down`.

>

## تجربة الـ API

بعد تشغيل التطبيق افتح PowerShell ونفّذ الأوامر التالية **بالترتيب**.

### على Windows PowerShell

```powershell
# عرض الكتب
curl.exe -i http://localhost:8080/api/books

# إضافة كتاب
'{"title":"Clean Code","author":"Robert Martin","isbn":"9780132350884","publishedYear":2008}' | curl.exe -i -X POST http://localhost:8080/api/books -H "Content-Type: application/json" -d "@-"

# عنوان فارغ (400)
'{"title":"","author":"Someone"}' | curl.exe -i -X POST http://localhost:8080/api/books -H "Content-Type: application/json" -d "@-"

# مؤلف فارغ (400)
'{"title":"Some Book","author":""}' | curl.exe -i -X POST http://localhost:8080/api/books -H "Content-Type: application/json" -d "@-"

# حذف كتاب
curl.exe -i -X DELETE http://localhost:8080/api/books/1

# حذف كتاب غير موجود (404)
curl.exe -i -X DELETE http://localhost:8080/api/books/999
```

### النتائج المتوقعة

| الأمر              | النتيجة                                                          |
| ------------------ | ---------------------------------------------------------------- |
| عرض الكتب          | `200 OK` و `[]` (قائمة فارغة بالبداية)                           |
| إضافة كتاب         | `201` والكتاب مع `"id":1`                                        |
| عنوان فارغ         | `400` مع `{"status":400,"message":"Title must not be empty"}`    |
| مؤلف فارغ          | `400` مع `{"status":400,"message":"Author must not be empty"}`   |
| حذف كتاب           | `204 No Content`                                                 |
| حذف كتاب غير موجود | `404` مع `{"status":404,"message":"Book with id 999 not found"}` |

## CI

الملف `.github/workflows/ci.yml` يعمل عند كل push وينفّذ `mvn -B package`.

## لقطات الشاشة

### نجاح الـ Pipeline

![CI](docs/CI/CI.png)

### تشغيل التطبيق عبر Docker

![Docker 1](docs/docker/docker%20up.png)
![Docker 2](docs/docker/docker1.png)
