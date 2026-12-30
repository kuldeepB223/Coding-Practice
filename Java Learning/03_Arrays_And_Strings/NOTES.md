# Module 03 — Arrays & Strings

## 1. Arrays

- **Fixed-size, contiguous (for primitives), zero-indexed** objects on the heap.
- `arr.length` is a **field** (no parentheses), unlike `str.length()`.
- **2D arrays in Java are arrays of arrays**, so rows can have different lengths (**jagged arrays**).
- Key helpers in `java.util.Arrays`: `toString`, `deepToString`, `sort`, `binarySearch` (array must be sorted!), `copyOf`, `fill`, `equals`.

---

## 2. Strings, Immutability & the String Pool

- **`String` is immutable:** Once created, its contents can never change. Every concatenation/replace creates a **new** `String`.
  - Benefits: Thread safety, security (URLs, class names, passwords), safe caching of `hashCode()`.
- **String Constant Pool (Heap):** String literals like `"hello"` are interned and reused.
  - `new String("hello")` forces a separate object on the heap — avoid it!
  - Always compare contents with `.equals()`, never `==`.

```text
Heap:
  String Pool: "java"  <── s1, s2 (s1 == s2 is true)
  Regular Heap: "java" <── s3 = new String("java") (s1 == s3 is false, s1.equals(s3) is true)
```

---

## 3. `StringBuilder` vs `StringBuffer` vs `String`

| Type | Mutable? | Thread-Safe? | Performance in Loops |
|------|----------|--------------|----------------------|
| `String` | No | Yes | O(n²) — creates garbage copies! |
| `StringBuilder` | Yes | No | **O(n)** — default choice in single thread |
| `StringBuffer` | Yes | Yes (`synchronized`) | Slightly slower; rarely needed today |

---

## 4. Text Blocks (Java 15+) & Regex Basics

- Text blocks `"""..."""` preserve multiline formatting without ugly `\n` escaping.
- `Pattern` + `Matcher` (in `java.util.regex`): Always **precompile** regex with `Pattern.compile(...)` if used inside a loop!

---

## Files in This Module

1. [ArraysDemo.java](ArraysDemo.java) — 1D, 2D, jagged arrays, `Arrays` utilities, shallow vs deep copy.
2. [StringsAndRegexDemo.java](StringsAndRegexDemo.java) — String Pool, immutability, `StringBuilder` benchmark, text blocks, Regex.
3. [Exercises.java](Exercises.java) — 6 self-checking DSA-style array & string problems.
