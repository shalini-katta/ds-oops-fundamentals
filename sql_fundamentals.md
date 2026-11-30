# SQL Fundamentals

SQL (Structured Query Language) is used to create, read, change, and remove data in relational databases. This guide introduces common concepts with small examples and explanations.

Examples use widely supported SQL. Some details, such as limiting rows, starting transactions, and automatically generating IDs, vary between database systems such as PostgreSQL, MySQL, SQLite, and SQL Server.

## SQL command groups and CRUD

SQL commands are often grouped by what they do:

| Group | Purpose | Common commands |
|---|---|---|
| DDL (Data Definition Language) | Define or change database structures | `CREATE`, `ALTER`, `DROP` |
| DML (Data Manipulation Language) | Add, change, or remove table data | `INSERT`, `UPDATE`, `DELETE` |
| DQL (Data Query Language) | Read data | `SELECT` |
| TCL (Transaction Control Language) | Control transactions | `COMMIT`, `ROLLBACK`, `SAVEPOINT` |
| DCL (Data Control Language) | Manage permissions | `GRANT`, `REVOKE` |

**CRUD** means Create, Read, Update, and Delete, the four basic operations on stored records:

| CRUD action | Typical SQL operation | Example |
|---|---|---|
| Create a record | `INSERT` | Add a customer row |
| Read records | `SELECT` | Find customers in Boston |
| Update a record | `UPDATE` | Change a customer's city |
| Delete a record | `DELETE` | Remove a customer row |

`CREATE TABLE` creates the table structure, while `INSERT` creates a record inside that table. `PATCH` is not a SQL command: it is commonly an HTTP API method for partially changing a resource. In SQL, change selected columns with `UPDATE ... SET ... WHERE ...`.

## 1. Tables, rows, and columns

A relational database organizes related information into tables. A table has columns, which describe the data, and rows, which contain individual records.

Example `customers` table:

| customer_id | name | city |
|---:|---|---|
| 1 | Ava Patel | Boston |
| 2 | Ben Carter | Seattle |
| 3 | Cy Nguyen | Boston |

Here, `customer_id`, `name`, and `city` are columns. Each customer is a row.

## 2. Create a table

`CREATE TABLE` defines a table and its columns. Constraints describe rules the database must enforce.

```sql
CREATE TABLE customers (
    customer_id INTEGER PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    city VARCHAR(100)
);

CREATE TABLE orders (
    order_id INTEGER PRIMARY KEY,
    customer_id INTEGER NOT NULL,
    order_date DATE NOT NULL,
    total DECIMAL(10, 2) NOT NULL CHECK (total >= 0),
    status VARCHAR(20) NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);
```

- `PRIMARY KEY` uniquely identifies each row and cannot be missing.
- `NOT NULL` requires a value.
- `CHECK` validates a condition, here preventing a negative order total.
- `FOREIGN KEY` links an order to a customer that exists in `customers`.
- `DECIMAL(10, 2)` stores a number with up to 10 digits and 2 digits after the decimal point, useful for money.

Automatic ID generation uses database-specific syntax. The examples below insert IDs explicitly to stay simple.

## 3. Insert rows

`INSERT INTO` adds rows. Naming the columns makes the values easier to understand and less dependent on column order.

```sql
INSERT INTO customers (customer_id, name, city)
VALUES
    (1, 'Ava Patel', 'Boston'),
    (2, 'Ben Carter', 'Seattle'),
    (3, 'Cy Nguyen', 'Boston');

INSERT INTO orders (order_id, customer_id, order_date, total, status)
VALUES
    (101, 1, '2026-01-10', 120.00, 'shipped'),
    (102, 1, '2026-01-12', 45.50, 'pending'),
    (103, 2, '2026-01-13', 80.00, 'shipped');
```

Text and date values are in single quotes. Numeric values are not.

## 4. Read data with SELECT

`SELECT` chooses which columns to return; `FROM` says which table to read.

```sql
SELECT name, city
FROM customers;
```

This returns the `name` and `city` columns for every customer. To return all columns, use `SELECT *`, but naming the columns is usually clearer.

## 5. Filter rows with WHERE

`WHERE` keeps only rows that match a condition.

```sql
SELECT name, city
FROM customers
WHERE city = 'Boston';
```

Result:

| name | city |
|---|---|
| Ava Patel | Boston |
| Cy Nguyen | Boston |

Common comparison operators are `=`, `<>` (not equal), `<`, `<=`, `>`, and `>=`.

Combine conditions with `AND` and `OR`:

```sql
SELECT order_id, total, status
FROM orders
WHERE total >= 50 AND status = 'shipped';
```

Other useful filters include:

```sql
-- Match one of several values
SELECT name
FROM customers
WHERE city IN ('Boston', 'Seattle');

-- Match a range, including both endpoints
SELECT order_id, total
FROM orders
WHERE total BETWEEN 50 AND 120;

-- Match text patterns: % means any number of characters
SELECT name
FROM customers
WHERE name LIKE 'A%';
```

## 6. Sort and limit results

