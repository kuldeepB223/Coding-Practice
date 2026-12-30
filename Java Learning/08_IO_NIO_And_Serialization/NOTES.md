# Module 08 — I/O, NIO.2 & Serialization

## 1. Classic `java.io` vs Modern `java.nio.file` (NIO.2)

- **Byte streams** (`InputStream` / `OutputStream`): raw bytes (images, PDFs, zip, binary).
- **Character streams** (`Reader` / `Writer`): text with explicit encoding — **always specify `StandardCharsets.UTF_8`!**
- **Buffering** (`BufferedReader` / `BufferedWriter`): batches disk syscalls for huge speedups (Decorator pattern!).
- **NIO.2 (`Path` + `Files`, Java 7/11+):** Modern, cleaner, throws helpful exceptions, supports streaming huge files lazily with `Files.lines(path)` (always wrap in `try-with-resources`!).

---

## 2. Java Serialization Caveats

- Implement `Serializable` + declare an explicit `private static final long serialVersionUID = 1L;`.
- Mark sensitive or non-serializable fields (passwords, sockets, caches) as **`transient`** so they are skipped during serialization.
- **Security warning:** Deserializing untrusted Java binary streams is a well-known RCE vulnerability. In modern production systems, prefer **JSON, Protobuf, or Avro** over Java's native serialization!

---

## Files in This Module

1. [FileIoAndNioDemo.java](FileIoAndNioDemo.java) — `Path`/`Files`, UTF-8 read/write, streaming `Files.lines`, `Files.walk`, atomic temp cleanup.
2. [SerializationDemo.java](SerializationDemo.java) — `Serializable`, `serialVersionUID`, `transient` fields, round-trip test with cleanup.
3. [Exercises.java](Exercises.java) — CSV parser, word counter over file, directory size calculator.
