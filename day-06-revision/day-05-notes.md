# Day 6 — Module 2 Revision (Types, Strings, Casting, Operators)

**Date:** 24 December 2026

## 1. Primitives vs. Reference Types
- **Primitives (8 types)** store the actual value directly: `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`.
- **Reference types** (like `String`) store a memory reference pointing to the object, not the object itself.
- **`var`** lets the compiler infer a local variable's type at compile time (still strictly typed).
- **`final`** stops a variable from being reassigned once set.
  - For a primitive (`final int MAX = 100;`), the value cannot change.
  - For a mutable object (`final StringBuilder sb = new StringBuilder("Hi");`), you cannot point `sb` to a new object, but you can still modify its contents (`sb.append("!")`).

## 2. Casting, Type Promotion, Division & Overflow
- **Widening** (small to large, e.g., `int` to `double`) happens automatically.
- **Narrowing** (large to small, e.g., `double` to `int`) requires an explicit cast `(int) 9.8` and drops the decimal (`9`).
- **Type promotion:** `byte`, `short`, and `char` promote to `int` in arithmetic.
  - `byte b = 10; b = b + 5;` fails at compile time (`possible lossy conversion from int to byte`).
  - Fix: `b += 5;` (compound assignment includes an implicit cast) or `b = (byte) (b + 5);`.
- **Integer division:** `7 / 2` gives `3`. Even in `double result = 7 / 2;`, the right-hand side runs as `int` division first (`3`), then widens to `3.0`.
- **Overflow:** `Integer.MAX_VALUE + 1` wraps around silently to `Integer.MIN_VALUE` with no exception.
- **Cast precedence:** `(int) 9.99 * 2` gives `18`, while `(int) (9.99 * 2)` gives `19`.
- **`char` arithmetic:** `'A'` is `65`, so `'A' + 1` prints `66`, and `(char) ('A' + 1)` prints `'B'`.

## 3. Strings & Operators
- `+` evaluates left to right. Once a `String` appears, everything after becomes concatenation:
  - `10 + 20 + "30" + 40 + 50` → `"30304050"`.
- **Post vs. Pre increment:**
  - `x++` uses the old value first, then increments.
  - `++x` increments first, then uses the new value.
- **Short-circuiting:**
  - In `A && B`, if `A` is `false`, Java skips `B`.
  - In `A || B`, if `A` is `true`, Java skips `B`.
  - Example: `if (x != 0 && 10 / x > 2)` safely avoids division by zero when `x == 0`.

## 4. `double` Precision, `==`, and `BigDecimal`
- `float` and `double` use binary (IEEE 754) representation, so decimals like `0.1` and `0.2` cannot be stored exactly (`0.1 + 0.2 == 0.3` is `false`).
- **Comparing general `double` values:** Use an epsilon tolerance instead of `==`:
  ```java
  boolean isEqual = Math.abs(a - b) < 1e-9;
  ```
- **Money / exact decimals:** Avoid `float` and `double`. Use `BigDecimal` created from a `String` (`new BigDecimal("0.1")`) and compare with `a.compareTo(b) == 0`.

## 5. Common Module 2 Runtime Exceptions
All exceptions below happen at **runtime**, not compile time:
- **`ArithmeticException: / by zero`:** Integer division by zero (`10 / 0`). Guard with `if (divisor != 0)`.
  - Floating-point division (`10.0 / 0`) does **not** crash — IEEE 754 returns `Infinity` (and `0.0 / 0.0` returns `NaN`).
- **`NullPointerException`:** Calling a method on a `null` reference (`name.length()`). Guard with `if (name != null)` or `"abc".equals(name)`.
- **`NumberFormatException`:** Passing non-integer text like `"12.5"` to `Integer.parseInt(input)`.
  - You cannot cast a `String` directly to `int` (`(int) input` is a compile error).
  - Fix for `"12.5"` → `12`: `int count = (int) Double.parseDouble(input);`.

## 6. Core CS — Terminal & Git
- `ls -a` — show hidden files (like `.git` and `.gitignore`)
- `cd ..` — move up one parent folder
- `git diff` — view unstaged line-by-line changes
- `git log --oneline` — compact list of past commits
- `.gitignore` — add `*.class` so compiled bytecode is never committed

## 7. Aptitude — Ratio & Average
- **Ratio (`a : b`):** Find the value of 1 part first using the given sum or difference, then multiply.
- **Average:** `Sum = Average × Count`.

## 8. Code Practice
- `SecondsConverter.java`: Converts `totalSeconds` into `h : m : s` using `/` and `%`.