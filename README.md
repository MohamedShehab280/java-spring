<div dir="rtl">

# الأسبوع الخامس: Validation، و Error Handling، و PUT، و Swagger

كود السكشن الخامس من Java Spring، كلية الحاسبات والمعلومات، جامعة المنوفية.

| | |
| --- | --- |
| 📑 **السلايدز** | [`slides/`](slides) · [PDF](slides/Week%205%20-%20Slides.pdf) · [PowerPoint](slides/Week%205%20-%20Slides.pptx) |
| 📺 كل السكاشن | https://youtube.com/playlist?list=PLKZwdaKB-7u0 |

نفس مشروع `eventia` بتاع الأسبوع اللي فات، **بنكمّل من آخر خطوة فيه** (`w4-17`).

**كل خطوة عملناها في السكشن ليها commit لوحدها**، بنفس الترتيب. سبعتاشر خطوة.

والأسبوع ده بيجاوب على سؤال واحد: **الـ API بتاعنا لما يتبعتله حاجة غلط، يقول لأ إزاي، ويقول ليه؟**

الـ API بتاع الأسبوع اللي فات كان بيقبل event عنوانها فاضي وعدد أماكنها سالب، ويرد **201**.
وكان بيرد **204** لما تمسح حاجة مش موجودة. النهاردة بنصلّح ده.

---

## الترتيب

### ‏‏Validation على باب الـ controller

| | الـ tag | بيضيف إيه |
| --- | --- | --- |
| ١ | `w5-01` | `spring-boot-starter-validation`، ولسه 201 |
| ٢ | `w5-02` | 🔴 القواعد على الـ record، ومحدش بيقراها: لسه 201 |
| ٣ | `w5-03` | 🟢 `@Valid`: بقت 400، بس من غير سبب |

### الأخطاء كـ exceptions

| | الـ tag | بيضيف إيه |
| --- | --- | --- |
| ٤ | `w5-04` | 🔴 الـ service بترمي `EventNotFoundException`، ومحدش ماسكها: 500 |

### ‏‏`@RestControllerAdvice`، واحدة واحدة

| | الـ tag | بيضيف إيه |
| --- | --- | --- |
| ٥ | `w5-05` | `ErrorResponse` لوحده: شكل الغلطة، ومحدش بيستخدمه، فلسه 500 |
| ٦ | `w5-06` | 🟢 أول handler، للـ not found بس: 404 ومعاها السبب |
| ٧ | `w5-07` | `build()`: الرد في ميثود واحدة، ونفس الـ 404 |
| ٨ | `w5-08` | الـ DELETE بطّل يكدب: 404 بدل 204 |
| ٩ | `w5-09` | 🟢 أنهي field غلط، بالاسم |
| ١٠ | `w5-10` | 🔴 `int` ← `Integer`: الـ `@NotNull` اشتغلت أخيرًا |
| ١١ | `w5-11` | JSON مكسور، و `/abc` |
| ١٢ | `w5-12` | 🟢 قاعدة بيزنس: عنوان مكرر = 409 |

### الفخ

| | الـ tag | بيضيف إيه |
| --- | --- | --- |
| ١٣ | `w5-13` | 🔴 catch-all على `Exception`: بلع 405 و 415 و 404 وخلّاهم 500 |
| ١٤ | `w5-14` | 🟢 `RuntimeException` بدلها: رجعوا |

### ‏‏PUT و Swagger

| | الـ tag | بيضيف إيه |
| --- | --- | --- |
| ١٥ | `w5-15` | `update` في الـ repository |
| ١٦ | `w5-16` | 🟢 `PUT /api/events/{id}` |
| ١٧ | `w5-17` | Swagger UI |

