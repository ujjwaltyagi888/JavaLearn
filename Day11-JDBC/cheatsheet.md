# Day 11: JDBC - Cheatsheet

A one-page summary of core JDBC concepts and best practices.

---

### Core Interfaces & Classes

| Class/Interface       | Purpose                                                    | Key Methods                                       |
| :-------------------- | :--------------------------------------------------------- | :------------------------------------------------ |
| **`DriverManager`**   | Manages drivers, provides connections.                     | `getConnection(url, user, pass)`                  |
| **`Connection`**      | A session with the database.                               | `prepareStatement()`, `createStatement()`, `commit()`, `rollback()`, `close()` |
| **`Statement`**       | Executes static SQL. (Avoid; use `PreparedStatement`).     | `executeQuery()`, `executeUpdate()`               |
| **`PreparedStatement`**| **Preferred.** Executes pre-compiled, parameterized SQL. | `setString()`, `setInt()`, `executeQuery()`, `executeUpdate()`, `addBatch()` |
| **`CallableStatement`**| Executes stored procedures.                               | `registerOutParameter()`, `execute()`             |
| **`ResultSet`**       | A table of data from a `SELECT` query.                     | `next()`, `getString()`, `getInt()`, `close()`      |

---

### Basic JDBC Workflow

1.  **Get `Connection`**: Use `DriverManager.getConnection(...)`.
2.  **Create `PreparedStatement`**: `conn.prepareStatement("...")`.
3.  **Set Parameters**: `pstmt.setString(1, "value")`.
4.  **Execute**: `executeQuery()` for `SELECT`, `executeUpdate()` for `INSERT`/`UPDATE`/`DELETE`.
5.  **Process `ResultSet`**: `while (rs.next()) { ... }`.
6.  **Close Resources**: **Always use `try-with-resources`**.

---

### `try-with-resources` - The Standard Way

This guarantees that all resources implementing `AutoCloseable` are closed, preventing leaks.

```java
String sql = "SELECT name FROM users WHERE id = ?";
try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
     PreparedStatement pstmt = conn.prepareStatement(sql)) {

    pstmt.setInt(1, 101);
    try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
            System.out.println(rs.getString("name"));
        }
    }
} catch (SQLException e) {
    // Handle exceptions
}
// conn, pstmt, and rs are all automatically closed here.
```

---

### Key Concepts

*   **SQL Injection**: A security vulnerability where user input is executed as SQL code. **`PreparedStatement` prevents this.**
*   **Transaction Management**:
    *   By default, auto-commit is **on**.
    *   For multi-statement transactions, call `conn.setAutoCommit(false)`.
    *   Use `conn.commit()` on success or `conn.rollback()` on failure.
*   **Batch Processing**:
    *   Group multiple `INSERT` or `UPDATE` statements together for better performance.
    *   Use `pstmt.addBatch()` to add a statement to the batch.
    *   Use `pstmt.executeBatch()` to send the batch to the database.

---

### `Statement` vs. `PreparedStatement`

| Feature              | `Statement`                          | `PreparedStatement`                            |
| :------------------- | :----------------------------------- | :--------------------------------------------- |
| **Security**         | **Vulnerable to SQL injection.**     | **Safe from SQL injection.**                   |
| **Performance**      | Slower. Re-compiled every time.      | Faster. Pre-compiled and can be reused.        |
| **Parameterization** | Manual (string concatenation).       | Parameterized (`?` placeholders).              |
| **When to Use**      | Almost never. Maybe for a one-time DDL statement. | **Always the default choice.**                 |
