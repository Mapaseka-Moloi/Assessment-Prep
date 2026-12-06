# PRACTICE Supplementary Assessment — OOP Module

> **This is a practice paper written for revision. It is not the real assessment.** It uses a new
> scenario (PedalPoint) and covers every learning outcome in the same format as the SwiftParcel
> summatives. Sit it **in one 3-hour sitting, closed notes**, then mark yourself with the memo.
> Do not open the memo until you have finished.

## Learning Outcomes

| Learning Outcome | Section |
|---|---|
| Project Management / Agile | Section 1 |
| OOP / Greenfield Development | Section 2 |
| Brownfields Development / Refactoring | Section 3 |
| Build Pipelines / Release | Section 4 |
| Relational Database Design and SQL | Section 5 |
| Testing / Systems Design (UML) | Section 6 |
| Web Development | Section 7 |

## Duration

**Total time: 3 hours** (170 minutes of work plus 10 minutes to review)

| Section | Recommended Time |
|---|---|
| Section 1 — Project Management | 15 minutes |
| Section 2 — OOP and Greenfield Development | 40 minutes |
| Section 3 — Brownfields Development | 25 minutes |
| Section 4 — Build and Release Management | 20 minutes |
| Section 5 — Databases and SQL | 35 minutes |
| Section 6 — Testing and Systems Design | 15 minutes |
| Section 7 — Web Development | 20 minutes |

## Scoring

| Section | Marks |
|---|---|
| Section 1 — Project Management | 13 |
| Section 2 — OOP and Greenfield Development | 20 |
| Section 3 — Brownfields Development | 14 |
| Section 4 — Build and Release Management | 14 |
| Section 5 — Databases and SQL | 17 |
| Section 6 — Testing and Systems Design | 10 |
| Section 7 — Web Development | 12 |
| **Total** | **100** |

To pass, you need **60% or higher**. Mark yourself honestly: "I knew that" earns nothing. Only
what is written down earns marks.

---

## The Scenario

**PedalPoint** is a Johannesburg bicycle-hire company. Riders pick a bike up at a hire station, ride
it, and return it to any station. The fleet has city bikes, e-bikes and electric cargo bikes.

This repository is **one Maven project**: `pedalpoint-service`.

| Package (under `src/main/java/za/co/wethinkcode/pedalpoint/`) | What it is | Used in |
|---|---|---|
| `fleet/` | A brand-new fleet module that you build from scratch | Section 2 |
| `rental/` | The existing hire-rules code, written by a previous team | Section 3 |
| `Main`, `Database`, `DatabaseSchema`, `pom.xml`, pipeline | Entry point, database and build | Sections 4 and 5 |

Q7.1 uses a separate starter module, `webdev/`, which is not part of the Maven project.

The project compiles from the start. **Keep it compiling as you work.** A compile error anywhere
stops every test in the project from running.

Write all written answers in `answers.txt`, under the matching heading. Do not change the format of
the file or create a new one. Diagrams (Q5.1 and Q6.3) are drawn in your GitLab wiki in the real
assessment; for practice, use the wiki, diagrams.net, or pencil and paper, and describe what you
drew in `answers.txt`.

Run the tests with:

```bash
mvn test -Dtest='za.co.wethinkcode.pedalpoint.fleet.*Test'   # Section 2
mvn test -Dtest=RentalRulesServiceTest                       # Section 3
mvn test -Dtest=DatabaseSchemaTest                           # Section 5
```

---

# Section 1 — Project Management *(13 marks)*

## Scenario

PedalPoint's first mobile app was built using the Waterfall model. Requirements were gathered and
signed off over 14 months. Six months of building followed, and testing began in the final two months.
When the app launched, riders could not unlock e-bikes, because the lock hardware had never been
integrated until the testing phase. In the meantime the business had introduced a student discount
and changed its pricing twice, and none of that was in the signed-off requirements. The project
finished eight months late.

You have been brought in as the project manager for **PedalPoint Go v2**, a rewrite built by a new
team of five developers using Scrum with two-week sprints.

