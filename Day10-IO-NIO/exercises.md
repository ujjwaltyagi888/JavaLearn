# Day 10: Java I/O and NIO - Exercises

These exercises will provide hands-on practice with both classic and modern Java I/O.

---

### Exercise 1: Reading and Writing with Classic I/O

**Task**: Write a program that reads a text file line by line, converts each line to uppercase, and writes the result to a new file.

1.  Create a text file named `input.txt` with a few lines of text.
2.  Write a Java method that uses a `BufferedReader` (wrapped around a `FileReader`) to read `input.txt`.
3.  Use a `BufferedWriter` (wrapped around a `FileWriter`) to write to a new file named `output.txt`.
4.  Inside a loop, read each line from the input file, convert it to uppercase using `line.toUpperCase()`, and write it to the output file.
5.  **Crucially**, use a `try-with-resources` block to ensure both the reader and writer are automatically closed.
6.  Verify the contents of `output.txt`.

**Goal**: Understand the decorator pattern in `java.io` and the correct way to manage I/O resources.

---

### Exercise 2: Object Serialization

**Task**: Create a `User` object, serialize it to a file, and then deserialize it back into an object.

1.  Create a `User` class that implements the `Serializable` interface.
    *   It should have fields for `username` (String) and `level` (int).
    *   Add a **`transient`** field for `password` (String).
    *   Declare a `public static final long serialVersionUID = 1L;`.
2.  In `main`, create an instance of the `User` class and set all its fields.
3.  Use an `ObjectOutputStream` (wrapped around a `FileOutputStream`) to write the `User` object to a file named `user.ser`.
4.  Then, use an `ObjectInputStream` (wrapped around a `FileInputStream`) to read the object back from the file.
5.  Cast the deserialized object back to a `User`.
6.  Print the `username` and `level` to verify they were restored. Print the `password` and observe that it is `null` because it was marked as `transient`.

**Goal**: Learn the basics of object serialization and the purpose of the `transient` keyword and `serialVersionUID`.

---

### Exercise 3: Reading and Writing with NIO's `Files` Class

**Task**: Repeat Exercise 1, but this time use the modern `java.nio.file.Files` utility class.

1.  Use the same `input.txt` file.
2.  Use `Paths.get()` to create `Path` objects for the input and output files.
3.  Read all lines from the input file in a single line of code using `Files.readAllLines()`.
4.  Use a stream to process the list of lines, converting each to uppercase.
5.  Write the processed list of lines to the output file in a single line of code using `Files.write()`.
6.  Verify the contents of the output file.

**Goal**: Appreciate the simplicity and power of the modern `java.nio.file` API for common file operations.

---

### Exercise 4: High-Performance File Copy with `FileChannel`

**Task**: Write a program to copy a large file efficiently using `FileChannel`.

1.  Find or create a large file on your system (e.g., a video, an image, or a large text file).
2.  Write a method that accepts two `String` arguments: the source file path and the destination file path.
3.  Inside a `try-with-resources` block, open a `FileChannel` from a `FileInputStream` for the source and another `FileChannel` from a `FileOutputStream` for the destination.
4.  Use the `transferTo()` or `transferFrom()` method on the channels to perform the copy in a single operation.
5.  Run the program and verify that the file was copied correctly.

**Goal**: Understand how to use `FileChannel` for high-performance I/O, leveraging potential "zero-copy" capabilities of the underlying operating system.
