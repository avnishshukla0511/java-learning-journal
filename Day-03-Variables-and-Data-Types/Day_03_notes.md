# Day 03 Notes: Java Fundamentals

---

## 1. Variables

### Definition
A **variable** is a named container (memory location) used to store data that can be accessed and modified during the execution of a program. Every variable in Java has a specific **data type** that determines the size and type of values it can hold.

### Declaration
**Declaration** is the process of creating a variable by specifying its data type and name. At this stage, no value is assigned to it yet.
```java
int age;
double salary;
String name;
```

### Initialization
**Initialization** is the process of assigning an initial value to a declared variable using the assignment operator (`=`).
```java
age = 25;
salary = 55000.50;
name = "Alice";
```

You can also **declare and initialize** a variable on the same line:
```java
int score = 100;
boolean isActive = true;
```

---

## 2. Primitive Types

Java has **eight primitive data types**. They are built directly into the language and store simple values directly in memory (on the stack).

| Data Type | Size | Description | Example |
| :--- | :--- | :--- | :--- |
| **`byte`** | 1 byte (8-bit) | Stores whole numbers from `-128` to `127`. | `byte level = 10;` |
| **`short`** | 2 bytes (16-bit) | Stores whole numbers from `-32,768` to `32,767`. | `short year = 2026;` |
| **`int`** | 4 bytes (32-bit) | Default type for whole numbers (approx. $\pm 2.14 \times 10^9$). | `int population = 100000;` |
| **`long`** | 8 bytes (64-bit) | Stores very large whole numbers. Ends with `L`. | `long distance = 9876543210L;` |
| **`float`** | 4 bytes (32-bit) | Stores fractional numbers (6–7 decimal digits). Ends with `f`. | `float price = 19.99f;` |
| **`double`** | 8 bytes (64-bit) | Default type for decimal numbers (15–16 decimal digits). | `double pi = 3.14159265359;` |
| **`char`** | 2 bytes (16-bit) | Stores a single Unicode character inside single quotes. | `char grade = 'A';` |
| **`boolean`** | 1 bit (JVM dependent) | Stores only `true` or `false` values. | `boolean isJavaFun = true;` |

---

## 3. Reference Types

Unlike primitive types that hold actual values, **reference types** store a **memory address (reference)** pointing to an object located in the heap memory. Reference types include classes, interfaces, arrays, and `String`.

### String References
`String` is a built-in class in Java, making it a reference type rather than a primitive.
```java
String greeting = "Hello, Java!";
```
Here, `greeting` holds a reference to the `"Hello, Java!"` object in memory.

### Object References
When you create an instance of any class using the `new` keyword, the variable holds a reference to that object.
```java
// Creating an object of a custom class 'Car'
Car myCar = new Car();

// Another reference pointing to the exact same object in memory
Car anotherRef = myCar;
```
If a reference variable does not point to any object, its value can be set to `null`:
```java
Car emptyCar = null;
```

---

## 4. String

A `String` represents a sequence of characters.

### Declaration
Strings can be declared in two main ways:
1. **Using a String literal** (most common, stored in the String Pool):
   ```java
   String firstName = "John";
   ```
2. **Using the `new` keyword** (creates a new object in heap memory):
   ```java
   String lastName = new String("Doe");
   ```

### Concatenation
Concatenation is the process of joining two or more strings together using the `+` operator or the `.concat()` method.
```java
String first = "Hello";
String second = "World";

// Using the + operator
String message = first + " " + second + "!"; // "Hello World!"

// Using the concat() method
String combined = first.concat(" ").concat(second); // "Hello World"
```

### Immutability
Strings in Java are **immutable**, meaning once a `String` object is created, its value **cannot be changed**. Any operation that appears to modify a String actually creates a brand-new `String` object in memory.
```java
String text = "Java";
text.concat(" Programming"); // Creates a new String, but doesn't reassign 'text'
System.out.println(text);    // Output: Java

text = text + " Programming"; // 'text' now points to the new String object
System.out.println(text);     // Output: Java Programming
```

---

## 5. Literals

A **literal** is a fixed, hard-coded value directly written into the source code.

* **Integer Literals:** Whole numbers without decimals. Can be written in decimal, binary (`0b`), octal (`0`), or hexadecimal (`0x`). Underscores can be used for readability.
  ```java
  int dec = 42;
  int bin = 0b101010;       // 42 in binary
  int hex = 0x2A;           // 42 in hexadecimal
  long bigNum = 1_000_000L; // Long literal
  ```
* **Decimal (Floating-Point) Literals:** Numbers with a fractional part. Treated as `double` by default unless suffixed with `f` or `F`.
  ```java
  double d = 3.14;
  float f = 3.14f;
  double sci = 1.5e3; // Scientific notation (1500.0)
  ```
* **Character Literals:** A single character enclosed in single quotes (`' '`). Can also be escape sequences (e.g., `'\n'`, `'\t'`).
  ```java
  char letter = 'J';
  char newline = '\n';
  ```
* **String Literals:** Zero or more characters enclosed in double quotes (`" "`).
  ```java
  String phrase = "Learning Java";
  String empty = "";
  ```
* **Boolean Literals:** Only two possible values: `true` or `false`.
  ```java
  boolean isValid = true;
  boolean isExpired = false;
  ```

---

## 6. Naming

**Identifiers** are the names given to variables, methods, classes, and packages.

### Identifier Rules (Enforced by the Compiler)
1. Can contain letters (`A-Z`, `a-z`), digits (`0-9`), underscores (`_`), and dollar signs (`$`).
2. **Must begin** with a letter, `_`, or `$` (cannot start with a digit).
3. **Cannot** contain spaces.
4. **Cannot** be a Java reserved keyword (e.g., `int`, `class`, `public`, `return`).
5. Identifiers are **case-sensitive** (`age` and `Age` are different variables).

### Naming Conventions (Best Practices)
* **Variables & Methods (`camelCase`):** Start with a lowercase letter, and capitalize the first letter of each subsequent word.
  * *Examples:* `totalPrice`, `calculateAverage()`, `isLoggedIn`
* **Classes & Interfaces (`PascalCase`):** Start with an uppercase letter, and capitalize each subsequent word.
  * *Examples:* `StudentRecord`, `BankAccount`
* **Constants (`UPPER_SNAKE_CASE`):** All uppercase letters with words separated by underscores (used with `final`).
  * *Examples:* `MAX_USERS`, `PI_VALUE`
* **Packages (`lowercase`):** All lowercase letters.
  * *Examples:* `com.company.project`

---

## 7. Comments

Comments are notes written in the code for humans to read. The Java compiler completely ignores them. Java supports **three types of comments**:

### 1. Single-Line Comments
Used for brief notes or disabling a single line of code. Starts with `//`.
```java
// This is a single-line comment
int count = 0; // Inline comment explaining the variable
```

### 2. Multi-Line (Block) Comments
Used for longer explanations spanning multiple lines. Starts with `/*` and ends with `*/`.
```java
/*
 * This is a multi-line comment.
 * It can span across several lines
 * to explain complex logic.
 */
int total = 50;
```

### 3. Documentation Comments (Javadoc)
Used to automatically generate HTML documentation for classes, methods, and fields using the `javadoc` tool. Starts with `/**` and ends with `*/`.
```java
/**
 * Calculates the sum of two integers.
 *
 * @param a the first integer
 * @param b the second integer
 * @return the sum of a and b
 */
public int add(int a, int b) {
    return a + b;
}
```