| Task | Marks | What earns marks |
|---|---|---|
| Q1.1 — Waterfall vs Agile | 4 | Accurate definition of both (1), contrast on feedback, change and risk (1), applied to the unlock failure and the pricing changes (1), one honest trade-off or situation where Waterfall still fits (1) |
| Q1.2 — The Scrum framework | 5 | Roles (1.5), events with purpose (1.5), artifacts and their commitments (1), a concrete Definition of Done and why done is not coded (1) |
| Q1.3 — User stories and planning | 4 | Q1.3.1 (2), Q1.3.2 (1), Q1.3.3 (1) |

### Q1.1 — Waterfall vs Agile *(4 marks)*

Define Waterfall and Agile and contrast them. Use PedalPoint's failed first app to explain why a
phase-by-phase process produced these symptoms, and how short time-boxed sprints would have
exposed them earlier. Finish by giving one honest trade-off of Agile, or one situation where
Waterfall is still a reasonable choice.

### Q1.2 — The Scrum Framework *(5 marks)*

1. Name the three Scrum roles and state what each one is accountable for.
2. Name the five Scrum events (including the sprint itself) and give each one's purpose in one line.
3. Name the three Scrum artifacts and the commitment attached to each.
4. Write a **Definition of Done** of at least four concrete items for PedalPoint Go v2, and explain
   why "the developer says it is coded" is not the same as done.

### Q1.3 — User Stories and Planning *(4 marks)*

**Q1.3.1** The product owner writes this backlog item: *"As the system, I want a MySQL database so
that data is stored."* Give two things wrong with it, using the INVEST criteria. Rewrite it as a
proper user story, with **at least two** acceptance criteria in Given/When/Then form. *(2 marks)*

**Q1.3.2** The epic *"As a rider, I want to hire an e-bike from my phone"* is too big for one sprint.
Split it into three stories. Explain why you split it into vertical slices instead of layers such
as "database", "API" and "screens". *(1 mark)*

**Q1.3.3** The team's velocity is 20 story points per sprint. The top of the backlog, in priority
order, is estimated at 8, 5, 13 and 3 points. What do you commit to in the next sprint, and what do
you do about the 13-point item? *(1 mark)*

---

# Section 2 — OOP and Greenfield Development *(20 marks)*

## Scenario

PedalPoint is adding a new **fleet** module to `pedalpoint-service`, built from scratch. Every bike
has an id, a model, a current station, an odometer and a hired flag. Bikes come in three types, each
priced differently. E-bikes and cargo bikes have batteries; city bikes do not.

All of the work for this section is in the `fleet` package.

| Task | Marks | What earns marks |
|---|---|---|
| Q2.1 — Implementation | 12 | `(fleet tests passed / total fleet tests) × 12` |
| Q2.2 — OOP theory | 8 | Pillars (4), abstract class vs interface (2), overriding and `super` (2) |

### Class Hierarchy

```
Bike  (abstract)
├── CityBike
├── EBike        implements Chargeable
└── CargoBike    implements Chargeable

Interface: Chargeable   (provided, do not modify)
Class:     HireStation  (holds the bikes at one station)
```

The skeleton classes already contain their constructors and public methods, so the project
compiles. Each method body is a placeholder that throws `UnsupportedOperationException`.
**The design is yours to complete:** declare the fields, decide what is `abstract`, add the
`extends` and `implements` relationships, call `super(...)`, and replace every placeholder.
The tests check all of these.

> **Do NOT modify any test files or `Chargeable.java`.**

---

### Q2.1 — Implementation *(12 marks)*

Work through the steps **in order**.

#### Step 1 — Read `Chargeable` (provided)

| Member | Details |
|---|---|
| `LOW_BATTERY_THRESHOLD` | Constant, `20` |
| `getBatteryPercent()` | Returns the battery level, 0 to 100 |
| `chargeTo(int)` | Sets the battery level |
| `needsCharge()` | A **default method**: true when the level is below the threshold |

#### Step 2 — Implement `Bike` (abstract)

| Field | Type | Details |
|---|---|---|
| `bikeId` | `String` | Private and **immutable** |
| `model` | `String` | Private and **immutable** |
| `station` | `String` | Private |
| `odometerKm` | `double` | Private. Starts at `0`. |
| `hired` | `boolean` | Private. Starts as `false`. |

