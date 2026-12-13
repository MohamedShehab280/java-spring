<div dir="rtl">

# الأسبوع السادس: JPA، و Hibernate، و PostgreSQL، والعلاقات

كود السكشن السادس من Java Spring، كلية الحاسبات والمعلومات، جامعة المنوفية.

| | |
| --- | --- |
| 🎬 **الفيديو** | https://youtu.be/dDMm9oPT-Io |
| 📑 **السلايدز** | [`slides/`](slides) · [PDF](slides/Week%206%20-%20Slides.pdf) · [PowerPoint](slides/Week%206%20-%20Slides.pptx) |
| 📺 كل السكاشن | https://youtube.com/playlist?list=PLKZwdaKB-7u0 |

نفس مشروع `eventia` بتاع الأسبوع اللي فات، **بنكمّل من آخر خطوة فيه** (`w5-17`).

**كل خطوة عملناها في السكشن ليها commit لوحدها**، بنفس الترتيب. تسع خطوات.

والأسبوع ده بيجاوب على سؤال واحد: **إزاي الداتا تعيش بعد ما التطبيق يقفل؟**

لحد الأسبوع اللي فات، الفعاليات كانت في `ArrayList` جوّه التطبيق. تضيف فعالية، تقفل التطبيق،
تفتحه: راحت. النهاردة الداتا بقت في **PostgreSQL**، و **الـ API من برّه متغيّرش خالص**: نفس الطلبات،
نفس الأرقام، نفس شكل الأخطاء. وبعدين جدول تاني بعلاقة (`@ManyToOne`)، ودي اللي هتحتاجها في المشروع.

![الداتا جوّه التطبيق وبرّه التطبيق](slides/board/w6-memory.svg)

🔴 **ده آخر سكشن شرح.** بعده المشروع، وهو في فولدر [`project/`](project): عشر مشاريع، الداتابيز
بتاعتها جاهزة، وإنت تعمل الـ mapping والـ API.

---

## الترتيب

### ‏‏JPA: نوصل بالداتابيز

| | الـ tag | بيضيف إيه |
| --- | --- | --- |
| ١ | `w6-01` | 🟢 الـ JPA starter والـ driver والـ properties: التطبيق اتوصل، ولسه بيقرا من الليستة |
| ٢ | `w6-02` | 🟢 `Event` بقى `@Entity`، و Hibernate عمل الجدول لوحده |
| ٣ | `w6-03` | `EventRepository`: interface فاضي، و Spring Data بتكتب الكلاس |
| ٤ | `w6-04` | `existsByTitleIgnoreCase`: query من اسم الميثود |

### نفس الـ API على داتابيز

| | الـ tag | بيضيف إيه |
| --- | --- | --- |
| ٥ | `w6-05` | 🔴 الـ service بتكلّم الداتابيز: نفس الـ controller، نفس الردود |
| ٦ | `w6-06` | 🟢 الليستة اتمسحت: الداتا بتعيش بعد الـ restart |

### جدول تاني

| | الـ tag | بيضيف إيه |
| --- | --- | --- |
| ٧ | `w6-07` | 🟢 `Venue` و `@ManyToOne`: كل فعالية في مكان، و foreign key عمله Hibernate |

