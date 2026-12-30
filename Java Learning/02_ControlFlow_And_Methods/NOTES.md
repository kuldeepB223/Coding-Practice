# Module 02 — Control Flow & Methods

## 1. Branching: `if / else` and Modern `switch` Expressions

Classic `switch` statements suffered from accidental **fall-through** when forgetting `break`. Java 14+ introduced **switch expressions**:

```java
String dayType = switch (day) {
    case "SAT", "SUN" -> "Weekend";
    case "MON", "TUE", "WED", "THU", "FRI" -> "Weekday";
    default -> throw new IllegalArgumentException("Unknown day: " + day);
};
```

- Arrow (`->`) syntax **never falls through**.
- Can return a value directly (must be exhaustive).
- For multi-statement blocks inside an arrow branch, use `yield` to return a value.

---

## 2. Loops

- **`for`:** Best when iteration count or index is known.
- **Enhanced `for-each` (`for (var x : items)`):** Cleanest for reading every element; no index, cannot safely remove elements during iteration.
- **`while`:** Repeats while condition is true (0 or more times).
- **`do-while`:** Runs body at least once before checking condition.
- **`break` / `continue`:** Exit loop / skip to next iteration. **Labeled `break`** (`break outer;`) exits nested loops cleanly.

---

## 3. Methods & Pass-by-Value (The #1 Beginner Myth)

> **Java is ALWAYS pass-by-value.** There is no pass-by-reference in Java.

- For **primitives**, a copy of the value is passed.
- For **objects**, a copy of the **reference** is passed.
  - Mutating fields of the object (`box.value = 99`) **is visible** to the caller because both references point to the same heap object.
  - Reassigning the parameter (`box = new Box(99)`) is **not visible** to the caller because you only overwrote your local copy of the reference!

---

## 4. Method Overloading & Varargs

- **Overloading:** Same method name, different parameter list (number, type, or order). Return type alone **cannot** overload. Resolved at **compile time** (static dispatch).
- **Varargs (`int... nums`):** Treated as an array `int[]` inside the method. Must be the **last** parameter, and at most one varargs parameter per method.

---

## 5. Recursion & the Call Stack

Each method call pushes a **stack frame** (parameters, local variables, return address) onto the thread's call stack.

Every valid recursive function needs:
1. **Base case** (stops recursion).
2. **Recursive step** (strictly moves toward the base case).

Without a base case (or with very deep recursion), the JVM throws `StackOverflowError`. For huge `n`, prefer iteration or memoization!

---

## Files in This Module

1. [ControlFlowDemo.java](ControlFlowDemo.java) — `if/else`, Java 14+ `switch` expressions with `yield`, loops, labeled `break`.
2. [MethodsAndRecursion.java](MethodsAndRecursion.java) — Pass-by-value proof, overloading, varargs, recursion vs iteration.
3. [Exercises.java](Exercises.java) — 6 self-checking exercises (FizzBuzz, primes, palindrome number, fast power, etc.).
