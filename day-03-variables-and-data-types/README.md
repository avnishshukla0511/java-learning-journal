# Day 03 — Java Variables, Data Types & Strings

**Learning date:** 16 December 2026  
**Track:** Java Full Stack Developer Learning Journal  
**Focus:** Java variables, primitive data types, reference types, Strings, literals, naming conventions, comments, and basic console input/output.

## Learning objectives

By the end of this session, I worked on:

- Declaring, initializing, and reassigning variables.
- Understanding Java's eight primitive data types.
- Distinguishing primitive types from reference types.
- Declaring and using `String` variables.
- Understanding String immutability and reassignment.
- Recognizing literals and choosing suitable data types.
- Following Java naming conventions and writing comments.
- Collecting and displaying values using `Scanner`.

## Concepts covered

### 1. Variables

A variable is a named storage location associated with a data type. A variable can be declared, initialized, and reassigned when the program runs.

```java
int quantity;          // Declaration
quantity = 10;          // Initialization
quantity = 15;          // Reassignment

String productName = "Keyboard";
```

### 2. Java's eight primitive data types

| Type | Category | Example | Typical use |
|---|---|---|---|
| `byte` | Integer | `byte level = 5;` | Small whole-number values |
| `short` | Integer | `short warehouseCode = 120;` | Small-range whole numbers |
| `int` | Integer | `int quantity = 250;` | General whole-number values |
| `long` | Integer | `long population = 8000000000L;` | Larger whole-number values |
| `float` | Floating point | `float rating = 4.5f;` | Decimal values where lower precision is acceptable |
| `double` | Floating point | `double price = 799.99;` | General decimal calculations with greater precision than `float` |
| `char` | Character | `char category = 'E';` | A single UTF-16 code unit |
| `boolean` | Boolean | `boolean available = true;` | `true` or `false` values |

Java's primitive types are `byte`, `short`, `int`, `long`, `float`, `double`, `char`, and `boolean`.

### 3. Primitive types vs reference types

- A primitive variable stores a value of its primitive type.
- A reference variable stores a reference to an object. `String`, arrays, and instances of classes are reference types.

```java
int age = 22;                 // Primitive variable
String language = "Java";    // Reference variable
```

### 4. Strings and immutability

`String` is a Java class, not a primitive type. A String object is immutable: its character content cannot be changed after that object is created.

```java
String language = "Java";
language = "Python";
```

The reassignment does not modify the original `"Java"` String. The variable now refers to the value `"Python"`. Java may reuse an existing interned String, so reassignment should not be described as always creating a brand-new object.

### 5. Literals and precision

Literals are fixed values written directly in source code. Examples include `10`, `8000000000L`, `4.5f`, `799.99`, `'E'`, `true`, and `"Stock Pilot"`.

- An integer literal is generally an `int` unless a suffix or context makes it another type.
- A floating-point literal such as `4.5` is a `double` by default; use `f` or `F` for a `float` literal.
- `float` offers approximately 6–7 significant decimal digits; `double` offers approximately 15–16. These are significant digits, not digits after the decimal point.
- `double` is generally the default choice for ordinary floating-point calculations. Financial calculations need deliberate decimal handling, commonly with `BigDecimal`, rather than relying on binary floating-point types.

### 6. Naming conventions and comments

- Class names use **PascalCase**, for example `PersonalProfile` and `StockPilotProductSnapshot`.
- Variable and method names use **camelCase**, for example `productName` and `isAvailable`.
- Constants commonly use `UPPER_SNAKE_CASE`.
- `//` starts a single-line comment; `/* ... */` is used for a block comment.
- A public class name should match its `.java` filename.

## Java programs submitted

The following three beginner-level console programs were written and submitted for review during this session.

| Program | What it practises |
|---|---|
| `PersonalProfile.java` | Declaring variables for a person's profile, taking input with `Scanner`, and displaying values. |
| `StudentPerformanceRecord.java` | Working with several data types and collecting/displaying a student's academic record. |
| `StockPilotProductSnapshot.java` | Applying Java variables, primitive types, Strings, and console input to a fictional inventory product snapshot. |

### Stock Pilot connection

The `StockPilotProductSnapshot` exercise models a simple inventory record using fictional data. It collects a product name, SKU, category initial, quantity, price, availability, rating, and warehouse code, then displays an inventory snapshot.

This is an early console exercise—not the completed Stock Pilot application. Future versions can add input validation, derived availability rules, persistence, and a user interface as those topics are learned.

## Practice and assessment

| Activity | Result |
|---|---:|
| Output-prediction questions | **5/5 correct** |
| Multiple-choice questions | **8/8 correct** |
| Recall questions | **3/3 attempted and reviewed** |
| Java programs submitted for code review | **3** |
| Interview questions | **3 answered and reviewed** |

### Interview topics reviewed

1. `float` vs `double`, including their approximate precision and why `double` is generally preferred.
2. Primitive variables vs reference variables, with examples.
3. String immutability, reassignment, and the fact that Java may reuse interned String objects.

### Important review improvements

- Describe `float` precision as approximately 6–7 **significant digits**, not seven digits after the decimal point.
- A reference variable holds a reference to an object; it does not contain the object itself.
- Do not assume every String reassignment creates a distinct object because String interning can reuse an existing object.
- Use PascalCase for the class names and matching filenames: `PersonalProfile.java` and `StudentPerformanceRecord.java`.
- Consider using a `String` for identifiers such as roll numbers when leading zeroes or letters may be meaningful.
- In a future student-record version, derive pass/fail status from marks and the stated rules instead of accepting a potentially inconsistent status as unrelated input.
- Add validation for empty product names and invalid numeric input as the program develops.

## Running the programs

Compile and run each program from the directory containing its `.java` file. For example:

```bash
javac PersonalProfile.java
java PersonalProfile
```

Repeat with `StudentPerformanceRecord` and `StockPilotProductSnapshot`.

**Execution note:** The source code was submitted and reviewed in this learning session. Record successful local compilation and execution only after running the programs in your own Java environment. Do not commit generated `.class` files.

## Suggested folder contents

```text
Day-03-Variables-and-Data-Types/
├── README.md
├── Day-03-Notes.md
├── PersonalProfile.java
├── StudentPerformanceRecord.java
└── StockPilotProductSnapshot.java
```

## Reflection

This session strengthened my understanding of how Java stores and works with data. I practised choosing data types, using Strings, accepting console input, and representing simple real-world records. The Stock Pilot exercise helped connect Java fundamentals with an inventory-management use case.

**Learning principle:** Understand the concept, write the code independently, test it, review mistakes, and then explain the reasoning—not just the syntax.

## Restored project files

This Day 03 directory was reconstructed on 18 December 2026 after the local and GitHub copies were accidentally deleted. The Java source files were recreated from the programs submitted during the original learning session, with the class names and filenames using the corrected PascalCase convention. `Day-03-Notes.md` contains the consolidated concept notes, and `.gitignore` prevents compiled `.class` files from being committed.

The reconstructed Java files were compiled with OpenJDK 21 in the reconstruction environment. After restoring this folder to your own workspace, run the programs again in your configured Java environment before treating the restored copies as locally verified.
