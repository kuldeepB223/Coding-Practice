# Module 06 — Java Collections Framework (Internals & Mastery)

## 1. Hierarchy Overview

```text
Iterable<E>
 └── Collection<E>
      ├── List<E>   (SequencedCollection)  -> ArrayList, LinkedList, CopyOnWriteArrayList
      ├── Set<E>                           -> HashSet, LinkedHashSet, TreeSet (SequencedSet)
      └── Queue<E>                         -> PriorityQueue, ArrayDeque (Deque)

Map<K, V> (NOT a Collection!)
 ├── HashMap
 ├── LinkedHashMap  (SequencedMap)
 ├── TreeMap        (SequencedMap, SortedMap)
 └── ConcurrentHashMap
```

---

## 2. Internal Mechanics You MUST Know (Interview Favorites!)

### `ArrayList`
- Backed by `Object[]` (default initial capacity `10` on first add).
- When full, grows by **~1.5×** (`oldCapacity + (oldCapacity >> 1)`), copying into a new array.
- Amortized O(1) append, O(1) random access, O(n) insert/remove in middle.

### `HashMap` (Java 8+)
- Backed by array of buckets (`Node<K,V>[]`), default capacity **16**, load factor **0.75** (resizes to 2× when size > 12).
- Bucket index: `(n - 1) & hash(key)` where `hash` XORs upper 16 bits into lower 16 bits to reduce collisions.
- **Collision handling:**
  - Initially a singly linked list.
  - When a bucket has **≥ 8** nodes AND table capacity **≥ 64**, it **treeifies** into a **Red-Black Tree** (worst-case lookup improves from O(n) to **O(log n)**!).
  - Shrinks back to linked list below **6** nodes.
- **Critical rule:** **Never use a mutable object as a `HashMap` key** if fields used in `hashCode()`/`equals()` can change after insertion — the entry becomes lost!

### `LinkedHashMap`
- `HashMap` + doubly linked list maintaining either **insertion order** (default) or **access order** (`accessOrder = true` — makes building an **LRU Cache** trivial by overriding `removeEldestEntry`!).

### `TreeMap` / `TreeSet`
- Backed by a **Red-Black Tree** (self-balancing BST). Keys sorted by natural order (`Comparable`) or custom `Comparator`.

### `ArrayDeque`
- Resizable circular array. **Preferred** over legacy `Stack` and `LinkedList` for both stacks (LIFO) and queues (FIFO)!

---

## 3. Fail-Fast vs Fail-Safe Iterators

- **Fail-Fast** (`ArrayList`, `HashMap`, `HashSet`): Tracks a `modCount`. Modifying structurally during iteration (except via `iterator.remove()`) throws `ConcurrentModificationException`.
- **Fail-Safe (weakly consistent)** (`CopyOnWriteArrayList`, `ConcurrentHashMap`): Iterates over a snapshot or tolerates concurrent modification safely.

---

## 4. `Comparable` vs `Comparator`

- `Comparable<T>`: **Natural ordering** implemented inside the class (`compareTo`).
- `Comparator<T>`: **External/custom ordering** (`Comparator.comparing(User::age).thenComparing(User::name)`).

---

## 5. Java 21 Sequenced Collections

Java 21 unified ordered collections with `SequencedCollection`, `SequencedSet`, and `SequencedMap`:
- `getFirst()`, `getLast()`, `addFirst()`, `addLast()`, `removeFirst()`, `removeLast()`, `reversed()`!

---

## Files in This Module

1. [ListsSetsQueuesDemo.java](ListsSetsQueuesDemo.java) — `ArrayList`, `HashSet`/`LinkedHashSet`/`TreeSet`, `ArrayDeque`, `PriorityQueue`, safe removal.
2. [MapsAndInternalsDemo.java](MapsAndInternalsDemo.java) — `computeIfAbsent`, `merge`, `LinkedHashMap` access order, mutable-key trap.
3. [SortingAndSequencedCollectionsDemo.java](SortingAndSequencedCollectionsDemo.java) — `Comparable`, chained `Comparator`, Java 21 `SequencedCollection` & `SequencedMap`.
4. [Exercises.java](Exercises.java) — Self-checking exercises including **LRU Cache**, Two Sum, Top-K Frequent, Group Anagrams.