🟢 **وتحت في [الخطوات](#الخطوات) كل واحدة مشروحة ومعاها الناتج.**

---

## تتنقّل بينهم إزاي

الخطوات كلها على فرع `week-05` بالترتيب، وكل واحدة ليها tag.

**تشوف القايمة:**

<div dir="ltr">

```bash
git log --oneline
```

</div>

**تشوف الفرق بين خطوتين،** وده أهم أمر في الريبو ده:

<div dir="ltr">

```bash
git diff w5-06 w5-07
```

</div>

بيوريك **بالظبط** السطور اللي اتغيّرت في الخطوة دي.

**تنطّ لخطوة:**

<div dir="ltr">

```bash
git checkout w5-09
```

</div>

**وترجع لآخر حاجة:**

<div dir="ltr">

```bash
git checkout week-05
```

</div>

**ولو عدّلت وعايز ترجّع:**

<div dir="ltr">

```bash
git checkout -- .
```

</div>

---

## تشغّله إزاي

**من IntelliJ:** افتح فولدر `eventia` كمشروع، استنى Maven يخلّص، دوس السهم الأخضر
جنب `main` في `EventiaApplication`.

**ومن الـ terminal:**

<div dir="ltr">

```bash
cd eventia
./mvnw spring-boot:run
```

</div>

السيرفر **مش بيقفل لوحده**. سيبه شغّال، وافتح terminal تاني للـ `curl`. وتقفله بـ `Ctrl+C`.

⚠️ **على ويندوز: الـ `curl` من Git Bash، مش PowerShell.** في PowerShell كلمة `curl` مش curl
أصلًا (دي `Invoke-WebRequest`)، وحتى `curl.exe` الـ PowerShell بيشيل الـ `"` من الـ JSON قبل ما
يوصّله. في IntelliJ: Settings ← Tools ← Terminal ← Shell path، وحط
`"C:\Program Files\Git\bin\bash.exe" --login -i`. أو استخدم Postman.

🔴 **الداتا في الـ memory.** كل مرة تشغّل التطبيق بيبدأ بفعاليتين (1 و 2)، وأول فعالية تضيفها
رقمها 3. فلما تجرّب خطوة، اعمل restart الأول.

---

## الخطوات

🟢 **الناتج المكتوب تحت متقاس من تشغيل فعلي** لكل خطوة. التواريخ والأوقات هتختلف عندك،
والباقي لأ.

---

# الجزء الأول: Validation

### ‏‏`w5-01` الـ starter

<div dir="ltr">

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

</div>

ده بيجيب ٦ jars زيادة (كانوا ٣٩ بقوا ٤٥). أهمهم اتنين:
`jakarta.validation-api` (الـ annotations نفسها، ورق) و `hibernate-validator` (اللي بيقرا
الورق ده ويشيّك).

<div dir="ltr">

```
$ curl -i -X POST http://localhost:8080/api/events -H 'Content-Type: application/json' -d '{"title":"","capacity":-5,"startsAt":"2020-01-01T10:00:00"}'
HTTP/1.1 201
{"id":3,"title":"","capacity":-5,"startsAt":"2020-01-01T10:00:00"}
```

</div>

لسه 201. الـ starter لوحده مش بيعمل حاجة.

### ‏‏`w5-02` 🔴 القواعد على الـ record

<div dir="ltr">

```java
public record CreateEventRequest(

        @NotBlank(message = "title is required")
        @Size(max = 100, message = "title must be at most 100 characters")
        String title,

        @NotNull(message = "capacity is required")
        @Min(value = 1, message = "capacity must be at least 1")
        @Max(value = 1000, message = "capacity must be at most 1000")
        int capacity,

        @NotNull(message = "startsAt is required")
        @Future(message = "startsAt must be in the future")
        LocalDateTime startsAt
) {
}
```

</div>

ونفس الطلب: **لسه 201**. ليه؟ الـ annotations ورق، زي اللي كتبناها بإيدنا في سكشن ٢. محدش قال
لـ hibernate-validator: اقرا.

(وخلّي بالك من `@NotNull` على `int`. هنرجعلها في `w5-10`.)

| القيمة | `@NotNull` | `@NotEmpty` | `@NotBlank` |
| --- | --- | --- | --- |
| `null` | يرفض | يرفض | يرفض |
| `""` | يعدّي | يرفض | يرفض |
| `"   "` | يعدّي | يعدّي | يرفض |

### ‏‏`w5-03` 🟢 `@Valid`

<div dir="ltr">

```java
@PostMapping
public ResponseEntity<EventDto> create(@Valid @RequestBody CreateEventRequest request) {
```

</div>

<div dir="ltr">

```
$ curl -i -X POST ... -d '{"title":"","capacity":-5,"startsAt":"2020-01-01T10:00:00"}'
HTTP/1.1 400
{"timestamp":"...","status":400,"error":"Bad Request","path":"/api/events"}
```

</div>

الرقم بقى صح. **بس الرد أخرس**: أنهي field غلط؟ مش مكتوب. السبب في الـ log بس:
`MethodArgumentNotValidException`.

---

# الجزء التاني: الأخطاء كـ exceptions

### ‏‏`w5-04` 🔴 الـ service بترمي

<div dir="ltr">

```java
public class EventNotFoundException extends RuntimeException {

    public EventNotFoundException(Long id) {
        super("no event with id " + id);
    }
}
```

</div>

<div dir="ltr">

```java
// EventService
public EventDto findById(Long id) {
    Optional<EventDto> event = repository.findById(id);
    if (event.isEmpty()) {
        throw new EventNotFoundException(id);
    }
    return event.get();
}
```

</div>

<div dir="ltr">

```java
// EventController: بقت سطر واحد
@GetMapping("/{id}")
public EventDto findById(@PathVariable Long id) {
    return service.findById(id);
}
```

</div>

<div dir="ltr">

```
$ curl -i http://localhost:8080/api/events/99
HTTP/1.1 500
{"timestamp":"...","status":500,"error":"Internal Server Error","path":"/api/events/99"}
```

</div>

**أسوأ من الأول!** كانت 404. الـ exception طلعت لحد الـ DispatcherServlet ومحدش ترجمها
لرقم، فـ Boot قال: السيرفر وقع.

ليه `RuntimeException`؟ عشان unchecked: الكومبايلر مش هيجبر كل ميثود في السكة تكتب
`throws`. هنرميها من تحت ونمسكها في مكان واحد فوق.

---

# الجزء التالت: `@RestControllerAdvice`، واحدة واحدة

### ‏‏`w5-05` شكل الغلطة

<div dir="ltr">

```java
public record ErrorResponse(
        int status,
        String error,
        String message,
        Map<String, String> fields,
        LocalDateTime timestamp
) {
}
```

</div>

شكل واحد لكل الأخطاء، عشان اللي بيكتب الفرونت إند يكتب كود واحد يقرا بيه أي غلطة.

‏`GET /api/events/99` **لسه 500**: الـ record لوحده محدش بيستخدمه.

### ‏‏`w5-06` 🟢 أول handler، للـ not found بس

<div dir="ltr">

```java
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(EventNotFoundException e) {
        ErrorResponse body = new ErrorResponse(
                404, "Not Found", e.getMessage(), null, LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }
}
```

</div>

<div dir="ltr">

```
$ curl -i http://localhost:8080/api/events/99
HTTP/1.1 404
{"status":404,"error":"Not Found","message":"no event with id 99","fields":null,"timestamp":"..."}
```

</div>

‏`@RestControllerAdvice`: كلاس واحد بيمسك الأخطاء لكل الـ controllers. و
`@ExceptionHandler(X.class)`: لما X تترمي، ناديني.

بس `DELETE /api/events/99` **لسه 204**.

### ‏‏`w5-07` ‏`build()`

<div dir="ltr">

```java
@ExceptionHandler(EventNotFoundException.class)
public ResponseEntity<ErrorResponse> handleNotFound(EventNotFoundException e) {
    return build(HttpStatus.NOT_FOUND, e.getMessage(), null);
}

private ResponseEntity<ErrorResponse> build(HttpStatus status, String message, Map<String, String> fields) {
    ErrorResponse body = new ErrorResponse(
            status.value(), status.getReasonPhrase(), message, fields, LocalDateTime.now());
    return ResponseEntity.status(status).body(body);
}
```

</div>

نفس الـ 404 بالظبط. ده **refactor**: الكود اتنقل، والسلوك متغيّرش. وده عشان جايين خمس
handlers كمان، وكل واحد كان هيكرر نفس السطرين.

### ‏‏`w5-08` الـ DELETE بطّل يكدب

<div dir="ltr">

```java
public void delete(Long id) {
    boolean deleted = repository.deleteById(id);
    if (!deleted) {
        throw new EventNotFoundException(id);
    }
}
```

</div>

<div dir="ltr">

```
$ curl -i -X DELETE http://localhost:8080/api/events/99
HTTP/1.1 404   "no event with id 99"
$ curl -i -X DELETE http://localhost:8080/api/events/2
HTTP/1.1 204
```

</div>

**مكتبناش handler جديد.** نفس الـ exception، نفس الـ handler. وده اللي كسبناه من الـ throw.

### ‏‏`w5-09` 🟢 أنهي field غلط

<div dir="ltr">

```java
@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException e) {
    Map<String, String> fields = new LinkedHashMap<>();
    for (FieldError error : e.getBindingResult().getFieldErrors()) {
        fields.put(error.getField(), error.getDefaultMessage());
    }
    return build(HttpStatus.BAD_REQUEST, "some fields are invalid", fields);
}
```

</div>

<div dir="ltr">

```
$ curl -i -X POST ... -d '{"title":"","capacity":-5,"startsAt":"2020-01-01T10:00:00"}'
HTTP/1.1 400
{"status":400,"error":"Bad Request","message":"some fields are invalid",
 "fields":{"startsAt":"startsAt must be in the future","title":"title is required",
           "capacity":"capacity must be at least 1"}, ...}
```

</div>

(ترتيب الـ fields بيتغيّر من مرة للتانية. مش مضمون.)

**بس جرّب `{}`:**

<div dir="ltr">

```
$ curl -i -X POST ... -d '{}'
HTTP/1.1 400
{"timestamp":"...","status":400,"error":"Bad Request","path":"/api/events"}
```

</div>

الشكل الأخرس القديم، ومفيش "capacity is required"، **مع إن `@NotNull` مكتوبة من `w5-02`.**

### ‏‏`w5-10` 🔴 ‏`int` ← `Integer`

الـ log بتاع الخطوة اللي فاتت: `Cannot map null into type int`. يعني **Jackson** وقع وهو
بيعمل الـ record، **قبل** ما الـ validation تشتغل أصلًا. والـ `int` عمره ما بيبقى null، فالـ
`@NotNull` عليه عمرها ما جالها دور.

كلمة واحدة اتغيّرت:

<div dir="ltr">

```java
@NotNull(message = "capacity is required")
@Min(value = 1, message = "capacity must be at least 1")
@Max(value = 1000, message = "capacity must be at most 1000")
Integer capacity,
```

</div>

<div dir="ltr">

```
$ curl -i -X POST ... -d '{}'
HTTP/1.1 400
"fields":{"capacity":"capacity is required","title":"title is required","startsAt":"startsAt is required"}
```

</div>

القاعدة: لو الحاجة ممكن متتبعتش، خليها `Integer` مش `int`.

### ‏‏`w5-11` JSON مكسور، و `/abc`

<div dir="ltr">

```java
@ExceptionHandler(HttpMessageNotReadableException.class)
public ResponseEntity<ErrorResponse> handleUnreadable(HttpMessageNotReadableException e) {
    return build(HttpStatus.BAD_REQUEST, "the request body is not valid JSON", null);
}

@ExceptionHandler(MethodArgumentTypeMismatchException.class)
public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException e) {
    return build(HttpStatus.BAD_REQUEST, "'" + e.getValue() + "' is not a valid " + e.getName(), null);
}
```

</div>

<div dir="ltr">

```
POST '{"title": "x",'                 →  400 "the request body is not valid JSON"
POST '{..."capacity":"many"...}'       →  400 "the request body is not valid JSON"
GET  /api/events/abc                   →  400 "'abc' is not a valid id"
```

</div>

### ‏‏`w5-12` 🟢 قاعدة بيزنس: 409

ده مش "شكل" الداتا. العنوان سليم، بس فيه فعالية بنفس الاسم. فمكانها **الـ service**، لأنها
محتاجة تسأل الـ repository.

<div dir="ltr">

```java
// InMemoryEventRepository
public boolean existsByTitle(String title) {
    for (EventDto event : events) {
        if (event.title().equalsIgnoreCase(title)) {
            return true;
        }
    }
    return false;
}
```

</div>

<div dir="ltr">

```java
// EventService
public EventDto create(CreateEventRequest request) {
    if (repository.existsByTitle(request.title())) {
        throw new DuplicateTitleException(request.title());
    }
    return repository.save(request.title(), request.capacity(), request.startsAt());
}
```

</div>

والـ handler: `build(HttpStatus.CONFLICT, e.getMessage(), null)`.

<div dir="ltr">

```
POST title "Spring Boot Workshop"   →  409 "an event with the title 'Spring Boot Workshop' already exists"
POST title "spring boot workshop"   →  409
```

</div>

**400 مقابل 409:** 400 الطلب نفسه غلط، صلّحه وابعته. 409 الطلب سليم، بس متعارض مع حاجة موجودة.

---

# الجزء الرابع: الفخ

### ‏‏`w5-13` 🔴 catch-all على `Exception`

الفكرة كانت: handler يمسك "أي حاجة تانية"، عشان أي bug يرجع بشكلنا ويتكتب في الـ log:

<div dir="ltr">

```java
private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

@ExceptionHandler(Exception.class)
public ResponseEntity<ErrorResponse> handleEverythingElse(Exception e) {
    log.error("Unexpected error", e);
    return build(HttpStatus.INTERNAL_SERVER_ERROR, "something went wrong on our side", null);
}
```

</div>

| الطلب | قبلها | بعدها |
| --- | --- | --- |
| `PATCH /api/events/1` | 405 | **500** |
| `POST` من غير `Content-Type` | 415 | **500** |
| `GET /api/boom` | 404 | **500** |

**غلطة العميل بقت غلطتنا.** ليه؟ Spring بتسأل الـ handlers بتوعنا **الأول**، وبعدين بس لو
ملقتش، بترد هي بالأرقام بتاعتها. فـ `Exception` مسكت كل حاجة، ومنها الحاجات اللي Spring كانت
عارفة ترد عليها صح.

### ‏‏`w5-14` 🟢 ‏`RuntimeException` بدلها

<div dir="ltr">

```java
@ExceptionHandler(RuntimeException.class)
public ResponseEntity<ErrorResponse> handleEverythingElse(RuntimeException e) {
```

</div>

<div dir="ltr">

```
Exception
├── RuntimeException     ← الـ bugs (NullPointerException ...) هنا
└── ServletException     ← الـ 405 والـ 415 والـ 404 بتوع Spring هنا
```

</div>

الـ bugs لسه بتتمسك (500 بشكلنا + log). وبتوع Spring مش تحت `RuntimeException`، فبيعدّوا لـ
Spring وترد صح: **405 و 415 و 404 رجعوا.**

يعني الـ catch-all **للحاجات اللي محدش توقعها بس**. أي غلطة معروفة ليها handler لوحدها بالرقم
الصح بتاعها.

---

# الجزء الخامس: PUT و Swagger

### ‏‏`w5-15` ‏`update` في الـ repository

<div dir="ltr">

```java
public EventDto update(Long id, String title, int capacity, LocalDateTime startsAt) {
    EventDto updated = new EventDto(id, title, capacity, startsAt);
    for (int i = 0; i < events.size(); i++) {
        if (events.get(i).id().equals(id)) {
            events.set(i, updated);
        }
    }
    return updated;
}
```

</div>

الـ record مبيتعدّلش، فبنعمل واحد جديد بنفس الـ id ونحطه مكان القديم. و `PUT` لسه 405.

### ‏‏`w5-16` 🟢 ‏`PUT /api/events/{id}`

<div dir="ltr">

```java
// EventService
public EventDto update(Long id, CreateEventRequest request) {
    EventDto current = findById(id);      // 404 ببلاش
    if (!current.title().equalsIgnoreCase(request.title()) && repository.existsByTitle(request.title())) {
        throw new DuplicateTitleException(request.title());
    }
    return repository.update(id, request.title(), request.capacity(), request.startsAt());
}
```

</div>

<div dir="ltr">

```java
// EventController
@PutMapping("/{id}")
public EventDto update(@PathVariable Long id, @Valid @RequestBody CreateEventRequest request) {
    return service.update(id, request);
}
```

</div>

<div dir="ltr">

```
PUT /1   body صح                       →  200
PUT /99                                →  404 "no event with id 99"
PUT /1   {"title":"  ","capacity":0}   →  400 + fields
PUT /1   عنوان فعالية ٢                →  409
```

</div>

**ولا سطر جديد للـ 404 والـ 400 والـ 409.** كلهم جم من اللي عملناه قبل كده.

‏PUT بتستبدل الحاجة كلها، فلازم تبعت كل الحقول. ‏PATCH بتغيّر جزء، ومعملناهاش (405).

### ‏‏`w5-17` ‏Swagger UI

<div dir="ltr">

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>3.2.0</version>
</dependency>
```

</div>

شغّل وافتح في المتصفح: http://localhost:8080/swagger-ui.html

صفحة فيها كل الـ endpoints، وتقدر تجرّب كل واحد من غير curl. والـ spec نفسها JSON على
http://localhost:8080/v3/api-docs

🔴 **بس الـ spec مش بتقول الحقيقة كلها.** بتقرا توقيع الميثود، مش اللي جواها: بتقول إن الـ
POST بيرجّع 200 (وهو 201)، ومش بتذكر الـ 404 خالص.

---

## الأرقام اللي شفناها

| الكود | معناه | جه من |
| --- | --- | --- |
| 200 | تمام | GET، و PUT |
| 201 | اتعمل حاجة جديدة | POST |
| 204 | تمام، ومفيش body | DELETE |
| 400 | الطلب غلط، والسبب في الـ body | validation، JSON مكسور، `/abc` |
| 404 | مش موجود | `/api/events/99`، و DELETE و PUT عليه |
| 405 | المسار موجود، الـ method لأ | `PATCH` |
| 409 | الطلب سليم، بس متعارض | عنوان مكرر |
| 415 | نوع الـ body مش مفهوم | POST من غير `Content-Type` |
| 500 | إحنا اللي وقعنا | `w5-04`، و فخ `w5-13` |

---

## جرّب تكسره بنفسك

ابدأ من آخر الفرع، وبعد كل تجربة رجّع بـ `git checkout -- .`

| اعمل إيه | هتشوف إيه |
| --- | --- |
| امسح `@Valid` من `update` بس | الـ PUT بالبيانات الغلط **بقى 200**، وفعالية ١ بقت من غير عنوان. والـ 409 لسه شغّالة، لأنها في الـ service |
| رجّع الـ catch-all لـ `Exception` | `PATCH` و `/api/boom` والـ POST من غير `Content-Type` بقوا 500 |
| خلّي `capacity` ترجع `int` | `{}` بيرجّع 400 أخرس، من غير "capacity is required" |

---

## تذاكر منين

| | |
| --- | --- |
| الكتاب، الفصل ١٠ (REST services و `@RestControllerAdvice`) | https://www.youtube.com/watch?v=C6H1YWl-GzY |
| ‏Bean Validation في Spring | https://docs.spring.io/spring-framework/reference/core/validation/beanvalidation.html |
| ‏springdoc (Swagger) | https://springdoc.org |

🔴 **الـ validation و Swagger مش في الكتاب.** اقراهم من الرابطين اللي فوق.

---

## الأسبوع الجاي

الـ API بقى يقول لأ صح، ويقول ليه. بس اقفل التطبيق وافتحه: الداتا راحت.

الأسبوع الجاي **قاعدة بيانات حقيقية**، بـ JPA. والـ repository بس هو اللي هيتغيّر.

---

‏Eng. Mohamed Shehab

</div>
