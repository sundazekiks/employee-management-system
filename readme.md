# Overview

I wanted to deepen my understanding of how an application talks to a relational database. This project is a console-based Employee Management System for a single manager, built with Java, Spring Boot, Spring Data JPA, and PostgreSQL. It has no login, no web layer, and no REST API. The manager runs it from the terminal and works through a numbered menu.

The program stores all of its data in a PostgreSQL database, and it reaches that database through Spring Data JPA (Hibernate). Entities map to tables, repositories run the queries, and a service layer holds the business rules and validation. The console layer only handles input and output.

**What the software does:**

- Create and edit departments and employees.
- Show the head count for each department.
- List employees, either all of them or filtered by department.
- Calculate the total monthly salary expense for each department, using a grouped query instead of loading every employee into memory.
- Record the hours each employee works per day.
- Deactivate employees instead of deleting them, so work history stays intact.

**How to use it:**

1. Start PostgreSQL. With Docker:
   ```bash
   docker run --name ems-postgres \
     -e POSTGRES_DB=employee_db \
     -e POSTGRES_USER=postgres \
     -e POSTGRES_PASSWORD=changeme \
     -p 5432:5432 -d postgres:16
   ```
2. Build and run the app (use a real terminal, since some IDE consoles handle `Scanner` input poorly):
   ```bash
   mvn clean package
   java -jar target/employee-management-0.0.1-SNAPSHOT.jar
   ```
   Or, during development:
   ```bash
   mvn spring-boot:run
   ```
3. Choose an option from the menu:
   ```
   ===== Employee Management System =====
   1. List departments (with head counts)
   2. List employees
   3. Add department
   4. Edit department
   5. Add employee
   6. Edit employee
   7. Department salary expenses
   8. Log work hours
   0. Exit
   ```
   - Dates use the format `yyyy-MM-dd`.
   - When editing, press Enter to keep a field's current value.
   - Invalid input never crashes the app. It re-prompts or returns you to the menu.

**Purpose for writing this software:**

I wrote this project to practice designing a relational schema, mapping it to Java entities, and writing real queries against it. It also gave me practice with a layered architecture (console, service, repository, model), safe handling of user input, and correct handling of money values with `BigDecimal`.

[Software Demo Video](http://youtube.link.goes.here)

# Relational Database

I am using **PostgreSQL 14+**, a relational database that stores data in tables linked by primary and foreign keys. Hibernate generates the schema during development (`ddl-auto=update`). The equivalent SQL is below.

**Structure:**

```
Department 1 ────── * Employee 1 ────── * WorkLog
```

| Table | Columns | Notes |
|---|---|---|
| `department` | `id` (PK), `name` | `name` is NOT NULL and UNIQUE (max 100 characters). |
| `employee` | `id` (PK), `first_name`, `last_name`, `address`, `start_date`, `created_at`, `is_active`, `department_id` (FK), `salary` | `department_id` references `department(id)`. `salary` is stored as a string (`FIRST_G`, `SECOND_G`, `THIRD_G`) and restricted by a CHECK constraint. `is_active` defaults to `TRUE`. `created_at` is set automatically. |
| `work_log` | `id` (PK), `employee_id` (FK), `work_date`, `hours_worked`, `created_at` | `employee_id` references `employee(id)`. `hours_worked` is `NUMERIC(4,2)` and must be between 0 and 24. The pair `(employee_id, work_date)` is UNIQUE, so there is one entry per employee per day. Logging again for the same day updates the existing row. |

```sql
CREATE TABLE department (
    id    BIGSERIAL PRIMARY KEY,
    name  VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE employee (
    id             BIGSERIAL PRIMARY KEY,
    first_name     VARCHAR(100) NOT NULL,
    last_name      VARCHAR(100) NOT NULL,
    address        VARCHAR(255) NOT NULL,
    start_date     DATE         NOT NULL,
    created_at     TIMESTAMP    NOT NULL DEFAULT NOW(),
    is_active      BOOLEAN      NOT NULL DEFAULT TRUE,
    department_id  BIGINT       NOT NULL REFERENCES department(id),
    salary         VARCHAR(20)  NOT NULL
                   CHECK (salary IN ('FIRST_G', 'SECOND_G', 'THIRD_G'))
);

CREATE TABLE work_log (
    id           BIGSERIAL PRIMARY KEY,
    employee_id  BIGINT        NOT NULL REFERENCES employee(id),
    work_date    DATE          NOT NULL,
    hours_worked NUMERIC(4,2)  NOT NULL CHECK (hours_worked >= 0 AND hours_worked <= 24),
    created_at   TIMESTAMP     NOT NULL DEFAULT NOW(),
    CONSTRAINT uq_work_log_employee_date UNIQUE (employee_id, work_date)
);

CREATE INDEX idx_employee_department ON employee(department_id);
CREATE INDEX idx_work_log_employee   ON work_log(employee_id);
```

**Design decisions:**

- Salary is a pay-grade enum (`1st G`, `2nd G`, `3rd G`) stored with `@Enumerated(EnumType.STRING)`, so reordering the enum can never corrupt existing data. Each grade carries a monthly amount, which is used to total department expenses.
- Records are never deleted. Employees are deactivated with `is_active`, which keeps their work logs valid.
- Head counts and expense totals include **active employees only**.

# Development Environment

**Tools:**

- IDE of choice for Java development (run the app itself from a real terminal)
- Maven for builds and dependency management
- PostgreSQL 14+ (run locally through Docker with the `postgres:16` image)
- Git and GitHub for version control

**Language and libraries:**

- Java 17+
- Spring Boot 3.x
- Spring Data JPA (Hibernate) for persistence
- PostgreSQL JDBC driver (`org.postgresql:postgresql`)
- `spring-boot-starter-validation` for input validation
- `spring-boot-starter-test` for testing
- No `spring-boot-starter-web`. The app sets `spring.main.web-application-type=none`, so it exits cleanly when the manager quits.

**Project structure:**

```
src/main/java/com/example/ems/
├── model/        JPA entities and the Salary enum
├── repository/   Spring Data interfaces and custom @Query methods
├── service/      Business rules, validation, @Transactional
├── dto/          Projections for head count and expense reports
└── console/      CommandLineRunner, safe Scanner helpers, menu handlers
```

# Useful Websites

- [Spring Boot Reference Documentation](https://docs.spring.io/spring-boot/index.html)
- [Spring Data JPA Reference](https://docs.spring.io/spring-data/jpa/reference/)
- [Hibernate ORM Documentation](https://hibernate.org/orm/documentation/)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [PostgreSQL Docker Image](https://hub.docker.com/_/postgres)
- [Baeldung: Spring Data JPA Tutorials](https://www.baeldung.com/learn-jpa-hibernate)

# Future Work

- Decide and set the real monthly amounts for each salary grade (they are currently placeholders), and confirm whether 1st G is the highest or lowest grade
- Add work-hours reports (per employee, per department, per month)
- Add a menu shortcut to deactivate or reactivate an employee
- Add employee search by name
- Add a way to move a department's employees to another department
- Show expenses in a chosen currency and as an annual figure, not just monthly
- Replace `ddl-auto=update` with Flyway or Liquibase migrations
- Move the database password into an environment variable (for example `${DB_PASSWORD}`)
- Export reports to CSV
- Add unit tests for the services and `@DataJpaTest` tests for the repository queries