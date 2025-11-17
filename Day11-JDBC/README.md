# Day 11: Java Database Connectivity (JDBC)

This section covers the fundamentals of connecting a Java application to a relational database using the JDBC API.

---

### 1. What is JDBC?

JDBC is a standard Java API for database-independent connectivity between the Java programming language and a wide range of databases. It provides a set of classes and interfaces that allow a Java application to send SQL statements to a database and process the results.

---

### 2. JDBC Architecture

The JDBC architecture consists of two main layers:

1.  **JDBC API**: Provides the application-to-JDBC Manager connection. This is what your application code uses directly (`Connection`, `Statement`, etc.).
2.  **JDBC Driver Manager**: Handles the connection to a specific database driver. It ensures that the correct driver is used to communicate with the database.

---

### 3. Core JDBC Interfaces and Classes

*   **`Driver`**: A database-specific implementation that knows how to communicate with a particular database. You typically load this once.
*   **`DriverManager`**: Used to get a `Connection` to the database. It manages a list of registered drivers.
*   **`Connection`**: Represents a single session with the database.
*   **`Statement`**: Used to execute a static SQL query. Prone to SQL injection.
*   **`PreparedStatement`**: **Preferred over `Statement`**. It represents a pre-compiled SQL statement that can be executed multiple times efficiently. It helps prevent SQL injection by treating parameters as data, not as executable code.
*   **`ResultSet`**: A table of data representing the results of a database query. You iterate through it to access the data row by row.
*   **`SQLException`**: A checked exception thrown to indicate an error during a database operation.

---

### 4. Steps for a Basic JDBC Operation

1.  **Load the Driver** (optional in modern JDBC): `Class.forName("com.mysql.cj.jdbc.Driver");`
2.  **Establish a Connection**: `Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);`
3.  **Create a Statement**: `PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM users WHERE id = ?");`
4.  **Execute the Query**:
    *   For `SELECT`: `ResultSet rs = pstmt.executeQuery();`
    *   For `INSERT`, `UPDATE`, `DELETE`: `int rowsAffected = pstmt.executeUpdate();`
5.  **Process the `ResultSet`**:
    ```java
    while (rs.next()) {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        // ...
    }
    ```
6.  **Close Resources**: **Crucial**. Connections, statements, and result sets must be closed to release database resources. Always use a `try-with-resources` block to ensure this happens.

---

### 5. `try-with-resources` for JDBC

This is the standard, safe way to handle JDBC resources.

```java
String sql = "SELECT * FROM users";
try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
     Statement stmt = conn.createStatement();
     ResultSet rs = stmt.executeQuery(sql)) {

    while (rs.next()) {
        // process results
    }
} catch (SQLException e) {
    // handle exception
}
// conn, stmt, and rs are all automatically closed here.
```

---

### 6. Transaction Management

By default, JDBC is in **auto-commit mode**, meaning every SQL statement is its own transaction. For multi-statement transactions, you must manage it manually:

1.  **Disable Auto-Commit**: `conn.setAutoCommit(false);`
2.  **Execute Statements**: Perform your series of `INSERT`, `UPDATE`, etc.
3.  **Commit or Rollback**:
    *   If all statements succeed: `conn.commit();`
    *   If an error occurs: `conn.rollback();` in a `catch` block.
4.  **Re-enable Auto-Commit** (in a `finally` block): `conn.setAutoCommit(true);`

---

### 7. Batch Processing

Batch processing allows you to group multiple SQL statements and send them to the database in a single "batch," which can be much more efficient than sending them one by one.

```java
try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO users(name) VALUES(?)")) {
    pstmt.setString(1, "Alice");
    pstmt.addBatch();

    pstmt.setString(1, "Bob");
    pstmt.addBatch();

    int[] updateCounts = pstmt.executeBatch();
}
