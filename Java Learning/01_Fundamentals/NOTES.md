# Module 01 — Java Fundamentals

## 1. How Java Works: JDK vs JRE vs JVM

```text
YourCode.java
     │  (javac — Java Compiler)
     ▼
YourCode.class  (Platform-independent bytecode)
     │  (java — JVM executes bytecode + JIT compiles hot paths to native machine code)
     ▼
Machine Instructions (Windows / Linux / macOS)
```

- **JVM (Java Virtual Machine):** Executes bytecode, manages memory (Garbage Collection), enforces security. Platform-specific.
- **JRE (Java Runtime Environment):** JVM + standard libraries needed to *run* Java programs.
- **JDK (Java Development Kit):** JRE + developer tools (`javac`, `javadoc`, `jshell`, `jconsole`, `jstack`). Since Java 11, you install the JDK directly.

> **"Write Once, Run Anywhere":** Bytecode (`.class`) is identical across OSes; each OS has its own JVM implementation.

---

## 2. Anatomy of a Java Program

```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello!");
    }
}
```

- `public class Hello`: File name **must** match the public class name (`Hello.java`).
- `public`: Visible to the JVM launcher from anywhere.
- `static`: Callable without creating a `Hello` object first.
- `void`: Returns nothing.
- `main(String[] args)`: Entry point; `args` holds command-line arguments.

---

## 3. Variables, Primitives vs Reference Types

Java is **statically typed**: every variable has a known type at compile time.

- **8 Primitives** (stored directly as values — on stack for locals, inline inside objects for fields):
  - Integers: `byte` (8), `short` (16), `int` (32), `long` (64)
  - Floating-point: `float` (32), `double` (64)
  - Character: `char` (16-bit unsigned UTF-16 code unit)
  - Boolean: `boolean` (`true` / `false`)
- **Reference Types** (classes, arrays, interfaces, `String`, enums):
  - The variable stores a **reference** (pointer-like handle) to an object on the **Heap**.
  - Default value of an uninitialized reference field is `null`.
- **`var` (Java 10+):** Local variable type inference. **Still statically typed!** The compiler infers the type from the right-hand side. Cannot be used for fields, parameters, return types, or `null` initializers.

---

## 4. Type Casting & Numeric Pitfalls

- **Widening (implicit, safe):** `byte → short → int → long → float → double` (and `char → int`).
- **Narrowing (explicit, may lose data):** `(int) 3.99` becomes `3` (truncation, **not** rounding).
- **Binary numeric promotion:** Adding two `byte` or `short` values promotes both to `int`!
- **Integer overflow:** `Integer.MAX_VALUE + 1` silently wraps around to `Integer.MIN_VALUE`. Use `Math.addExact(a, b)` when you want overflow detection.
- **Floating-point precision:** `0.1 + 0.2 == 0.30000000000000004` in IEEE 754 binary floating point. Use `BigDecimal("0.1")` for money!

---

## 5. Operators

- **Arithmetic:** `+`, `-`, `*`, `/`, `%` (integer division truncates: `7 / 2 == 3`).
- **Compound assignment:** `+=`, `-=`, `*=`, `/=`, `%=` (includes implicit cast!).
- **Unary:** `++i` (increment then evaluate) vs `i++` (evaluate then increment), `-`, `!`.
- **Relational:** `==`, `!=`, `<`, `<=`, `>`, `>=`.
- **Logical (short-circuit):** `&&` (AND), `||` (OR), `!` (NOT). Right side is skipped if result is already known.
- **Bitwise:** `&`, `|`, `^` (XOR), `~` (NOT), `<<`, `>>` (signed shift), `>>>` (unsigned zero-fill shift).
- **Ternary:** `condition ? valueIfTrue : valueIfFalse`.

---

## 6. Console Input & Output

- `System.out.println(...)` — prints with newline.
- `System.out.print(...)` — prints without newline.
- `System.out.printf("Name: %s, Score: %.2f%n", name, score)` — formatted output (`%n` is platform-safe newline).
- `Scanner` — simple input parser (`nextInt()`, `nextDouble()`, `next()`, `nextLine()`).
  - **Classic trap:** `nextInt()` does **not** consume the trailing newline `\n`. Calling `nextLine()` immediately after reads an empty string! Consume the newline first with an extra `scanner.nextLine()`, or read lines and parse with `Integer.parseInt(...)`.

---

## Files in This Module

1. [VariablesAndTypes.java](VariablesAndTypes.java) — Primitives, `var`, casting, overflow, IEEE 754 vs `BigDecimal`.
2. [OperatorsAndExpressions.java](OperatorsAndExpressions.java) — Arithmetic, short-circuit, bitwise, ternary, precedence.
3. [InputOutputDemo.java](InputOutputDemo.java) — `printf`, `Scanner` parsing, newline trap solution.
4. [Exercises.java](Exercises.java) — 6 self-checking beginner problems.