| Method | Details |
|---|---|
| Constructor `(bikeId, model, station)` | Throws `IllegalArgumentException` if `bikeId` is `null` or blank. |
| `getBikeId()`, `getModel()`, `getStation()` | Getters. No setters for id or model. |
| `moveToStation(String)` | Updates the station. Throws `IllegalStateException` if the bike is currently hired; throws `IllegalArgumentException` if the new station is `null` or blank. |
| `getOdometerKm()`, `isHired()` | Getters. |
| `checkOut()` | Marks the bike hired. Throws `IllegalStateException` if it is already hired. |
| `checkIn(double kmRidden)` | Throws `IllegalStateException` if the bike is not hired; throws `IllegalArgumentException` if `kmRidden` is negative (the bike must stay hired and the odometer unchanged). Otherwise adds the distance and marks the bike available. |
| `toString()` | Includes the bike type, id, model and station. |
| `dailyRate()` | **Abstract.** Daily hire price in Rands. |
| `bikeType()` | **Abstract.** Short label, e.g. `"City"`. |

#### Step 3 — Implement `CityBike`, `EBike`, `CargoBike`

All three extend `Bike`. Use `@Override` on every overridden method.

| | `CityBike` | `EBike` | `CargoBike` |
|---|---|---|---|
| Extra private fields | `gears` (immutable) | `batteryKwh` (immutable), battery level | `maxLoadKg` (immutable), battery level |
| Implements | — | `Chargeable` | `Chargeable` |
| Constructor extra | `gears`; throws `IllegalArgumentException` if `<= 0` | `batteryKwh`; throws `IllegalArgumentException` if `<= 0`. Battery starts at `100`. | `maxLoadKg`; throws `IllegalArgumentException` if `<= 0`. Battery starts at `100`. |
| `dailyRate()` | `DAILY_RATE` | `BASE_RATE + batteryKwh × RATE_PER_KWH` | `BASE_RATE + maxLoadKg × RATE_PER_KG` |
| `bikeType()` | `"City"` | `"E-Bike"` | `"Cargo"` |
| `chargeTo(int)` | — | Sets the level. Throws `IllegalArgumentException` outside 0 to 100. | Same as `EBike` |
| `checkOut()` | inherited | **Override.** Throws `IllegalStateException` if the battery `needsCharge()`; otherwise performs the normal check-out. A failed check-out leaves the bike available. | Same as `EBike` |
| `checkIn(km)` | inherited | **Override.** Performs the normal check-in, **then** drains `(int)(km × DRAIN_PERCENT_PER_KM)` percent. The level never drops below 0. If the normal check-in throws, nothing drains. | Same as `EBike` |
| Getters | `getGears()` | `getBatteryKwh()`, `getBatteryPercent()` | `getMaxLoadKg()`, `getBatteryPercent()` |

> The constants (`BASE_RATE`, `DRAIN_PERCENT_PER_KM` and so on) are already declared in each skeleton.
> **Hint:** inside a subclass, the parent's private fields are not visible; use the parent's methods.

#### Step 4 — Implement `HireStation`

| Field | Type | Details |
|---|---|---|
| `stationName` | `String` | Private and immutable |
| `bikes` | `List<Bike>` | Private. Every bike at this station. |

| Method | Details |
|---|---|
| Constructor | Accepts `stationName`. Starts with no bikes. |
| `getStationName()` | Getter. |
| `addBike(Bike)` | Throws `IllegalArgumentException` if the bike is `null` or a bike with the same id is already present. |
| `findBike(String id)` | Returns the `Bike`, or `null`. |
| `getBikes()` | Returns an **unmodifiable** view. |
| `availableBikes()` | A **new** list of bikes that are not hired. |
| `chargeableBikes()` | A **new** `List<Chargeable>` of every bike that is `Chargeable` (hint: `instanceof`). |
| `bikesNeedingCharge()` | The chargeable bikes whose `needsCharge()` is true. |
| `totalDailyRateOfAvailableBikes()` | Sum of `dailyRate()` over available bikes; `0.0` if none. |
| `averageOdometerKm()` | Mean odometer over **all** bikes; `0.0` if there are none. |
| `bikesByOdometerDescending()` | A **new** list, most kilometres first; ties broken by `bikeId` ascending. The station's own list must not be reordered. |
| `bikesByType()` | A `Map<String, List<Bike>>` keyed by `bikeType()`, keys in alphabetical order, bikes in the order they were added. |

---

### Q2.2 — OOP Theory *(8 marks)*

