# Java Academy Demos

Code from the in-class demos. New demos are added as the course goes.

## Setup (once)

1. Clone this repo:
   ```bash
   git clone <this repo's URL>
   ```
2. In IntelliJ, choose **File → Open** and select the `java-academy-demos` folder (the one containing `pom.xml`).

## Getting the latest demos (every day)

```bash
git pull
```

**Don't edit the files in this project.** If you change a file here, `git pull` can fail with a conflict. To try things out, copy the code into your own project. If you already edited something, throw away your changes first (IntelliJ: **Git → Rollback**, or `git restore .`), then pull.

## How it's organized

Demos are grouped by workbook and topic. Each file teaches **one concept**, and its name says which:

```
src/main/java/com/pluralsight/
├── workbook1c/
│   ├── formatting/    Section 3-3: StringFormatDemo, DecimalFormattingDemo
│   ├── input/         Section 3-3: ReadingInputDemo, LeftoverNewlineDemo
│   ├── conditionals/  Section 4-1: IfStatementDemo, ElseIfDemo, LogicalOperatorsDemo
│   └── methods/       Section 4-2: VoidMethodsDemo, ParametersDemo, ReturnValuesDemo
├── workbook2a/
│   ├── strings/       Section 1-1: EscapingQuotesDemo, ComparingStringsDemo, ChangingStringsDemo,
│   │                  CheckingStringsDemo, SearchingStringsDemo, SplitDemo
│   ├── converting/    Section 1-2: ParseNumbersDemo, ParseDatesDemo
│   ├── stringbuilder/ Section 1-4: StringBuilderDemo
│   ├── classes/       Section 2-1: Person, CreatingObjectsDemo
│   ├── objects/       Section 2-2: Person, ObjectMethodsDemo
│   ├── overloading/   Section 2-3: Thingy, OverloadingMethodsDemo,
│   │                  Person, OverloadingConstructorsDemo
│   ├── loops/         Section 3-1: WhileLoopDemo, ForLoopDemo, DoWhileLoopDemo,
│   │                  BreakContinueDemo
│   └── arrays/        Section 3-2: ArrayIndexDemo, ArrayWhileLoopDemo, ArrayForLoopDemo,
│                      ForEachDemo, DefaultValuesDemo, PassingArrayDemo,
│                      ReturningArrayDemo, SortingArrayDemo, CopyingArrayDemo,
│                      Person, ArrayOfObjectsDemo
├── workbook2b/
│   └── codegen/       Section 1-1: Customer, CodeGenerationDemo
├── workbook3a/
│   ├── exceptions/    Section 1-1: TryCatchDemo
│   ├── readingfiles/  Section 1-2: ReadFileDemo, ReadLoopDemo, ShortReadLoopDemo
│   ├── writingfiles/  Section 2-1: WriteFileDemo, AppendFileDemo, WriteLoopDemo
│   ├── dates/         Section 2-2: CurrentDateDemo, DatePartsDemo, FormattingDatesDemo
│   ├── arraylists/    Section 3-2: ArrayListDemo, ChangingListDemo, Person,
│   │                  ListOfObjectsDemo, FileToListDemo
│   ├── hashmaps/      Section 4-1: HashMapDemo
│   ├── screens/       Capstone 1 menus and screens: MenuScreensDemo; level by level:
│   │                  ScreenLoopDemo, ActionsDemo, SecondScreenDemo, ThirdScreenDemo
│   └── validation/    Capstone 1 input helpers: ValidatingInputDemo
└── workbook4a/
    ├── getters/       Section 2-1: Person, DerivedGettersDemo, BooleanGettersDemo
    ├── methods/       Section 2-2: Car, ChangingStateDemo
    ├── testing/       Section 3-2: Car, and CarTest in src/test/java
    ├── bigdecimal/    Section 4-1: ExactDecimalsDemo, BankAccount, BankAccountDemo
    ├── statics/       Section 4-2: BankAccount, InstanceAndStaticDemo, MathUtilityDemo
    └── cardgame/      Section 5-1: Card, Hand, Deck, CardAndHandDemo, CardGameDemo
```

Workbook 1c's switch statement (Section 4-3) was taught in Week 3, so it's in `workbook1c/switches/`: SwitchStatementDemo, SwitchValuesDemo, SwitchMenuDemo.

Files the demos read, like `poem.txt`, sit in the project root next to `pom.xml`. That's where IntelliJ looks for a file name like `"poem.txt"`.

