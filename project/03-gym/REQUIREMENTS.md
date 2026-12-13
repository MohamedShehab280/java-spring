# Gym

جيم فيه مدربين وباقات وأعضاء. كل عضو ليه مدرب، وبيشترك في باقة لمدة معيّنة.

## Endpoints

- CRUD لـ `/api/trainers` و `/api/plans` و `/api/members`. العضو بيتبعت معاه `trainerId`.
- `/api/subscriptions`: GET و POST و DELETE بس. الـ POST فيه `memberId` و `planId` و `startsOn`.
- `PUT /api/members/{id}/trainer`: تغيير المدرب.
- `GET /api/trainers/{id}/members` و `GET /api/members/{id}/subscriptions`.

## Validation

- الأسامي مطلوبة، وتليفون العضو 11 رقم.
- الباقة: عدد الشهور من 1 لـ 12، والسعر أكبر من صفر.

## Rules

1. مفيش باقتين بنفس الاسم (409).
2. العضو ميشتركش في باقة جديدة وعنده اشتراك لسه مخلصش (409).
3. المدرب مياخدش أكتر من 10 أعضاء، في الإضافة وفي تغيير المدرب (409).
4. رقم تليفون العضو ميتكررش (409).

**محسوب:** تاريخ نهاية الاشتراك، من البداية وعدد شهور الباقة.

> hint: `startsOn.plusMonths(plan.getMonths())`.

## Bonus

- `GET /api/members/{id}/active`: مشترك ولا لأ، وباقي كام يوم.
- `GET /api/subscriptions?expiring=7`: الاشتراكات اللي هتخلص خلال أسبوع.

**عام لكل الـ entities:**
- CRUD كامل (GET all, GET by id, POST, PUT, DELETE) إلا لو مكتوب غير كده فوق.
- POST يرجع 201، و DELETE يرجع 204، و id مش موجود يرجع 404.
- validation على كل request، والغلط يرجع 400 ومعاه الـ fields.
- لو بعت id لجدول تاني ومش موجود: 404.
- متمسحش صف وفيه صفوف تانية بتشاور عليه. رجّع 409 برسالة مفهومة بدل الـ 500 اللي هتطلع من الداتابيز.
- متطلعش الـ entity في الـ response، استخدم DTO.

**التسليم:** لينك الريبو على GitHub، كل خطوة في commit لوحدها، والتطبيق يقوم بـ `ddl-auto=validate`.
ومعاه Postman collection (أو ملف `.http`) فيها كل الـ endpoints، وحالة لكل error.