`ORDER BY` sorts the results. Use `ASC` for ascending order or `DESC` for descending order. Ascending is the default.

```sql
SELECT order_id, total
FROM orders
ORDER BY total DESC;
```

To return only a few rows, many databases support `LIMIT`:

```sql
SELECT order_id, total
FROM orders
ORDER BY total DESC
LIMIT 2;
```

This returns the two most expensive orders. SQL Server and some other databases use different syntax for limiting rows.

## 7. Remove duplicate results with DISTINCT

`DISTINCT` returns each different value or combination of values once.

```sql
SELECT DISTINCT city
FROM customers;
```

This returns Boston and Seattle rather than repeating Boston.

## 8. Calculate summary values

Aggregate functions calculate one value from multiple rows:

- `COUNT()` counts rows or values.
- `SUM()` adds values.
- `AVG()` calculates an average.
- `MIN()` and `MAX()` find the smallest and largest values.

```sql
SELECT COUNT(*) AS order_count,
       SUM(total) AS total_sales,
       AVG(total) AS average_order
FROM orders;
```

`AS` gives a result column a readable label, called an alias.

## 9. Group and filter summaries

`GROUP BY` makes one group for each distinct value. Aggregate functions then calculate a result per group.

```sql
SELECT customer_id, COUNT(*) AS order_count, SUM(total) AS amount_spent
FROM orders
GROUP BY customer_id;
```

`HAVING` filters groups after aggregation. Use `WHERE` to filter individual rows before grouping.

```sql
SELECT customer_id, SUM(total) AS amount_spent
FROM orders
GROUP BY customer_id
HAVING SUM(total) > 100;
```

This returns customers whose combined order totals exceed 100.

## 10. Combine tables with JOIN

A `JOIN` combines rows from tables using a related column. Here, `orders.customer_id` refers to `customers.customer_id`. Table aliases (`c` and `o`) make queries shorter.

### INNER JOIN

Returns only rows that have a match in both tables. `JOIN` by itself usually means `INNER JOIN`.

```sql
SELECT c.name, o.order_id, o.total
FROM customers AS c
INNER JOIN orders AS o ON o.customer_id = c.customer_id;
```

### LEFT JOIN

Returns every row from the left table (`customers`) and matching rows from the right table (`orders`). If there is no order, the order columns contain `NULL`.

```sql
SELECT c.name, o.order_id
FROM customers AS c
LEFT JOIN orders AS o ON o.customer_id = c.customer_id;
```

Customer Cy appears even if they have no orders.

### RIGHT JOIN

Returns every row from the right table (`orders`) and matching rows from the left table (`customers`). A missing customer match produces `NULL` for customer columns. A foreign key normally prevents such an unmatched order, but the join type is useful when the right side must all be retained.

```sql
SELECT c.name, o.order_id
FROM customers AS c
RIGHT JOIN orders AS o ON o.customer_id = c.customer_id;
```

You can usually express the same result by swapping the table order and using `LEFT JOIN`. Some databases do not support `RIGHT JOIN`.

### FULL OUTER JOIN

Returns all matching rows, plus unmatched rows from both tables. Missing values on either side are `NULL`.

```sql
SELECT c.name, o.order_id
FROM customers AS c
FULL OUTER JOIN orders AS o ON o.customer_id = c.customer_id;
```

Some databases, including MySQL, do not support `FULL OUTER JOIN` directly. One alternative is combining a `LEFT JOIN` and a `RIGHT JOIN` with `UNION`.

### CROSS JOIN

Returns every possible combination of rows from the two tables. If one table has 3 rows and the other has 4, the result has 12 rows.

```sql
SELECT c.name, o.status
FROM customers AS c
CROSS JOIN orders AS o;
```

Use this deliberately; it does not need an `ON` condition and can create a very large result.

### SELF JOIN

A self join joins a table to itself. For example, an `employees` table can store each employee's manager in `manager_id`:

```sql
SELECT employee.name AS employee,
       manager.name AS manager
FROM employees AS employee
LEFT JOIN employees AS manager
    ON employee.manager_id = manager.employee_id;
```

The aliases let the query treat the same table as two roles: employee and manager.

### Semi join and anti join patterns

These names describe common join patterns. They are usually written with `EXISTS` or `NOT EXISTS`, rather than a `SEMI JOIN` keyword.

```sql
-- Semi join pattern: customers who have at least one order
SELECT c.name
FROM customers AS c
WHERE EXISTS (
    SELECT 1
    FROM orders AS o
    WHERE o.customer_id = c.customer_id
);

-- Anti join pattern: customers who have no orders
SELECT c.name
FROM customers AS c
WHERE NOT EXISTS (
    SELECT 1
    FROM orders AS o
    WHERE o.customer_id = c.customer_id
);
```

`EXISTS` checks whether the subquery finds a row. It does not duplicate a customer when that customer has multiple orders.

### NATURAL JOIN

`NATURAL JOIN` automatically matches columns with the same names in both tables. It can become confusing if a new same-named column is added, so explicit `JOIN ... ON ...` conditions are usually easier to understand and maintain.

## 11. Understand NULL