🟢 **وتحت في [الخطوات](#الخطوات) كل واحدة مشروحة ومعاها الناتج والـ SQL.**

---

## قبل أي حاجة: PostgreSQL

الأسبوع ده محتاج PostgreSQL على جهازك. مرة واحدة بس.

**١. نزّله وسطّبه.** من https://www.postgresql.org/download/windows ← Download the installer، واختار
الإصدار 18. في التسطيب:
- سيب كل الحاجات متعلّم عليها، ومنها **pgAdmin 4** (برنامج تشوف بيه الجداول).
- هيطلب **باسورد للـ user اسمه `postgres`**. ده الأدمن. **اكتبه في حتة ومتنساهوش.**
- البورت سيبه **5432**.

**٢. اعمل user وداتابيز للمشروع.** من PowerShell:

<div dir="ltr">

```powershell
& "C:\Program Files\PostgreSQL\18\bin\psql.exe" -U postgres -c "CREATE USER eventia WITH PASSWORD 'eventia';" -c "CREATE DATABASE eventia OWNER eventia;"
```

</div>

هيسألك على باسورد `postgres` اللي اخترته. أو من pgAdmin: Servers ← PostgreSQL 18 ← Databases ←
`postgres` ← كليك يمين ← Query Tool، والصق:

<div dir="ltr">

```sql
CREATE USER eventia WITH PASSWORD 'eventia';
CREATE DATABASE eventia OWNER eventia;
```

</div>

و F5.

**ليه مش `postgres` نفسه؟** لأنه أدمن السيرفر كله، يقدر يمسح أي داتابيز. المشروع ياخد user لوحده،
مالك داتابيز واحدة بس. والباسورد `eventia` باسورد تجربة على جهازك، مش لسيرفر حقيقي.

---

## تتنقّل بينهم إزاي

الخطوات كلها على فرع `week-06` بالترتيب، وكل واحدة ليها tag.

**تشوف القايمة:**

<div dir="ltr">

```bash
git log --oneline
```

</div>

**تشوف الفرق بين خطوتين،** وده أهم أمر في الريبو ده:

<div dir="ltr">

```bash
git diff w6-04 w6-05
```

</div>

**تنطّ لخطوة:**

<div dir="ltr">

```bash
git checkout w6-05
```

</div>

**وترجع لآخر حاجة:**

<div dir="ltr">

```bash
git checkout week-06
```

</div>

**ولو عدّلت وعايز ترجّع:**

<div dir="ltr">

```bash
git checkout -- .
```

</div>

**ومن الليستة للداتابيز في أمر واحد:**

<div dir="ltr">

```bash
git diff --stat w5-17 w6-06
```

</div>

---

## تشغّله إزاي

**من IntelliJ:** افتح فولدر `eventia` كمشروع، استنى Maven يخلّص (أول مرة هينزّل JPA والـ driver،
محتاج نت)، دوس السهم الأخضر جنب `main` في `EventiaApplication`.

**ومن الـ terminal:**

<div dir="ltr">

```bash
cd eventia
./mvnw spring-boot:run
```

</div>

⚠️ **على ويندوز: الـ `curl` من Git Bash، مش PowerShell**، زي الأسبوع اللي فات. أو استخدم Postman.

🟢 **بص على اللوج.** `spring.jpa.show-sql=true` بيطبع كل SQL بيتبعت. مع كل طلب هتشوف السطر.

🔴 **الداتا بقت بتعيش.** يعني اللي عملته امبارح لسه في الجدول النهاردة، والـ ids بتكمّل. لو عايز
تبدأ من الأول زي الناتج اللي تحت، **شغّل التطبيق الأول**، وبعدين من Git Bash:

<div dir="ltr">

```bash
PGPASSWORD=eventia "/c/Program Files/PostgreSQL/18/bin/psql.exe" -h localhost -U eventia -d eventia -c "TRUNCATE events RESTART IDENTITY;"
```

</div>

(بعد ما التطبيق يقوم، لأن Hibernate هو اللي بيعمل الجدول. قبلها الأمر هيقول `relation "events" does not exist`.)

---

## الخطوات

🟢 **الناتج المكتوب تحت متقاس من تشغيل فعلي** لكل خطوة، على PostgreSQL 18، والـ SQL منقول من اللوج.
من `w6-05` كل خطوة بدأت بجدول فاضي.

---

# الجزء الأول: JPA

### ‏‏`w6-01` 🟢 نوصل بالداتابيز

في الـ `pom.xml`:

<div dir="ltr">

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>
```

</div>

- `spring-boot-starter-data-jpa`: الـ JPA، و Hibernate، و Spring Data.
- `postgresql`: الـ driver. `runtime` يعني كودنا مش بيعمل منه import، Hibernate بس اللي بيستخدمه.

![مين بيكلّم مين](slides/board/w6-stack.svg)

وفي `application.properties`:

<div dir="ltr">

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/eventia
spring.datasource.username=eventia
spring.datasource.password=eventia

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

</div>

‏`localhost` جهازك، `5432` بورت PostgreSQL، `eventia` اسم الداتابيز.

في اللوج: `HikariPool-1 - Start completed.` يعني اتوصلنا. (Hikari ده الـ connection pool: بيفتح
كام connection من الأول ويعيد استخدامهم.)

<div dir="ltr">

```
$ curl http://localhost:8080/api/events
HTTP/1.1 200
[{"id":1,"title":"Spring Boot Workshop",...},{"id":2,"title":"Docker for Beginners",...}]
```

</div>

لسه الفعاليتين من الليستة. اتوصلنا، بس محدش بيستخدم الداتابيز. وفيها صفر جداول.

‏**`ddl-auto`:** كل ما التطبيق يقوم، Hibernate يعمل إيه في الجداول؟

| القيمة | بيعمل إيه | تستخدمها إمتى |
| --- | --- | --- |
| `none` | ولا حاجة | الشغل الحقيقي |
| `validate` | يشيّك إن الجداول شبه الكلاسات | الشغل الحقيقي |
| `update` | يعمل الناقص، ومبيمسحش | **إحنا، للتعلّم** |
| `create` | يمسح كل حاجة ويعملها من الأول | 🔴 تيستات بس. الداتا بتضيع كل restart |
| `create-drop` | زي `create`، ويمسح لما التطبيق يقفل | تيستات |

(هتلاقي سطر `WARN` عن `spring.jpa.open-in-view`. مش error، سيبه.)

### ‏‏`w6-02` 🟢 ‏`Event` بقى جدول

<div dir="ltr">

```java
@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private int capacity;

    private LocalDateTime startsAt;

    protected Event() {
    }

    public Event(String title, int capacity, LocalDateTime startsAt) {
        this.title = title;
        this.capacity = capacity;
        this.startsAt = startsAt;
    }

    // getters، و setters لـ title و capacity و startsAt
}
```

</div>

| الحتة | معناها |
| --- | --- |
| `@Entity` | الكلاس ده جدول |
| `@Table(name = "events")` | واسمه `events` (من غيرها: `event`) |
| `@Id` | الـ primary key |
| `@GeneratedValue(IDENTITY)` | الداتابيز هي اللي بترقّم، مش إحنا |
| `protected Event()` | Hibernate بيعمل object فاضي ويملاه لما يقرا صف |
| الـ constructor التاني | بتاعنا، من غير id |

![الكلاس جدول والـ object صف](slides/board/w6-orm.svg)

شغّل، وفي اللوج:

<div dir="ltr">

```sql
create table events (id bigint generated by default as identity,
    capacity integer not null, starts_at timestamp(6),
    title varchar(255), primary key (id))
