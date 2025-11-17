# Day 10: Java I/O and NIO - Q&A

This section contains common interview questions about Java's I/O and NIO frameworks.

---

### Classic I/O (`java.io`)

**Q1: What is the main difference between a `Reader`/`Writer` and an `InputStream`/`OutputStream`?**

**A:**
*   **`InputStream`/`OutputStream`** are **byte streams**, used for reading and writing raw binary data (e.g., image files, executables, or any non-text file).
*   **`Reader`/`Writer`** are **character streams**, used for reading and writing text data. They automatically handle the conversion between bytes and characters based on a specified character set (like UTF-8), making them the correct choice for text files.

**Q2: What is the purpose of `BufferedInputStream` and `BufferedReader`?**

**A:** They are decorator classes that add buffering to other streams. Instead of reading or writing one byte or character at a time from the underlying source (which is very inefficient), they read a large chunk of data into an internal buffer. Subsequent reads then come from this fast in-memory buffer. This dramatically reduces the number of system I/O calls and significantly improves performance. It is a best practice to always wrap file streams in a buffered stream.

**Q3: What is the `try-with-resources` statement and why is it so important for I/O?**

**A:** The `try-with-resources` statement, introduced in Java 7, automatically manages resources that implement the `AutoCloseable` interface. You declare the resource in parentheses after the `try` keyword, and the compiler guarantees that the resource's `close()` method will be called at the end of the block. This is critically important for I/O streams to prevent resource leaks (e.g., file handles remaining open), which can crash an application. It's safer and more concise than using a manual `finally` block.

---

### Object Serialization

**Q4: What is the `Serializable` interface?**

**A:** `Serializable` is a **marker interface**, meaning it has no methods. It simply "marks" a class as being eligible for serialization, allowing its state to be converted into a byte stream by an `ObjectOutputStream`.

**Q5: What is the purpose of the `transient` keyword?**

**A:** The `transient` keyword is used to mark a field in a `Serializable` class that should **not** be included in the serialization process. This is used for sensitive information (like passwords), fields that can be recalculated, or fields that represent non-serializable resources (like a database connection).

**Q6: Why is `serialVersionUID` important?**

**A:** `serialVersionUID` is a unique identifier for a `Serializable` class. During deserialization, the JVM checks if the `serialVersionUID` of the serialized object matches the `serialVersionUID` of the class on the classpath. If they don't match, it throws an `InvalidClassException`. This prevents errors that could occur if you try to deserialize an object into an incompatible version of its class. If you don't explicitly declare one, the JVM will generate one, but it can change if you modify the class structure, leading to versioning problems.

---

### New I/O (`java.nio`)

**Q7: What are the three main components of Java NIO?**

**A:**
1.  **Channels**: Conduits that can read and write data (analogous to streams).
2.  **Buffers**: The containers that data is read into or written from. All I/O in NIO happens through buffers.
3.  **Selectors**: A mechanism for non-blocking, multiplexed I/O, allowing a single thread to monitor multiple channels for I/O events.

**Q8: What are the main advantages of NIO over classic I/O?**

**A:**
*   **Non-Blocking**: NIO can perform non-blocking I/O, meaning a thread can request a read or write and then do other work while the I/O operation completes. This is key for building scalable servers.
*   **Buffer-Oriented**: NIO is buffer-oriented, giving you more control over data processing and memory.
*   **Performance**: For large data transfers, NIO's `FileChannel` can perform "zero-copy" operations, which are much faster than the stream-based copying of classic I/O.

**Q9: What is the purpose of the `Path` and `Files` classes in Java 7?**

**A:** They are the modern, preferred way to interact with the file system.
*   **`Path`** is an interface that represents a path in the file system. It is more powerful and flexible than the old `java.io.File` class.
*   **`Files`** is a utility class with many convenient static methods for common file operations, such as `Files.readAllLines()`, `Files.write()`, `Files.copy()`, and `Files.move()`. These methods often have better performance and error handling than their classic I/O counterparts.
