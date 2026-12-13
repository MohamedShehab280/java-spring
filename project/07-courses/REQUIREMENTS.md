# Online Courses

منصة كورسات: كل كورس ليه مدرب، والطالب بيشترك في أكتر من كورس ويتابع تقدّمه.

## Endpoints

- CRUD لـ `/api/instructors` و `/api/courses` و `/api/students`. الكورس بيتبعت معاه `instructorId`.
- `/api/enrollments`: GET و POST و DELETE بس. الـ POST فيه `courseId` و `studentId`.
- `PUT /api/enrollments/{id}/progress`: تحديث التقدّم.
- `GET /api/instructors/{id}/courses` و `GET /api/students/{id}/enrollments`.

## Validation

- الأسامي وعنوان الكورس مطلوبين، والإيميلات صح.
- عدد الساعات من 1 لـ 200، والسعر صفر أو أكتر (فيه كورسات free).
- الـ progress من 0 لـ 100، وأي اشتراك جديد بيبدأ من 0 وتاريخه النهارده.

## Rules

1. الطالب ميشتركش في نفس الكورس مرتين (409).
2. الـ progress مبيرجعش لورا (409).
3. المدرب ميبقاش عنده أكتر من 5 كورسات (409).
4. إيميل الطالب ميتكررش (409).

**محسوب:** عدد الطلبة المشتركين في الـ response بتاع الكورس.

> hint: `countByCourseId(courseId)`.

## Bonus

- `GET /api/students/{id}/completed`: الكورسات اللي خلصها (100).
- متوسط الـ progress في الكورس.

**عام لكل الـ entities:**
- CRUD كامل (GET all, GET by id, POST, PUT, DELETE) إلا لو مكتوب غير كده فوق.
- POST يرجع 201، و DELETE يرجع 204، و id مش موجود يرجع 404.
- validation على كل request، والغلط يرجع 400 ومعاه الـ fields.
- لو بعت id لجدول تاني ومش موجود: 404.
- متمسحش صف وفيه صفوف تانية بتشاور عليه. رجّع 409 برسالة مفهومة بدل الـ 500 اللي هتطلع من الداتابيز.
- متطلعش الـ entity في الـ response، استخدم DTO.

**التسليم:** لينك الريبو على GitHub، كل خطوة في commit لوحدها، والتطبيق يقوم بـ `ddl-auto=validate`.
ومعاه Postman collection (أو ملف `.http`) فيها كل الـ endpoints، وحالة لكل error.