```

</div>

إحنا مكتبناش السطر ده. وخلّي بالك:
- `startsAt` بقت `starts_at`.
- `int capacity` بقت `integer not null`: الـ `int` عمره ما null، فـ Hibernate حط `not null` لوحده.

الـ API لسه بيرجّع الفعاليتين من الليستة.

**ليه مش بنحط `@Entity` على `EventDto`؟** الـ record مينفعش يتعدّل (كل حاجة فيه final)، و Hibernate
محتاج يعمل object فاضي ويملاه ويعدّله. والأهم: الجدول بكرة هيبقى فيه حاجات مش لازم العميل يشوفها.
**الـ entity بيفضل جوّه، والعميل بيشوف الـ DTO.**

### ‏‏`w6-03` ‏`EventRepository`

<div dir="ltr">

```java
public interface EventRepository extends JpaRepository<Event, Long> {
}
```

</div>

ده كله. Spring Data بتعمل الكلاس وقت ما التطبيق يقوم. `<Event, Long>`: الـ entity، ونوع الـ id.

وطلعلك مجانًا: `findAll` و `findById` و `save` و `deleteById` و `existsById` و `count`.

و `save`: لو الـ object مالوش id يبقى `insert`، ولو ليه id يبقى `update`.

### ‏‏`w6-04` query من اسم الميثود

<div dir="ltr">

```java
boolean existsByTitleIgnoreCase(String title);
```

</div>

‏`exists` (true/false) · `By` (الشرط) · `Title` (الـ field) · `IgnoreCase`. وده الـ SQL اللي اتبعت:

<div dir="ltr">

```sql
select e1_0.id from events e1_0 where upper(e1_0.title)=upper(?) fetch first ? rows only
```

</div>

---

# الجزء التاني: نفس الـ API على داتابيز

### ‏‏`w6-05` 🔴 الـ service بتكلّم الداتابيز

<div dir="ltr">

```java
private final EventRepository repository;