**Q2.2.1** *(4 marks)* For **each** of the four pillars of OOP:

1. Name it and define it in your own words.
2. Say how you recognise it when reading code: which keywords or patterns give it away?
3. Point to one place in the `fleet` package (class plus field, method or declaration) where it
   appears, and say why that is an example of the pillar. *(Careful: a variable name is not a keyword,
   and "it appears in the file" is not an explanation.)*

**Q2.2.2** *(2 marks)* `Bike` is an abstract class but `Chargeable` is an interface. Explain two differences
between an abstract class and an interface, and explain why `Chargeable` is correctly an interface
rather than a second abstract class that `EBike` and `CargoBike` extend.

**Q2.2.3** *(2 marks)* In `EBike`, `checkOut()` has the same name as a method in `Bike`. Explain what makes it
an **override** and not an **overload**. Then explain why it calls `super.checkOut()` instead of copying
the body of `Bike.checkOut()`.

---

# Section 3 — Brownfields Development *(14 marks)*

## Scenario

The `rental` package holds PedalPoint's existing hire rules, written by a team that has since left.
`RentalRulesService` decides whether a rider may hire a type of bike (`canRent`) and what a hire costs
(`quote`). It works, and `RentalRulesServiceTest` covers it, but both methods are hard to read, and
the business wants a new rule next sprint.

| Task | Marks | What earns marks |
|---|---|---|
| Q3.1 — Greenfield vs brownfield | 2 | Accurate distinction using `fleet` and `rental` (1), one challenge for each with how it changes how you work (1) |
| Q3.2 — Refactoring | 3 | Definition (1), distinction from bug fixes, features and rewrites (1), three named smells in `quote` with a technique for each (1) |
| Q3.3 — Changing code safely | 3 | Names the approach and the cycle with exit criteria (2), what to do when legacy code has no tests (1) |
| Q3.4 — Practical | 6 | (a) refactor with tests green (2); (b) the new rule, test first (4) |

### Q3.1 — Greenfield vs Brownfield *(2 marks)*

Explain the difference between greenfield and brownfield development, using the `fleet` and `rental`
packages as your examples. Give one challenge specific to each, and say how it changes the way a
developer works.

### Q3.2 — Refactoring *(3 marks)*

Explain what refactoring is and how it differs from fixing a bug, adding a feature, and rewriting.
Then identify **three** specific problems (code smells) in `RentalRulesService.quote`, and name a
refactoring technique that would fix each.

### Q3.3 — Changing Code Safely *(3 marks)*

Name the development approach you will follow to add the new rule in Q3.4(b), and walk through
each stage of its cycle, saying what you do at each stage and how you know to move on. Then explain
what you would do **before** refactoring if `RentalRulesService` had no tests at all.

### Q3.4 — Practical *(6 marks)*

Work in `rental/RentalRulesService.java`. **Do not edit existing tests to make them pass.**

**(a) Refactor** `quote` *(2 marks)* so that it is readable, while every test in `RentalRulesServiceTest`
stays green. A marker will check for: no duplicated discount logic, no nesting deeper than two levels,
no unexplained numbers, and each rate or discount defined in exactly one place.

**(b) New rule** *(4 marks)*: *a cargo bike may be hired for at most 5 days at a time unless the rider
is a MEMBER; asking `quote` for more throws `IllegalStateException`.*

Use the approach from Q3.3. **Write at least two tests of your own in `RentalRulesServiceTest` first, commit
them while they fail, and only then implement the rule.** Your git log is the evidence. Your implementation is
also run against hidden tests for the rule.

---

# Section 4 — Build and Release Management *(14 marks)*

| Task | Marks | What earns marks |
|---|---|---|
| Q4.1 — Versions and snapshots | 3 | Q4.1.1 (1), Q4.1.2 correct version with a justification for each change (2) |
| Q4.2 — "It builds, but it won't run" | 4 | Each of two problems found and fixed in `pom.xml` (1 each) and explained (1 each) |
| Q4.3 — Complete the pipeline | 4 | Stages, jobs and order (1), downloadable jar (1), JUnit report and branch restriction (1), why the order matters (1) |
| Q4.4 — Build tools and the `pom.xml` | 3 | Build tool (1), dependency and scopes (1), lifecycle (1) |

### Q4.1 — Versions and Snapshots *(3 marks)*

