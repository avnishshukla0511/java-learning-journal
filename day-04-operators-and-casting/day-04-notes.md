# Day 04 — Operators, Expressions, Integer Division, Casting & Precedence

- **Date:** Thursday, 17 December 2026 (Week 1)
- **Target Stack:** Java 25 LTS
- **Exercises:** `DiscountCalc.java`, `TempCast.java`, `RegisterCheck.java`
- **Drill Score:** 10 / 10 output predictions

---

## 1. Core Concepts

### Integer Division & Binary Numeric Promotion
- The `/` operator depends strictly on its **operand types on the right-hand side (RHS)**—Java does not look ahead at the left-hand side (LHS) variable type.
- `int / int` truncates toward zero (e.g., `7 / 2` -> `3`, `-7 / 2` -> `-3`).
- To perform floating-point division, promote at least one operand *before* dividing: `(double) 7 / 2`, `7.0 / 2`, or `7d / 2`.
- **Binary numeric promotion rules** for `+`, `-`, `*`, `/`, `%`:
  1. If either operand is `double` -> promote both to `double`.
  2. Else if either is `float` -> promote both to `float`.
  3. Else if either is `long` -> promote both to `long`.
  4. Otherwise -> promote both to `int` (applies to `byte`, `short`, and `char`).

### Widening vs. Narrowing Casting
- **Widening (implicit):** `byte -> short -> int -> long -> float -> double` (`char -> int`).
- **Narrowing (explicit cast required):** drops fractional parts (truncates, does not round) and wraps silently on overflow in two's complement (e.g., `(byte) 130` -> `-126`).
- **Compound assignment (`+=`, `-=`, `*=`, `/=`):** Java defines `E1 op= E2` as `E1 = (T)((E1) op (E2))`, inserting a hidden cast to the type `T` of `E1`.
  - `byte b = 10; b = b + 5;` -> compile-time error (lossy conversion from `int` to `byte`).
  - `byte b = 10; b += 5;` -> compiles (and wraps silently if it overflows).

### Precedence vs. Evaluation Order
- **Precedence** determines **grouping** at compile time (e.g., `(type)` cast binds tighter than `*`, `/`, `%`; postfix `x++` binds tighter than prefix `++x`).
- **Evaluation order** determines the **runtime sequence** (strictly left-to-right in Java).
- Example with `int i = 5`: `i++ + ++i` groups as `(i++) + (++i)` -> evaluates left-to-right: `5` (`i` becomes `6`) + `7` (`i` becomes `7`) = `12`.

### Short-Circuit Evaluation & String Concatenation
- `&&` stops if the left side is `false`; `||` stops if the left side is `true`.
- Single `&` and `|` on booleans evaluate both sides and do not short-circuit.
- Use `&&` as a guard before division or dereferencing: `(netItems > 0) && (countedCash / netItems > 150.0)`.
- `+` evaluates left-to-right and switches to string concatenation as soon as either operand is a `String`:
  - `1 + 2 + "3" + 4 + 5` -> `"3345"`
  - `'A' + 'B'` -> `131` (both `char` operands promote to `int`: `65 + 66`).

---

## 2. Retail Operations Takeaways
- **Silent billing bug:** `(discountPercent / 100) * orderAmount` yields `0.0` when `discountPercent < 100`. Use `(orderAmount * (double) discountPercent) / 100.0`.
- **Precision in money:** Avoid `double` for exact monetary math in real systems due to binary floating-point rounding (e.g., `0.1 + 0.2`); prefer `BigDecimal`.
- **Guarded checks:** Combine ternary (`? :`) or `&&` short-circuiting to handle `netItems <= 0` without `NaN`, `Infinity`, or `ArithmeticException`.

---

## 3. Code Fixes Applied Today
- **`TempCast.java`:** Changed `(celsiusAsInt * 9 / 5) + 32` to `(celsiusAsInt * 9.0 / 5) + 32` to prevent a second unintended integer-division truncation.
- **`RegisterCheck.java`:** Verified the filename matches `public class RegisterCheck`.

---

## 4. Day 4 Error Log (Revisit Tomorrow & Day 11)

| # | Misconception | Correct Mental Model | Revisit Question |
|---|---|---|---|
| 1 | Casting `(double) (7 / 2)` avoids integer division | Parentheses force `7 / 2` to finish as `int` (`3`) before `(double)` executes; cast an operand *before* `/` | What does `(double) (5 / 2) + 5 / (double) 2` print? |
| 2 | Assigning to `double` makes `-7 / 2` decimal division | Java evaluates RHS strictly from operand types; `int / int` truncates toward zero (`-3`), then widens to `-3.0` | What does `double x = -9 / 4;` store? |

---

## 5. Self-Check Still Pending
- Rewrite `RegisterCheck.java` once from a blank file without looking at references.