public EventDto findById(Long id) {
    return toDto(getEvent(id));
}

public EventDto create(CreateEventRequest request) {
    if (repository.existsByTitleIgnoreCase(request.title())) {
        throw new DuplicateTitleException(request.title());
    }
    Event event = new Event(request.title(), request.capacity(), request.startsAt());
    return toDto(repository.save(event));
}

public EventDto update(Long id, CreateEventRequest request) {
    Event event = getEvent(id);
    if (!event.getTitle().equalsIgnoreCase(request.title()) && repository.existsByTitleIgnoreCase(request.title())) {
        throw new DuplicateTitleException(request.title());
    }
    event.setTitle(request.title());
    event.setCapacity(request.capacity());
    event.setStartsAt(request.startsAt());
    return toDto(repository.save(event));
}

public void delete(Long id) {
    if (!repository.existsById(id)) {
        throw new EventNotFoundException(id);
    }
    repository.deleteById(id);
}

private Event getEvent(Long id) {
    Optional<Event> event = repository.findById(id);
    if (event.isEmpty()) {
        throw new EventNotFoundException(id);
    }
    return event.get();
}

private EventDto toDto(Event event) {
    return new EventDto(event.getId(), event.getTitle(), event.getCapacity(), event.getStartsAt());
}
```

</div>

(و `findAll` بقت for loop: كل `Event` نعمله `toDto`.)

- `getEvent`: نفس الـ if بتاعة الأسبوع اللي فات، بس بترجّع `Event`.
- `toDto`: العميل عمره ما يشوف `Event`.

الناتج، على جدول فاضي، والـ SQL تحت كل طلب:

| الطلب | الرد | الـ SQL |
| --- | --- | --- |
| `GET /api/events` | 200 `[]` | `select ... from events` |
| `POST` Spring Boot Workshop | 201، id 1 | `select` (العنوان موجود؟)، `insert` |
| `POST` Docker for Beginners | 201، id 2 | `select`، `insert` |
| `GET /api/events/1` | 200 | `select ... where id=?` |
| `GET /api/events/99` | 404 `no event with id 99` | `select ... where id=?` |
| `POST` "spring boot workshop" | 409 | `select` بس، **مفيش insert** |
| `POST` `{"title":"","capacity":-5,...}` | 400 والتلات fields | **ولا سطر**: `@Valid` وقفه على الباب |
| `PUT /api/events/1` | 200 | `select`، `select`، `update` |
| `DELETE /api/events/2` | 204 | `select count(*)`، `select`، `delete` |
| `DELETE /api/events/99` | 404 | `select count(*)` بس |

🟢 **افتح `EventController` و `GlobalExceptionHandler`: ولا سطر اتغيّر فيهم.** نفس الأرقام ونفس
الرسايل بالظبط. ده اللي قلناه في أسبوع ٤: الداتابيز بتغيّر الطبقات اللي تحت بس.

### ‏‏`w6-06` 🟢 الداتا بتعيش

‏`InMemoryEventRepository.java` اتمسح. محدش كان بيستخدمه.

<div dir="ltr">

```
$ curl -i -X POST http://localhost:8080/api/events -H 'Content-Type: application/json' -d '{"title":"Spring Boot Workshop","capacity":40,"startsAt":"2027-01-10T18:00:00"}'
HTTP/1.1 201
{"id":1,"title":"Spring Boot Workshop","capacity":40,"startsAt":"2027-01-10T18:00:00"}

(اقفل التطبيق وشغّله تاني)

