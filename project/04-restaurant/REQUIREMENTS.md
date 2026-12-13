# Restaurant

مطعم: المنيو مقسومة أقسام، والطلب بيتعمل لترابيزة وفيه أكتر من صنف.

## Endpoints

- CRUD لـ `/api/categories` و `/api/menu-items` و `/api/orders`. الصنف بيتبعت معاه `categoryId`.
- `POST /api/orders/{id}/items`: زوّد صنف للطلب (`menuItemId` و `quantity`).
- `PUT /api/orders/{id}/status`: غيّر حالة الطلب.
- `GET /api/categories/{id}/menu-items` و `GET /api/orders/{id}/items`.

## Validation

- اسم القسم واسم الصنف مطلوبين، والسعر أكبر من صفر.
- رقم الترابيزة من 1 لـ 50، والكمية من 1 لـ 20.
- الحالة `NEW` أو `PREPARING` أو `SERVED` بس. الطلب الجديد بيبدأ `NEW`، ووقته وقت إنشاؤه.

## Rules

1. صنف مش متاح (`available = false`) ميتطلبش (409).
2. طلب حالته `SERVED` ميتزوّدش عليه أصناف (409).
3. الحالة بتمشي لقدّام بس: `NEW` ثم `PREPARING` ثم `SERVED` (409).
4. مفيش صنفين بنفس الاسم في نفس القسم (409).

**محسوب:** إجمالي الطلب في `GET /api/orders/{id}/items`: سعر كل صنف × كميته.

> hint: الحالات بالترتيب في array، وقارن مكان القديمة بالجديدة.

## Bonus

- لو الصنف موجود في الطلب أصلًا، زوّد الكمية بدل صف جديد.
- `GET /api/menu-items?available=true`.

**عام لكل الـ entities:**
- CRUD كامل (GET all, GET by id, POST, PUT, DELETE) إلا لو مكتوب غير كده فوق.
- POST يرجع 201، و DELETE يرجع 204، و id مش موجود يرجع 404.
- validation على كل request، والغلط يرجع 400 ومعاه الـ fields.
- لو بعت id لجدول تاني ومش موجود: 404.
- متمسحش صف وفيه صفوف تانية بتشاور عليه. رجّع 409 برسالة مفهومة بدل الـ 500 اللي هتطلع من الداتابيز.
- متطلعش الـ entity في الـ response، استخدم DTO.

**التسليم:** لينك الريبو على GitHub، كل خطوة في commit لوحدها، والتطبيق يقوم بـ `ddl-auto=validate`.
ومعاه Postman collection (أو ملف `.http`) فيها كل الـ endpoints، وحالة لكل error.