The project version is `2.3.0-SNAPSHOT`. The last version released to customers was `2.2.4`.

**Q4.1.1** What does `-SNAPSHOT` mean, and why must a snapshot never be handed to customers? *(1 mark)*

**Q4.1.2** Since `2.2.4` these changes have been merged:

- A defect was fixed where `quote` charged the fines surcharge twice.
- A new public method, `quoteWithExtras(...)`, was added. No existing method changed.
- The public method `canRent(Rider, BikeKind)` was **renamed** to `isEligible(...)`. A partner team's app still calls `canRent`.

The team plans to release as `2.3.0`. Is that right? State the version you would release and justify it
against **each** change. *(2 marks)*

### Q4.2 — "It Builds, But It Won't Run" *(4 marks)*

```bash
make package
java -jar target/pedalpoint-service-jar-with-dependencies.jar
```

The build succeeds, but the jar does not run properly. Find **every** cause in `pom.xml` and fix it so
the jar runs to the end and creates `pedalpoint.db`. There is more than one problem; fixing one reveals
the next. In `answers.txt`, explain each cause and why the tests were unaffected.

> Do not change any Java code. You can look up artifacts on [Maven Central](https://mvnrepository.com/repos/central).

### Q4.3 — Complete the Pipeline *(4 marks)*

Complete `.gitlab-ci.yml` so that the pipeline:

1. **compiles**, then **tests**, then **packages**, each job running the matching `Makefile` target;
2. keeps the built jar so it can be downloaded from the pipeline page, deleting it after one week;
3. publishes the JUnit test report from the test job;
4. runs the package job **only on the default branch**.

Then, in `answers.txt`, explain why the stages must run in this order.

> You are allowed to use the [GitLab CI/CD YAML docs](https://docs.gitlab.com/ci/yaml/).

### Q4.4 — Build Tools and the `pom.xml` *(3 marks)*

**Q4.4.1** What is a build tool? Give two jobs it automates and name one build tool. *(1 mark)*

**Q4.4.2** For the `junit-jupiter` dependency, say what `groupId`, `artifactId`, `version` and `scope`
each tell Maven. Then say which of the scopes `compile`, `provided`, `runtime` and `test` end up inside
`jar-with-dependencies`. *(1 mark)*

**Q4.4.3** Which lifecycle phases run when you type `mvn package`? What is the difference between
`mvn package` and `mvn install`? *(1 mark)*

---

# Section 5 — Databases and SQL *(17 marks)*

| Task | Marks | What earns marks |
|---|---|---|
| Q5.1 — Draw the ERD | 6 | Tables and columns (2), keys (2), the many-to-many relationship (1), cardinality and labels (1) |
| Q5.2 — Create the schema | 5 | `(DatabaseSchemaTest tests passed / 18) × 5` |
| Q5.3 — SQL queries | 6 | 1 mark per query, correct result |

## Part A — Design

### Q5.1 — Draw the ERD *(6 marks)*

PedalPoint's workshops service the fleet. This is how the workshop manager describes the business:

> 1. PedalPoint runs several **workshops**. Each has a workshop code that no other workshop shares (for example `JHB-W1`), a name and a city.
> 2. Every **mechanic** works out of exactly one workshop. We record the employee number (no two mechanics share one), full name and hourly rate, which can never be negative. A workshop that has just opened may not have any mechanics yet.
> 3. Every **bike** has a bike tag that no other bike shares, and a model.
> 4. A **service job** is one mechanic working on one bike. Mechanics are sometimes lent to another workshop, so every job must record the workshop where it was done. We record when the job was opened and when it was closed, and the minutes of labour. We don't know the closing time or the labour minutes until the job is finished.
> 5. A bike can have many jobs over its life, and a mechanic can do many jobs.
> 6. The **parts** catalogue has a part number (unique), a description and the current unit price.
> 7. A job can use many parts, and a part can be used on many jobs. For every part used on a job we record the **quantity** (at least 1) and the **unit price charged at the time**, because the catalogue price changes. A part can appear at most once on the same job.

> You are **not** writing any SQL here. Use the SQLite types `integer`, `text` and `real` and crow's foot notation.

Draw the ERD. For every table show each column with its type and whether it is `PK`, `FK`, `NOT NULL` or
`UNIQUE`. Every relationship must have crow's foot notation on **both** ends and a label.
In `answers.txt`, list each table, its primary key and its foreign keys, and say which relationship is
many-to-many and how you resolved it.

## Part B — Implementation

### Q5.2 — Create the Schema *(5 marks)*

Implement `DatabaseSchema.createSchema(Connection)` so that it creates the four tables below using plain
SQL `CREATE TABLE` statements (and one `CREATE INDEX`), executed through the JDBC `Connection`.
Think about the order in which the tables must be created.

| Table | Column | Type | Rules |
|---|---|---|---|
| `stations` | `id` | integer | primary key |
| | `station_code` | text | required, no two stations share one |
| | `name` | text | required |
| | `suburb` | text | required |
| | `capacity` | integer | required, must be greater than 0 |
| `riders` | `id` | integer | primary key |
| | `email` | text | required, unique |
| | `full_name` | text | required |
| | `phone` | text | optional |
| | `membership` | text | required, one of `CASUAL`, `MEMBER`, `STUDENT`; **defaults to `CASUAL`** |
| `bikes` | `id` | integer | primary key |
| | `bike_tag` | text | required, unique |
| | `kind` | text | required, one of `CITY`, `EBIKE`, `CARGO` |
| | `model` | text | required |
| | `home_station_id` | integer | required, refers to `stations` |
| | `retired_on` | text | optional |
| `hires` | `id` | integer | primary key |
| | `rider_id` | integer | required, refers to `riders` |
| | `bike_id` | integer | required, refers to `bikes` |
| | `pickup_station_id` | integer | required, refers to `stations` |
| | `return_station_id` | integer | optional (empty until returned), refers to `stations` |
| | `picked_up_at` | text | required |
| | `returned_at` | text | optional; if present it can not be earlier than `picked_up_at` |
| | `total_charge` | real | optional; if present it can not be negative |

**Stretch rule:** a bike can have **at most one open hire** (a hire with no `returned_at`) at a time, but
any number of closed ones. A plain `UNIQUE (bike_id)` is wrong. In `answers.txt`, say why, and what you used instead.

### Q5.3 — SQL Queries *(6 marks)*

Create the database (`java -jar` the packaged jar, or run `Main`), then load the sample data:

```bash
sqlite3 pedalpoint.db < resources/seed.sql
```

If the load fails, your schema from Q5.2 is wrong. Write one query for each of the following in
`answers.txt`, and run each to check it.

- **(a)** Each rider's full name and number of hires, **including riders with no hires**, most hires first, ties by name.
- **(b)** The names of stations that are the home of **more than 2** bikes, with the number of bikes.
- **(c)** Every open hire: the rider's full name, the bike tag, the pickup station's **name** and the pickup time, earliest first.
- **(d)** The tags of bikes that have **never** been hired.
- **(e)** For each pickup station **name**, the total `total_charge` of its **returned** hires, highest first.
- **(f)** Record that hire `8` was returned at `'2026-12-04 09:30'` to the station whose code is `'MEL-01'`, charging `80`. (Look the station up by its code; do not hard-code its id.)

---

# Section 6 — Testing and Systems Design *(10 marks)*

| Task | Marks | What earns marks |
|---|---|---|
| Q6.1 — Types of testing | 3 | Classifications with justification (2), regression testing (1) |
| Q6.2 — UML | 2 | What UML is for and how class and sequence diagrams differ (2) |
| Q6.3 — Diagrams | 5 | Class diagram (2), sequence diagram (2), written link between UML, Java and SQL (1) |

### Q6.1 — Types of Testing *(3 marks)*

PedalPoint runs three checks before a release:

1. `BikeTest`: creates a `CityBike` in memory and calls one method at a time. It uses no other class.
2. `DatabaseSchemaTest`: opens a real in-memory SQLite connection, runs `DatabaseSchema`, then inserts
   rows to see which are rejected.
3. A QA script run against the packaged jar: *"Given a casual rider with R120 in fines, when they try to
   rent a city bike, then the rental is refused."* The QA team has never seen the source code.

Name the type of testing each represents and justify each. Then explain what **regression testing** is,
and why running `BikeTest` again after you refactor is an example of it. *(3 marks)*

### Q6.2 — UML *(2 marks)*

What is UML and why do teams use it? Classify **class diagrams** and **sequence diagrams** (structural or
behavioural) and say what question each one helps a developer answer.

### Q6.3 — Diagrams *(5 marks)*

Draw both diagrams (wiki, diagrams.net or paper):

**(a)** A **class diagram** of `Bike`, `CityBike`, `EBike`, `CargoBike`, `Chargeable` and `HireStation`.
Show fields and methods with visibility and types (you may skip getters), mark what is abstract and what
is an interface, use the correct arrow for inheritance and for implementing an interface, and show the
relationship between `HireStation` and `Bike` with multiplicities. *(2 marks)*

**(b)** A **sequence diagram** of this scenario: a rider at a kiosk tries to hire an `EBike` whose battery is at 15%.
Show the kiosk, the `HireStation`, and the `EBike`, the messages between them in order, and use an
`alt` fragment to show both outcomes. *(2 marks)*

**(c)** In `answers.txt`: the relationship between a station and its bikes appears in the class diagram,
in the Java code and in the database. Describe how it is represented in each, and which side
"holds" the relationship in the Java and in the database. *(1 mark)*

---

# Section 7 — Web Development *(12 marks)*

Q7.1.1 has starter code in `webdev/station-board/`. It is not part of the Maven project. The other
questions are written, and each must be applied to the situation described.

| Task | Marks | What earns marks |
|---|---|---|
| Q7.1 — The browser side | 5 | Q7.1.1 the script works as described (3). Q7.1.2 a complete, ordered walkthrough that explains why each step happens (2) |
| Q7.2 — How a web app remembers you | 4 | 1 mark each for Q7.2.1 to Q7.2.4 |
| Q7.3 — Server-side vs client-side | 3 | 1 mark each for Q7.3.1 to Q7.3.3 |

### Q7.1 — The Browser Side *(5 marks)*

**Q7.1.1** Complete `webdev/station-board/js/board.js` *(3 marks)*. Do not change `index.html`. Open it in a browser to try it.

- Clicking a bike (anywhere inside its `<li>`, including on the bold text) shows `Selected: ` followed by the bike's id and its type in brackets in `#status`, for example `Selected: EB-201 (E-Bike)`. Read both from the element's `data-` attributes.
- Only one bike has the class `selected` at a time.
- Clicking the **Clear selection** button restores the status to `No bike selected` and clears the selection.
- Use **one** click listener on the list rather than one per bike.

**Q7.1.2** Walk through what happens from the moment the rider types the page's address into the browser until clicking
`EB-201` shows `Selected: EB-201 (E-Bike)`. Explain why each step happens. *(2 marks)*

### Q7.2 — How a Web Application Remembers You *(4 marks)*

A rider logs in to PedalPoint's web app with their email, then books a bike.

**Q7.2.1** Explain the difference between an HTTP `GET` and `POST` request. Which should the booking form use, and what goes wrong if it uses the other? *(1 mark)*

**Q7.2.2** HTTP is **stateless**. Explain what that means, and how the server can still tell that the booking request comes from the rider who logged in. *(1 mark)*

**Q7.2.3** The app uses **Model–View–Controller**. Give the job of each part and what each does in the "book a bike" journey. *(1 mark)*

**Q7.2.4** After the booking is saved, the server replies with a redirect to a confirmation page instead of returning the page directly. Name this pattern, give the status code and header involved, and explain what goes wrong without it. *(1 mark)*

### Q7.3 — Server-Side vs Client-Side Page Generation *(3 marks)*

PedalPoint's `/availability` page lists the bikes available at a station. It could be generated on the server or in the browser.

**Q7.3.1** Explain server-side and client-side page generation for this page: where the work happens and what the browser receives. *(1 mark)*

**Q7.3.2** In the client-side approach the browser asks for data, such as `GET /api/stations/MAB-01/bikes`. What is an API endpoint, why does it usually return JSON, and what status code should it return for a station that does not exist? *(1 mark)*

**Q7.3.3** Two new requirements arrive: (i) the list must refresh every 15 seconds without a page reload; (ii) the page must still list bikes for visitors with JavaScript switched off, and be readable by search engines. Which approach meets each, and is there a way to meet both? *(1 mark)*

---

### End of Assessment

When you finish: run `mvn clean compile test-compile` to confirm it compiles, then mark yourself with the memo.
