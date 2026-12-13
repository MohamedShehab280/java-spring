# Clinic

عيادة فيها دكاترة ومرضى، والمريض بيحجز ميعاد مع دكتور.

## Endpoints

- CRUD لـ `/api/doctors` و `/api/patients` و `/api/appointments`. الميعاد بيتبعت معاه `doctorId` و `patientId`.
- `PUT /api/appointments/{id}/cancel` و `PUT /api/appointments/{id}/done`.
- `GET /api/doctors/{id}/appointments` و `GET /api/patients/{id}/appointments`.

## Validation

- اسم الدكتور وتخصصه، واسم المريض: مطلوبين.
- تليفون المريض 11 رقم ويبدأ بـ 01، وتاريخ الميلاد في الماضي.
- ميعاد الكشف في المستقبل.
- الـ status مش بيتبعت في الـ request. أي ميعاد جديد بيبدأ `BOOKED`.

## Rules

1. الدكتور ميبقاش عنده ميعادين في نفس الوقت (409).
2. ونفس الكلام للمريض (409).
3. الدكتور مياخدش أكتر من 8 مواعيد في اليوم (409).
4. مينفعش تلغي أو تقفل ميعاد غير لو حالته `BOOKED` (409).
5. رقم تليفون المريض ميتكررش (409).

**محسوب:** سن المريض في الـ response، من تاريخ الميلاد.

> hint: مواعيد يوم = اللي `startsAt` بتاعها بين أول اليوم وآخره (`...Between`).

## Bonus

- `GET /api/appointments?day=2027-01-05`: مواعيد يوم معيّن.
- امنع ميعادين لنفس الدكتور بينهم أقل من نص ساعة، مش نفس الوقت بالظبط بس.

**عام لكل الـ entities:**
- CRUD كامل (GET all, GET by id, POST, PUT, DELETE) إلا لو مكتوب غير كده فوق.
- POST يرجع 201، و DELETE يرجع 204، و id مش موجود يرجع 404.
- validation على كل request، والغلط يرجع 400 ومعاه الـ fields.
- لو بعت id لجدول تاني ومش موجود: 404.
- متمسحش صف وفيه صفوف تانية بتشاور عليه. رجّع 409 برسالة مفهومة بدل الـ 500 اللي هتطلع من الداتابيز.
- متطلعش الـ entity في الـ response، استخدم DTO.

**التسليم:** لينك الريبو على GitHub، كل خطوة في commit لوحدها، والتطبيق يقوم بـ `ddl-auto=validate`.
ومعاه Postman collection (أو ملف `.http`) فيها كل الـ endpoints، وحالة لكل error.
