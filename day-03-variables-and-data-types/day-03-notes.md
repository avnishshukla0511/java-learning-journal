# Day 03 Notes — Java Variables, Data Types & Strings

**Date:** 16 December 2026  
**Learning track:** Java Full Stack Developer  
**Practical connection:** Stock Pilot — Inventory Management System

## 1. Variables

A variable is a named storage location associated with a data type. It allows a program to store and work with a value.

```java
int quantity;       // Declaration
quantity = 10;      // Initialization
quantity = 15;      // Reassignment

String productName = "Keyboard";
```

- **Declaration:** specifies the variable's type and name.
- **Initialization:** assigns its first value.
- **Reassignment:** gives an already-declared variable another value.

## 2. Java's eight primitive data types

| Type | What it stores | Example |
|---|---|---|
| `byte` | 8-bit signed whole number | `byte level = 5;` |
| `short` | 16-bit signed whole number | `short warehouseCode = 120;` |
| `int` | 32-bit signed whole number | `int quantity = 250;` |
| `long` | 64-bit signed whole number | `long population = 8000000000L;` |
| `float` | 32-bit floating-point value | `float rating = 4.5f;` |
| `double` | 64-bit floating-point value | `double price = 799.99;` |
| `char` | One 16-bit UTF-16 code unit | `char category = 'E';` |
| `boolean` | Logical value: `true` or `false` | `boolean available = true;` |

Remember:
- `float` literals need the `f` or `F` suffix, for example `4.5f`.
- A decimal literal such as `4.5` is a `double` by default.
- `long` literals commonly use the `L` suffix, for example `8000000000L`.
- `float` provides approximately 6–7 significant decimal digits; `double` provides approximately 15–16 significant decimal digits. These are significant digits, not digits after the decimal point.
- `double` is generally preferred for ordinary floating-point calculations because it provides greater precision. Financial calculations should use an appropriate decimal representation such as `BigDecimal` when exact decimal arithmetic is required.

## 3. Primitive variables and reference variables

Primitive variables store values of primitive types. Examples include `int`, `double`, `char`, and `boolean`.

Reference variables store references to objects. `String`, arrays, and objects created from classes are reference types.

```java
int age = 22;                 // Primitive variable
String language = "Java";    // Reference variable
```

A reference variable does not store the entire object directly in the variable; it holds a reference to that object.

## 4. String and immutability

`String` is a Java class, not a primitive data type. A String object is immutable, which means its character content cannot be changed after the object is created.

```java
String language = "Java";
language = "Python";
```

The reassignment does not change the original `"Java"` String object. The variable `language` now refers to `"Python"`. Java can reuse an existing interned String, so it is not correct to say that every reassignment always creates a brand-new String object.

## 5. Literals

A literal is a fixed value written directly in source code.

```java
int quantity = 10;
long population = 8000000000L;
float rating = 4.5f;
double price = 799.99;
char category = 'E';
boolean available = true;
String productName = "Keyboard";
```

## 6. Naming conventions

- **PascalCase** for class names: `PersonalProfile`, `StudentPerformanceRecord`.
- **camelCase** for variables and methods: `productName`, `isAvailable`.
- **UPPER_SNAKE_CASE** is commonly used for constants: `MAX_RETRY_COUNT`.
- A public class name must match its `.java` filename, including capitalization.

## 7. Comments

```java
// Single-line comment

/*
   Multi-line comment
*/
```

Comments explain intent or clarify code. They should add useful context rather than repeat every obvious statement.

## 8. Console input with Scanner

The `Scanner` class can read values typed in the console.

```java
import java.util.Scanner;

Scanner sc = new Scanner(System.in);
System.out.print("Enter your name: ");
String name = sc.nextLine();
System.out.println("Hello, " + name);
sc.close();
```

Methods used in the Day 03 exercises:

| Method | Reads |
|---|---|
| `nextLine()` | A complete line of text |
| `next()` | The next token |
| `nextInt()` | An `int` |
| `nextShort()` | A `short` |
| `nextFloat()` | A `float` |
| `nextDouble()` | A `double` |
| `nextBoolean()` | A boolean token (`true` or `false`) |

`nextLine()` waits for a line of input. An empty line produces an empty String. When mixing token-reading methods such as `nextInt()` with `nextLine()`, remember that the token methods leave the line separator behind; a following `nextLine()` may consume the remainder of that line.

Invalid numeric input can cause an `InputMismatchException`. Input validation will be developed further in later lessons.

## 9. Exercises completed

1. **PersonalProfile:** collected and displayed a name, age, CGPA, graduation year, and Java-learning status.
2. **StudentPerformanceRecord:** collected and displayed student identity, subject marks, CGPA, and pass status.
3. **StockPilotProductSnapshot:** collected and displayed a fictional inventory product's name, SKU, category initial, quantity, price, availability, rating, and warehouse code.

The student-record exercise can later be improved by storing roll numbers as Strings when leading zeroes or letters are meaningful, and deriving pass/fail status from marks and explicit rules. The Stock Pilot exercise can later gain validation, persistence, and a user interface.

## 10. Day 03 assessment and review

| Assessment | Result |
|---|---:|
| Output predictions | 5/5 |
| Multiple-choice questions | 8/8 |
| Recall questions | 3/3 attempted and reviewed |
| Programs submitted for review | 3 |
| Interview questions | 3 answered and reviewed |

Interview topics:
1. Difference between `float` and `double` and their precision.
2. Difference between primitive variables and reference variables.
3. String immutability, reassignment, and String interning.

## Key takeaways

- Choose a data type based on the kind of value and range required.
- Distinguish primitive values from object references.
- String objects are immutable; assigning a new String does not mutate the old one.
- Use class-name and filename capitalization consistently.
- Compile, run, test, and explain code independently. Do not rely only on reading examples.
