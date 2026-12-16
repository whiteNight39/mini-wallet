# Mini Wallet

The backend for Mini Wallet, built with Kotlin, Spring Boot and PostgreSQL. What to build is in the Mini Wallet PRD.

This starter has one working example, FAQs, so you can see how the code is laid out. Build each feature the same way, then delete the FAQ code when you no longer need it.

## Run it

You need JDK 21 (Gradle downloads it if it's missing). The database is a shared dev database that's already set up, so you don't install PostgreSQL.

1. Copy `src/main/resources/application-example.properties` to `application-dev.properties` in the same folder.
2. Replace its three `datasource` lines with the ones you were given. Git ignores this file: the password must never be committed, pasted in chat or put anywhere else in the code.
3. Run `./gradlew bootRun` (on Windows: `gradlew.bat bootRun`). The migrations in `src/main/resources/db/migration` create the tables when the app starts.
4. Open http://localhost:8080/swagger-ui.html and try `POST /api/faqs`, then `GET /api/faqs`.

To look inside the database, connect a client such as DataGrip or pgAdmin with the same details.

## Test

`./gradlew test`. The tests need no database: the database layer is replaced with mocks.

## How the code is laid out

```
src/main/kotlin/com/qucoon/miniwallet/
  controller/            receives the HTTP request, hands it to a service      FaqController
  service/               the business rules                                    FaqService
  repository/database/   talks to the database                                 FaqRepository
    query/               the SQL, one file per table                           FaqQuery
  model/entity/          one class per table row                               Faq
  model/request/         what a client sends                                   FaqCreateRequest
  model/response/        what we send back                                     FaqResponse, BaseResponse
  exception/             errors, and how they become response codes
  config/                database, JSON and Swagger setup
src/main/resources/db/migration/   the SQL that creates and changes tables     V1__faq.sql
src/test/kotlin/...                tests                                       FaqServiceTest, FaqControllerTest
```

A request goes `FaqController` → `FaqService` → `FaqRepository` → `FaqQuery` → database, and the answer comes back the same way. Follow one request through those files before you write your own.

## Rules to follow

- **Controllers stay thin.** They receive the request and call a service. Rules go in the service.
- **SQL lives in a `*Query.kt` file.** Repositories run it with JDBI. Bind values by name (`:email`); never paste them into the SQL string.
- **Request and response classes go in `model/request` and `model/response`,** never inside a controller or service. Entities are turned into response classes before they leave the service.
- **Every response is HTTP 200** with a `responseCode` (`00` = success) and a `responseMessage`. For an error, throw an exception from `exception/CustomException.kt`:

  | Exception | Code |
  | --- | --- |
  | `BadRequestException`, a failed `@Valid` | 106 |
  | `UnauthorizedAccessException`, `AccessNotAllowedException` | 107 |
  | `UnableToLocateRecordException` | 25 |
  | `IncorrectPasswordException` | 86 |
  | `NotSufficientFundsException` | 51 |
  | `DuplicateTransactionException` | 26 |
  | `RecordAlreadyExistException` | 117 |
  | anything unexpected | 22 |

- **Logging:** `private val logger = KotlinLogging.logger {}`, not `println`. Never log passwords, PINs or tokens.
- **Money** is never a `Double` or `Float`.

## Database rules

- Tables are `public.mw_<name>`, for example `public.mw_customer`.
- Column names are lowercase with no underscores, and start with the table's name in the singular: `customerid`, `customeremail`.
- Constraints are named `pk__<table>__<column>`, `uq__…`, `fk__…`, `ck__…`, using the column without its prefix: `pk__mw_customer__id`.
- Text columns are `CITEXT` (text that ignores upper and lower case when compared).
- **Never edit a migration that has already run.** To change a table, add a new file with the next number, for example `V2__customer.sql`.
