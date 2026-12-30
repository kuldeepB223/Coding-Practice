# Module 04 — Object-Oriented Programming (OOP) Foundations

## 1. The 4 Pillars of OOP

1. **Encapsulation:** Bundle data (`private` fields) + behavior (`public` methods), protecting invariants (e.g., bank balance cannot go negative on deposit).
2. **Inheritance (`extends`):** Reuse and specialize behavior in an **IS-A** relationship. Java supports **single class inheritance** (no diamond problem with state) and **multiple interface implementation**.
3. **Polymorphism:**
   - **Compile-time (static):** Method overloading.
   - **Runtime (dynamic dispatch):** Overridden methods selected based on the **actual object type**, not the reference type!
4. **Abstraction:** Hide implementation complexity behind contracts (`interface` and `abstract class`).

---

## 2. `this`, `super`, `static`, `final` & Initialization Order

- `this`: Current object reference; `this(...)` chains constructors (must be first line).
- `super`: Parent reference; `super(...)` invokes parent constructor (must be first line).
- `static`: Belongs to the **class**, shared across all instances. Static methods **cannot be overridden** — they are **hidden** (bound at compile time!).
- `final`:
  - `final` variable: assigned once (reference cannot change, though a mutable object's *fields* still can!).
  - `final` method: cannot be overridden.
  - `final` class: cannot be subclassed (e.g., `String`).

**Class & Object Initialization Order:**
1. Parent `static` blocks/fields → Child `static` blocks/fields (once per class load)
2. Parent instance blocks/fields → Parent constructor
3. Child instance blocks/fields → Child constructor

---

## 3. Abstract Class vs Interface

| Feature | Abstract Class | Interface |
|---------|----------------|-----------|
| Relationship | IS-A hierarchy | CAN-DO capability / contract |
| Multiple inheritance | Single only | Multiple allowed |
| Fields | Any instance/static fields | `public static final` constants only |
| Constructors | Yes | No |
| Methods | Abstract + concrete | Abstract + `default` + `static` + `private` (Java 9+) |

> **Golden Rule:** *Prefer composition over inheritance* (HAS-A over IS-A) when you just want code reuse!

---

## 4. The `Object` Contract (`equals`, `hashCode`, `toString`)

Every class implicitly extends `java.lang.Object`.
- **`toString()`:** Human-readable debug output.
- **`equals(Object o)`:** Reflexive, symmetric, transitive, consistent, non-null (`x.equals(null)` is `false`).
- **`hashCode()`:**
  > **Iron Law:** If `a.equals(b)` is `true`, then `a.hashCode() == b.hashCode()` **MUST** be `true`! (The reverse is not required — hash collisions are legal.)
  Breaking this rule breaks `HashMap`, `HashSet`, and `LinkedHashSet` silently!

---

## Files in This Module

1. [EncapsulationAndConstructors.java](EncapsulationAndConstructors.java) — Invariants, constructor chaining, `static`, `final`, init order.
2. [InheritanceAndPolymorphism.java](InheritanceAndPolymorphism.java) — Dynamic dispatch, overriding vs static hiding, covariant return types.
3. [AbstractionAndInterfaces.java](AbstractionAndInterfaces.java) — Abstract class, multiple interfaces, `default`/`static`/`private` interface methods, composition.
4. [ObjectContractDemo.java](ObjectContractDemo.java) — Proper `equals`/`hashCode`/`toString`, and what breaks when `hashCode` is omitted.
5. [Exercises.java](Exercises.java) — Self-checking OOP design challenges.