`NULL` means a value is missing or unknown. It is not the same as zero or an empty string. Use `IS NULL` or `IS NOT NULL` to test for it; `= NULL` does not work as expected.

```sql
SELECT name
FROM customers
WHERE city IS NULL;
```

Most aggregate functions ignore `NULL` values. `COUNT(*)` counts rows, while `COUNT(column)` counts only non-NULL values in that column.

## 12. Update existing rows

`UPDATE` changes values. The `WHERE` clause is important: without it, every row in the table is updated.

```sql
UPDATE orders
SET status = 'shipped'
WHERE order_id = 102;
```

This changes only order 102. Before a large update, run a `SELECT` with the same `WHERE` clause to confirm which rows will be affected.

## 13. Delete rows

`DELETE` removes rows. Without `WHERE`, it removes every row from the table.

```sql
DELETE FROM orders
WHERE order_id = 103;
```

Check the matching rows with `SELECT` before deleting important data. `DROP TABLE` is different: it removes the table definition and its data.

## 14. Use a subquery

A subquery is a query inside another query. This example finds customers who have an order over 100.

```sql
SELECT name
FROM customers
WHERE customer_id IN (
    SELECT customer_id
    FROM orders
    WHERE total > 100
);
```

Subqueries are useful when one query's result is needed as a filter or input to another query.

## 15. Use transactions

A transaction groups changes so they can be saved together or cancelled together.

```sql
BEGIN;

UPDATE orders
SET status = 'shipped'
WHERE order_id = 102;

COMMIT;
```

- `COMMIT` saves the transaction's changes.
- `ROLLBACK` cancels changes made since the transaction began.

Transaction-start syntax varies by database. Use transactions when several changes must succeed or fail as one unit.

## 16. Add an index

An index helps the database find rows faster when filtering or joining on a column.

```sql
CREATE INDEX idx_orders_customer_id
ON orders (customer_id);
```

Indexes can speed up reads, but take storage and may make inserts, updates, and deletes slower. Add them to columns that are frequently searched or joined, not automatically to every column.

## A simple way to read a query

```sql
SELECT c.name, o.total
FROM customers AS c
JOIN orders AS o ON o.customer_id = c.customer_id
WHERE o.status = 'shipped'
ORDER BY o.total DESC;
```

Read it as: combine customers with their orders, keep shipped orders, show the customer's name and order total, then sort from largest to smallest total.

## Common query order

Although a query is written starting with `SELECT`, its clauses are commonly understood in this order:

1. `FROM` and `JOIN` choose and combine tables.
2. `WHERE` filters rows.
3. `GROUP BY` forms groups.
4. `HAVING` filters groups.
5. `SELECT` chooses the output columns and calculations.
6. `ORDER BY` sorts the results.
7. `LIMIT` (where supported) restricts the number of results.

## SQL safety tips

- For `UPDATE` and `DELETE`, check the target rows with a matching `SELECT` first.
- Use transactions for related changes that must be all-or-nothing.
- In applications, use parameterized queries instead of joining untrusted text into SQL strings. Placeholder syntax depends on the database library.
- Give tables and columns clear names, and use constraints to protect data quality.

## Find the highest and second-highest salary

Assume an `employees` table with `employee_id`, `name`, and `salary` columns. For example, the data might include Ben and Cy both earning `110000`, while Eli earns `95000`.

### Highest salary

`MAX()` returns the largest non-`NULL` salary:

```sql
SELECT MAX(salary) AS highest_salary
FROM employees;
```

To return the employee or employees earning that salary, use the result as a subquery:

```sql
SELECT employee_id, name, salary
FROM employees
WHERE salary = (SELECT MAX(salary) FROM employees);
```

If multiple employees tie for the highest salary, this returns all of them.

### Second-highest distinct salary

To get the second-highest **distinct salary**, find the maximum salary that is less than the overall maximum:

```sql
SELECT MAX(salary) AS second_highest_salary
FROM employees
WHERE salary < (SELECT MAX(salary) FROM employees);
```

With Ben and Cy tied at `110000`, this returns `95000`. To return all employees earning the second-highest distinct salary:

```sql
SELECT employee_id, name, salary
FROM employees
WHERE salary = (
    SELECT MAX(salary)
    FROM employees
    WHERE salary < (SELECT MAX(salary) FROM employees)
);
```

If there are fewer than two distinct non-`NULL` salaries, the result is `NULL` (or the employee query returns no rows).

### Using a window function

`DENSE_RANK()` gives equal salaries the same rank and does not skip the next rank. This is another way to return everyone at the second-highest distinct salary:

```sql
WITH ranked_employees AS (
    SELECT employee_id,
           name,
           salary,
           DENSE_RANK() OVER (ORDER BY salary DESC) AS salary_rank
    FROM employees
)
SELECT employee_id, name, salary
FROM ranked_employees
WHERE salary_rank = 2;
```

By contrast, `ROW_NUMBER()` gives every row a different position. Use it when “second” means the second employee row after sorting, even if the top salary is tied. Add a tie-breaker such as `employee_id` to make that ordering predictable.