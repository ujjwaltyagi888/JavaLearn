# Day 11: JDBC - Exercises

These exercises will provide hands-on practice with Java's database connectivity API. You will need a database (like H2, SQLite, MySQL, or PostgreSQL) and the corresponding JDBC driver to complete them.

---

### Setup

1.  **Add the JDBC Driver**: If you are using a build tool like Maven or Gradle, add the appropriate JDBC driver dependency. For example, for H2:
    ```xml
    <!-- Maven -->
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <version>2.1.214</version>
    </dependency>
    ```
2.  **Database URL**: You'll need a JDBC URL. For an in-memory H2 database, you can use: `jdbc:h2:mem:testdb`.

---

### Exercise 1: Basic Connection and Query

**Task**: Connect to an in-memory H2 database, create a simple table, insert a row, and read it back.

1.  Establish a `Connection` to an H2 in-memory database.
2.  Use a `Statement` to execute a `CREATE TABLE` command (e.g., `CREATE TABLE users (id INT PRIMARY KEY, name VARCHAR(255))`).
3.  Use a `PreparedStatement` to `INSERT` a user into the table.
4.  Use another `PreparedStatement` to `SELECT` the user you just inserted.
5.  Process the `ResultSet` and print the user's details.
6.  Ensure all resources are closed correctly using `try-with-resources`.

**Goal**: Understand the full lifecycle of a simple JDBC operation.

---

### Exercise 2: Using `PreparedStatement`

**Task**: Create a method that retrieves a user by their ID, demonstrating the safety of `PreparedStatement`.

1.  Create a `User` class (or record) to hold user data.
2.  Write a method `Optional<User> findUserById(Connection conn, int id)`.
3.  Inside the method, use a `PreparedStatement` with a `?` placeholder for the ID.
4.  Set the ID parameter on the statement and execute the query.
5.  If a user is found in the `ResultSet`, create a `User` object and return it wrapped in an `Optional`. Otherwise, return `Optional.empty()`.
6.  Call this method from `main` to find both an existing and a non-existing user.

**Goal**: Practice using `PreparedStatement` for safe, parameterized queries.

---

### Exercise 3: Transaction Management

**Task**: Implement a money transfer operation that succeeds or fails as a single atomic unit.

1.  Create a table `accounts` with `id` and `balance` columns. Insert two accounts.
2.  Write a method `boolean transferMoney(Connection conn, int fromAccountId, int toAccountId, double amount)`.
3.  Inside the method, **disable auto-commit**: `conn.setAutoCommit(false);`.
4.  Use two `UPDATE` statements to:
    *   Subtract the `amount` from the `fromAccount`.
    *   Add the `amount` to the `toAccount`.
5.  Wrap these operations in a `try-catch` block. If everything succeeds, call `conn.commit()`.
6.  In the `catch` block, call `conn.rollback()` to undo the changes if an error occurs.
7.  In a `finally` block, always reset auto-commit back to `true`.
8.  Test both a successful transfer and a failed one (e.g., by trying to transfer more money than is in the account).

**Goal**: Learn how to group multiple SQL statements into a single transaction.

---

### Exercise 4: Batch Processing

**Task**: Use batch processing to efficiently insert multiple records.

1.  Create a `List` of new `User` objects to be inserted.
2.  Get a `Connection` and create a `PreparedStatement` for the `INSERT` operation.
3.  Iterate through your list of users. In each iteration:
    *   Set the parameters on the `PreparedStatement`.
    *   Call `pstmt.addBatch()`.
4.  After the loop, call `pstmt.executeBatch()` to send all the statements to the database at once.
5.  Check the `int[]` returned by `executeBatch()` to see how many rows were affected by each statement.

**Goal**: Understand how to use batch updates for performance-critical insertion tasks.