$ curl -i http://localhost:8080/api/events/1
HTTP/1.1 200
{"id":1,"title":"Spring Boot Workshop","capacity":40,"startsAt":"2027-01-10T18:00:00"}
```

</div>

نفس التجربة على `w5-17` بترجّع **404** (اتجرّبت). الفرق: الداتا بقت في PostgreSQL، برّه التطبيق.

**شوفها بعينك:** pgAdmin ← Servers ← PostgreSQL 18 ← Databases ← eventia ← Schemas ← public ←
Tables ← events ← كليك يمين ← View/Edit Data ← All Rows. أو:

<div dir="ltr">

```bash
PGPASSWORD=eventia "/c/Program Files/PostgreSQL/18/bin/psql.exe" -h localhost -U eventia -d eventia -c 'SELECT * FROM events;'
```

</div>

وجرّب: غيّر العنوان من pgAdmin و Save، واعمل GET. هيرجّع العنوان الجديد (اتجرّب): الـ API بيقرا من
الداتابيز كل مرة.

---

## من الليستة للداتابيز في diff

<div dir="ltr">

```text
$ git diff --stat w5-17 w6-06
 pom.xml                                            | 11 ++++
 src/main/java/com/eventia/model/Event.java         | 61 +++++++++++++++++++
 .../com/eventia/repository/EventRepository.java    |  9 +++
 .../repository/InMemoryEventRepository.java        | 69 ----------------------
 .../java/com/eventia/service/EventService.java     | 50 +++++++++++-----
 src/main/resources/application.properties          |  7 +++
 6 files changed, 122 insertions(+), 85 deletions(-)