**Starter and solution have the same name:**

| Where | What it is |
|---|---|
| `methods/VoidMethodsDemo.java` | The **starter**: where the demo begins. We write the rest live in class. |
| `methods/solutions/VoidMethodsDemo.java` | The **finished** version, posted along with the starter. |

Want to practice? Redo the starter on your own (in your own project), then compare with the solution.

To run one, open the file and click the green ▶ next to `main`.

## SQL demos (Week 9)

The SQL demos are `.sql` files in `sql/`, laid out the same way: the starter, and the finished version in `solutions/`.

```
sql/workbook7a/
├── select/        Section 2-1: select-demo.sql (SELECT, ORDER BY, WHERE)
├── filtering/     Section 2-1: filtering-demo.sql (BETWEEN, LIKE, NULL, DISTINCT)
├── aggregates/    Section 3-1: aggregates-demo.sql
├── grouping/      Section 3-2: grouping-demo.sql (GROUP BY, AS, HAVING)
├── joins/         Section 4-1: shop-setup.sql, inner-join-demo.sql, outer-join-demo.sql, northwind-joins-demo.sql
└── changingdata/  Section 5-1: changing-data-demo.sql (INSERT, UPDATE, DELETE, a transaction)
```

To run one, open it in MySQL Workbench (**File → Open SQL Script**), click inside a query, and press **Cmd+Enter** / **Ctrl+Enter**. The shop joins demos need `shop-setup.sql` run once first.

## Spring Boot demos (Weeks 10–11)

Each Spring Boot demo is its **own project** in `spring/`. `sakila-api-1` to `-4b` hold one step each; from `sakila-api-5` and the `demo-backend` folders on, there's one folder per **checkpoint**: the code at the end of the demos for one exercise.

```
spring/
├── sakila-api-1-list/        Step 1: a controller with a list (GET all, GET by ID)
├── sakila-api-1b-post/       Step 1b: add one with POST
├── sakila-api-2-database/    Step 2: the list becomes Sakila's actor table (entity and repository)
├── sakila-api-2b-not-found/  Step 2b: a 404 with ResponseEntity
├── sakila-api-3-service/     Step 3: a service between the controller and the repository
├── sakila-api-4-crud/        Step 4: POST, PUT and DELETE on the database (201, 204, 404)
├── sakila-api-4b-search/     Step 4b: search with a derived query and @RequestParam
├── sakila-api-5-exception/   Step 5: our own exception, a rule in the service → 400 Bad Request
├── sakila-api-6-repository-test/  Step 6: one @DataJpaTest on an in-memory H2 database
├── sakila-api-7-many-to-one/  Step 7: City → Country with @ManyToOne, and a search through it
├── sakila-api-8-fetch-join/   Step 8: a lazy country, and all 600 cities in one query (LEFT JOIN FETCH)
├── sakila-api-9-jwt/         Step 9: log in, get a token, and only an admin can delete (401, 403)
├── sakila-api-10-transaction/  Step 10: an actor and their films in one request, all or nothing (@Transactional)
├── northwind-shippers-start/ Northwind's shippers table, before the fix (a 500: Unknown column)
├── northwind-shippers/       The fix: @Column on every field, plus one line in application.properties
├── demo-backend-1-setup/     The workbook's demo-backend (8a), with ${DB_PASSWORD} in application.properties
├── demo-backend-2-change-endpoint/
│                             + a rule on POST /api/internships: no duplicates → 409 Conflict
└── demo-backend-3-add-endpoint/
                              + a new search with a derived query, GET /api/internships/search/company/{company} (8a pp. 92–93)
```

To run one, open its folder in IntelliJ (**File → Open…**), wait for Maven, and click the green ▶ next to `main` in the `...Application` class. Then open `http://localhost:8080/api/actors`.

The Step 2 to 10 projects (not Step 6's test, which uses H2) and both `northwind-shippers` projects read MySQL: add an environment variable **`DB_PASSWORD`** (your MySQL root password) in **Run → Edit Configurations… → Environment variables** first. `northwind-shippers` answers at `http://localhost:8080/api/shippers`.

The `demo-backend` projects need the `internships` database first: run their `setup.sql` in Workbench, run the app once (it makes the tables), then uncomment the `INSERT`s in `setup.sql` and run it again. They answer at `http://localhost:8080/api/internships` and `/api/candidates`.
