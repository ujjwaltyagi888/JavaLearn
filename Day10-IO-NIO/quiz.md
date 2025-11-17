# Day 10: Java I/O and NIO - Quiz

Test your understanding of Java's I/O and NIO frameworks. Choose the best answer for each question.

---

**1. To read text data from a file, which pair of classes is most appropriate?**
a) `FileInputStream` and `BufferedInputStream`
b) `FileReader` and `BufferedReader`
c) `ObjectInputStream` and `FileInputStream`
d) `DataInputStream` and `FileInputStream`

**2. What is the primary benefit of wrapping an `InputStream` with a `BufferedInputStream`?**
a) It adds methods for reading primitive data types.
b) It automatically handles character encoding.
c) It significantly improves performance by reducing the number of I/O system calls.
d) It allows the stream to be used by multiple threads.

**3. What is the purpose of the `transient` keyword in object serialization?**
a) It marks a field that should not be included in the serialization process.
b) It marks a method that should be called during serialization.
c) It indicates that a class cannot be serialized.
d) It provides a version number for the class.

**4. What happens if you modify a class and try to deserialize an old version of it without a matching `serialVersionUID`?**
a) The deserialization will succeed, but some fields may be `null`.
b) It will throw an `InvalidClassException`.
c) It will throw a `ClassNotFoundException`.
d) The new fields will be initialized to their default values.

**5. Which of the following is NOT a core component of Java NIO?**
a) Channels
b) Buffers
c) Selectors
d) Streams

**6. What is the modern replacement for the `java.io.File` class?**
a) `java.nio.file.FileSystem`
b) `java.nio.file.Path`
c) `java.io.FileReader`
d) `java.nio.file.Files`

**7. Which statement is true about NIO compared to classic I/O?**
a) NIO is always stream-oriented.
b) NIO is always blocking.
c) NIO is buffer-oriented and supports non-blocking operations.
d) Classic I/O is always faster for all types of operations.

**8. For which task would `java.nio.file.Files` be most useful?**
a) Reading a file line by line into a `List<String>`.
b) Managing multiple network connections in a single thread.
c) Writing primitive data types to a stream.
d) Serializing an object to a file.

**9. The `try-with-resources` statement guarantees that which method will be called on a resource?**
a) `read()`
b) `finalize()`
c) `flush()`
d) `close()`

**10. What is a key advantage of using a `FileChannel` for copying files?**
a) It automatically handles character encoding.
b) It can perform "zero-copy" transfers, which is highly efficient.
c) It guarantees that the file will be compressed.
d) It is simpler to use than `Files.copy()`.

---
### Answers

1.  **b) `FileReader` and `BufferedReader`**. `Reader`s are for character data (text), and `BufferedReader` adds performance.
2.  **c) It significantly improves performance by reducing the number of I/O system calls**. This is the primary purpose of buffering.
3.  **a) It marks a field that should not be included in the serialization process**. This is used for sensitive or non-serializable fields.
4.  **b) It will throw an `InvalidClassException`**. This is the mechanism Java uses to ensure version compatibility.
5.  **d) Streams**. Streams are the core abstraction of classic I/O. NIO is based on Channels, Buffers, and Selectors.
6.  **b) `java.nio.file.Path`**. `Path` represents a location in the file system, and `Files` is a utility class that operates on `Path`s.
7.  **c) NIO is buffer-oriented and supports non-blocking operations**. This is the fundamental difference from classic I/O.
8.  **a) Reading a file line by line into a `List<String>`**. `Files.readAllLines()` does this in one line of code.
9.  **d) `close()`**. This is the method defined in the `AutoCloseable` interface that `try-with-resources` relies on.
10. **b) It can perform "zero-copy" transfers, which is highly efficient**. This allows the operating system to move data directly without copying it into the Java application's memory space.
