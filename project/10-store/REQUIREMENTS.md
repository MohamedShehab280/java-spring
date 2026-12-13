# Store

مخزن محل كمبيوتر: أقسام وموردين ومنتجات، ولكل منتج كمية في المخزن.

## Endpoints

- CRUD لـ `/api/categories` و `/api/suppliers` و `/api/products`. المنتج بيتبعت معاه `categoryId` و `supplierId`.
- `POST /api/products/{id}/sell`: بيع (`quantity`)، والـ stock بيقل.
- `POST /api/products/{id}/restock`: توريد (`quantity`)، والـ stock بيزيد.
- `GET /api/categories/{id}/products` و `GET /api/suppliers/{id}/products`.

## Validation

- الأسامي ومدينة المورد مطلوبين.
- السعر أكبر من صفر، والـ stock صفر أو أكتر، والـ quantity من 1 لـ 1000.

## Rules

1. مفيش منتجين بنفس الاسم (409).
2. مينفعش تبيع كمية أكبر من اللي في المخزن (409).
3. السعر ميتغيّرش أكتر من النص مرة واحدة، لا زيادة ولا نقص (409).
4. مفيش قسمين بنفس الاسم (409).
5. مفيش موردين بنفس الاسم (409).

**محسوب:** في الـ response بتاع القسم: عدد المنتجات، وقيمة المخزن كله (السعر × الكمية لكل منتج).

> hint: قارن السعر الجديد بالقديم في الـ service قبل الـ save.

## Bonus

- `GET /api/products/low-stock?below=10`.
- `GET /api/suppliers/{id}/value`: قيمة البضاعة اللي من المورد ده.

**عام لكل الـ entities:**
- CRUD كامل (GET all, GET by id, POST, PUT, DELETE) إلا لو مكتوب غير كده فوق.
- POST يرجع 201، و DELETE يرجع 204، و id مش موجود يرجع 404.
- validation على كل request، والغلط يرجع 400 ومعاه الـ fields.
- لو بعت id لجدول تاني ومش موجود: 404.
- متمسحش صف وفيه صفوف تانية بتشاور عليه. رجّع 409 برسالة مفهومة بدل الـ 500 اللي هتطلع من الداتابيز.
- متطلعش الـ entity في الـ response، استخدم DTO.

**التسليم:** لينك الريبو على GitHub، كل خطوة في commit لوحدها، والتطبيق يقوم بـ `ddl-auto=validate`.
ومعاه Postman collection (أو ملف `.http`) فيها كل الـ endpoints، وحالة لكل error.
