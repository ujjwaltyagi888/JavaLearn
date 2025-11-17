# Day 10: Java I/O and New I/O (NIO)

This section covers file handling and data streaming in Java, exploring both the classic `java.io` package and the modern, more performant New I/O (`java.nio`) framework.

---

### 1. Classic I/O (`java.io`)

The original I/O library in Java is stream-based, blocking, and organized into a clear hierarchy.

#### a) Stream Hierarchy

*   **Byte Streams**: Used for handling binary data (any type of file).
    *   `InputStream`: The abstract base class for reading bytes.
    *   `OutputStream`: The abstract base class for writing bytes.
*   **Character Streams**: Used for handling text data, automatically handling character encoding.
    *   `Reader`: The abstract base class for reading characters.
    *   `Writer`: The abstract base class for writing characters.

#### b) The Decorator Pattern and Common Classes

The `java.io` library heavily uses the decorator pattern to add functionality to basic streams.

*   `FileInputStream` / `FileOutputStream`: Read from and write to files as a stream of bytes.
*   `FileReader` / `FileWriter`: Read from and write to text files as a stream of characters.
*   **Buffered Streams**: `BufferedInputStream` / `BufferedReader` wrap other streams to add a memory buffer, which significantly improves performance by reducing the number of I/O calls to the underlying system. **Always wrap your file streams with a buffered stream.**
*   **Data Streams**: `DataInputStream` / `DataOutputStream` allow you to read and write primitive Java data types in a portable way.
*   **Object Streams**: `ObjectInputStream` / `ObjectOutputStream` are used for object serialization.

#### c) Resource Management (`try-with-resources`)

All I/O streams are resources that must be closed to prevent leaks. The `try-with-resources` statement is the only correct and safe way to do this, as it guarantees that `close()` is called, even if exceptions occur.

```java
// Correct way to read a text file line by line
try (BufferedReader reader = new BufferedReader(new FileReader("file.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        System.out.println(line);
    }
} catch (IOException e) {
    // Handle exception
}
```

---

### 2. Object Serialization

Serialization is the process of converting an object's state into a byte stream, which can then be saved to a file or sent over a network. Deserialization is the reverse process.

*   **`Serializable` Interface**: A class must implement this marker interface to be serializable.
*   **`transient` Keyword**: Use this keyword to mark fields that should **not** be included in the serialization process (e.g., passwords, database connections).
*   **`serialVersionUID`**: A version ID for a serializable class. It's a `static`, `final`, `long` field. If you change a class (e.g., add or remove a field) but want it to remain compatible with old serialized versions, you must manage the `serialVersionUID` carefully. If you don't declare one, the JVM will generate one based on the class structure, which can lead to `InvalidClassException` if the class changes.

---

### 3. New I/O (`java.nio`)

NIO was introduced in Java 1.4 to address the limitations of the classic I/O model. It is buffer-oriented, non-blocking, and generally more performant.

#### a) Core Concepts

*   **Channels**: The conduits for I/O operations (analogous to streams). Examples: `FileChannel`, `SocketChannel`.
*   **Buffers**: The containers for data (`ByteBuffer`, `CharBuffer`, etc.). Data is read from a channel into a buffer, or written from a buffer to a channel.
*   **Selectors**: A mechanism for non-blocking, multiplexed I/O, allowing a single thread to manage multiple channels. This is crucial for high-performance servers.

#### b) The `Path` and `Files` Classes (Java 7+)

These classes provide a modern, powerful, and platform-independent way to work with the file system, replacing the clunky `java.io.File` class.

*   **`Path`**: An object that represents a path on the file system.
*   **`Files`**: A utility class with static methods for common file operations.

```java
// Modern way to read a file
Path path = Paths.get("file.txt");
try {
    List<String> lines = Files.readAllLines(path);
    // ...
} catch (IOException e) {
    // Handle exception
}

// Modern way to write to a file
List<String> lines = Arrays.asList("hello", "world");
Files.write(path, lines);
```

#### c) High-Performance File I/O

`FileChannel` provides a highly efficient way to transfer data.

*   **Zero-Copy**: Methods like `transferTo()` and `transferFrom()` can often move data directly between file channels without copying it through user-space memory, offering a significant performance boost for large file copies.

```java
// High-performance file copy
try (FileChannel sourceChannel = new FileInputStream("source.dat").getChannel();
     FileChannel destChannel = new FileOutputStream("dest.dat").getChannel()) {
    destChannel.transferFrom(sourceChannel, 0, sourceChannel.size());
}