```

</div>

‏**`EventController` و `GlobalExceptionHandler` والـ DTOs مش في الليستة.** حطينا داتابيز حقيقية،
والتغيير كله في الـ repository والـ service. ده ليه قسمنا التطبيق تلات طبقات.

![الـ diff على التلات طبقات](slides/board/w6-layers.svg)

---

# الجزء التالت: جدول تاني

### ‏‏`w6-07` 🟢 ‏`Venue` و `@ManyToOne`

كل فعالية بتتعمل في مكان. بدل ما نكرر اسم المكان في كل صف، الأماكن ليها جدول لوحدها، `venues`، وكل
فعالية فيها رقم مكانها، `venue_id`. العمود ده **foreign key**: رقم بيشاور على صف في جدول تاني.
وفعاليات كتير ممكن تبقى في مكان واحد: many to one.

<div dir="ltr">

```java
@ManyToOne
@JoinColumn(name = "venue_id")
private Venue venue;
```

</div>

في Java الفعالية جواها **object** من نوع `Venue`، وفي الجدول **رقم**. و Hibernate بيربط ده بده.

‏![@ManyToOne: object في Java، ورقم في الجدول](slides/board/w6-relation.svg)

🔴 **قبل ما تشغّل `w6-07`:** امسح جدول `events` القديم (مفيهوش `venue_id`). من pgAdmin: كليك يمين ←
Delete/Drop، أو:

<div dir="ltr">

```bash
PGPASSWORD=eventia "/c/Program Files/PostgreSQL/18/bin/psql.exe" -h localhost -U eventia -d eventia -c "DROP TABLE IF EXISTS events;"
```

</div>

اللوج هيطبع (اتشغّل):

<div dir="ltr">

```sql
create table venues (id bigint generated by default as identity, city varchar(255), name varchar(255), primary key (id))
alter table if exists events add constraint FK... foreign key (venue_id) references venues
```

</div>

**الكود.** `Venue` بكل طبقاته، زي `Event` بالظبط: entity، و `VenueRepository`، و `VenueService`،
و `VenueController` (`GET` و `POST` على `/api/venues`)، و `CreateVenueRequest` و `VenueDto`، و
`VenueNotFoundException` بـ 404. وفي الفعالية: الطلب فيه `venueId` (`@NotNull`)، والـ service بتجيب
المكان بـ `getVenue` أو 404، والرد فيه `venueName`.

<div dir="ltr">

```bash
curl -i -X POST http://localhost:8080/api/venues -H 'Content-Type: application/json' -d '{"name":"Main Hall","city":"Shebin El Kom"}'
curl -i -X POST http://localhost:8080/api/events -H 'Content-Type: application/json' -d '{"title":"Spring Boot Workshop","capacity":40,"startsAt":"2027-01-10T18:00:00","venueId":1}'
```

</div>

| الطلب | الرد | الـ SQL |
| --- | --- | --- |
| `POST /api/venues` | 201، id 1 | `insert into venues` |
| `POST /api/events` + `"venueId":1` | 201، `"venueName":"Main Hall"` | `select`، `select` (المكان)، `insert` |
| `POST /api/events` من غير `venueId` | 400، `venueId is required` | ولا سطر |
| `POST /api/events` + `"venueId":9` | 404، `no venue with id 9` | `select`، `select` |
| `GET /api/events/1` | 200 | **`select` واحد فيه `left join venues`** |

ولو حاولت تمسح المكان من psql والفعالية لسه بتشاور عليه:
`DELETE FROM venues WHERE id = 1;` ← `ERROR: ... violates foreign key constraint` (اتجرّب). الداتابيز
بتحمي نفسها.

**وده بالظبط المشروع:** كل جدول = entity و repository و service و controller و DTOs، وكل عمود آخره
`_id` = `@ManyToOne`.

---

## جرّب بنفسك

| اعمل إيه | هتشوف إيه |
| --- | --- |
| على `w5-17`: POST، اقفل التطبيق، شغّله، GET على الـ id | 404: الفعالية راحت |
| على `w6-06`: نفس الكلام | 200: الفعالية عايشة |
| على `w6-06`: غيّر العنوان من pgAdmin، و GET | العنوان الجديد |
| على `w6-07`: امسح المكان من pgAdmin والفعالية بتشاور عليه | 🔴 PostgreSQL بيرفض: foreign key |

---

## مشاكل ممكن تقابلك

| اللي بيحصل | السبب | الحل |
| --- | --- | --- |
| التطبيق مش بيقوم، واللوج فيه `Connection refused` | PostgreSQL مش شغّال | Services في ويندوز ← postgresql-x64-18 ← Start |
| `password authentication failed for user "eventia"` | الـ user مش متعمل | الخطوة ٢ في [PostgreSQL](#قبل-أي-حاجة-postgresql) |
| `database "eventia" does not exist` | الداتابيز مش متعملة | نفس الخطوة |
| POST بيرجّع 409 على عنوان جديد عليك | الجدول فيه داتا من تجربة قبل كده | `TRUNCATE` اللي فوق |
| الـ id طلع 5 مش 1 | نفس السبب | نفس الحل |
| على `w6-07`: أخطاء غريبة أو 500 مع فعاليات قديمة | جدول `events` قديم، صفوفه من غير مكان (مجرّبناهاش) | `DROP TABLE events` وشغّل تاني |

---

## تذاكر منين

| | |
| --- | --- |
| ‏JPA و Spring Data في Spring Boot | https://docs.spring.io/spring-boot/reference/data/sql.html |
| أسامي الميثودز (query methods) | https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html |
| العلاقات (`@ManyToOne`) | https://hibernate.org/orm/documentation/ |

---

## وبعد كده

ده آخر سكشن شرح. معاك دلوقتي كل اللي محتاجه عشان تعمل API كامل: controller و service و
repository، و validation، وأخطاء بشكل واحد، وداتابيز حقيقية، وجداول بينها علاقات.

**المشروع:** في فولدر [`project/`](project). عشر مشاريع، كل واحد ليه `schema.sql` و ERD، والـ
[README بتاعه](project/README.md) فيه الخطوات. شغّل الـ schema، و `ddl-auto=validate`، واعمل entity
لكل جدول و `@ManyToOne` لكل `_id`، وبعدين CRUD لكل entity، والـ rules اللي في `REQUIREMENTS.md` بتاع مشروعك. واعمل كل خطوة commit لوحدها، زي ما عملنا هنا.

بالتوفيق.

---

‏Eng. Mohamed Shehab

</div>
