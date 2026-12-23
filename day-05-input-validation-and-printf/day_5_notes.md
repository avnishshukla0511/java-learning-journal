# Day 05 — Scanner, `printf`, Defensive Input Validation & JVM Clarifications

**Date:** 23 Dec 2026  
**Folder:** `day-05-input-validation-and-printf/`  
**Main Exercise:** `UnitConverter.java`

---

## 1. Execution Pipeline, Bytecode & Classpath (Day 5 Clarifications)

* **JDK vs JRE vs JVM:**
  * **JDK (Java Development Kit):** Everything needed to **develop and run** Java programs (`javac`, `java`, debugger, plus runtime).
  * **JRE (Java Runtime Environment):** Runtime environment (JVM + core libraries) needed to **run** compiled applications.
  * **JVM (Java Virtual Machine):** The runtime engine that loads, verifies, and executes bytecode.
* **Bytecode (`.class`) is NOT directly CPU-readable:**
  * `javac Hello.java` compiles human-readable source code into platform-independent intermediate bytecode (`Hello.class`).
  * The **JVM** translates that bytecode into native machine instructions for your OS/CPU.
* **Why `java Hello` has no `.class` extension:**
  * `java` expects a **fully qualified class name**, not a filename. Running `java Hello.class` makes the JVM look for a class named `class` inside a package named `Hello` and throws:
    `Could not find or load main class Hello.class`.
* **Classpath (`-cp` / `-classpath`):**
  * Tells `javac` and `java` which folders or `.jar` files to search for `.class` files.
  * Defaults to the current directory (`.`).
  * Example (when `Hello.class` is inside `out/` and your terminal is one level above):
    ```bash
    java -cp out Hello
    ```
* **Interview Takeaway — What is platform-dependent in Java?**
  * Bytecode is **platform-independent** (*Write Once, Run Anywhere*).
  * The **JVM itself is platform-dependent** — Windows, macOS, and Linux each require their own JVM build to execute the same bytecode.

---

## 2. `Scanner` & the Newline Buffer Trap

* Wrapping `Scanner` in **`try-with-resources`** ensures it closes automatically when the block ends:
  ```java
  try (Scanner sc = new Scanner(System.in)) {
      // read input here
  }
  ```
  *(Caveat: closing a `Scanner(System.in)` also closes the underlying `System.in` stream for the rest of the program.)*
* **Token-based vs Line-based methods:**
  * `nextInt()`, `nextDouble()`, `next()` — read up to whitespace and **leave the trailing newline (`\n`)** in the buffer.
  * `nextLine()` — reads everything up to and including the next `\n`.
* Always consume the leftover newline with `sc.nextLine()` after `nextInt()` / `nextDouble()` before reading another line.
* **Precision note:** Reading `250.50` into a `double` stores `250.5` (trailing zeros are dropped unless formatted on output).

---

## 3. Formatted Output with `System.out.printf()`

Use `printf` for aligned columns, fixed decimal places, and zero-padding.

| Specifier | Purpose | Example | Output |
|---|---|---|---|
| `%s` | String | `"Mouse"` | `Mouse` |
| `%d` | Integer (`int`, `long`) | `42` | `42` |
| `%03d` | Zero-padded width 3 | `5` | `005` |
| `%.2f` | Fixed 2 decimal places | `250.5` | `250.50` |
| `%6.2f` | Width 6, 2 decimals (right-aligned) | `6.21371` | `  6.21` |
| `%-16s` | Width 16, left-aligned | `"Mouse"` | `Mouse           ` |
| `%n` | Platform-independent newline | — | newline |

* `printf()` does **not** add a newline automatically — always include `%n` when you want a line break.

---

## 4. Defensive Input Validation (Two-Layer Defense)

Calling `sc.nextDouble()` directly on non-numeric input like `"abc"` throws **`InputMismatchException`** and crashes the program.

1. **Layer 1 — Type Check:** Use `sc.hasNextInt()` / `sc.hasNextDouble()` to peek before reading.
2. **Layer 2 — Domain / Range Check:** Validate business/physical bounds (e.g., `km >= 0`, `kg >= 0`, `liters >= 0`, `celsius >= -273.15` absolute zero).

### Avoiding the Infinite Loop Trap
* `hasNextDouble()` / `hasNextInt()` **peeks** at the next token in the buffer without removing it.
* If the user enters `"abc"` and your `else` branch does **not** consume it, `"abc"` stays stuck at the front of the buffer and the `while` loop repeats forever without pausing for input.
* **Fix:** Always call `sc.nextLine()` (or `sc.next()`) inside the `else` branch to clear the bad input before looping back. (`sc.nextLine()` is preferred when users might enter multi-word garbage like `ten km`.)

---

## 5. `UnitConverter.java` Summary & Upcoming Improvements

**What went well:**
* Used `try-with-resources` around `Scanner`.
* Two-layer validation (`hasNextInt`/`hasNextDouble` + domain bounds) with `sc.nextLine()` cleanup on every branch.
* Explicitly wrote `9.0 / 5.0` for Celsius-to-Fahrenheit to avoid integer division (`9 / 5 == 1`).
* Used `printf` with `%.2f` and `%n`.

**Upcoming topics that will make this code even cleaner (not yet covered):**
* `else if` / `switch` instead of four standalone `if` blocks.
* Extracting a reusable helper method for the repeated validation loop (DRY).
* Reading with `sc.nextLine().trim()` + `Double.parseDouble(...)` in `try/catch (NumberFormatException)` + `Double.isFinite()` to reject edge inputs like `10 abc`, `NaN`, and `Infinity`.

---

## 6. Quick Drill Notes (Day 5 Session)

* **Predict the Output (Level 1):** 5/5 passed.
* **Self-Code (`Profile.java`):** Passed — remember to drop unused `import java.util.*;`.
* **Break & Fix (`Greeting.java`):** Fixed class name casing (`greeting` → `Greeting`), `main` parameter (`String args` → `String[] args`), and missing semicolon `;`.
* **Aptitude (Percentages):** ₹50,000 with 20% discount then 10% tax = **₹44,000**.