# DS and OOP Fundamentals

Basic knowledge about data structures and object-oriented programming.

## Core Java OOP Demos

Four small, dependency-free Java programs demonstrate the four core object-oriented programming (OOP) concepts. A separate constructor example is included as well.

Related guides:

- [fundamental_data_structures.md](fundamental_data_structures.md): language-neutral data structure concepts.
- [data_structures.md](data_structures.md): Java-specific implementations and examples.
- [sql_fundamentals.md](sql_fundamentals.md): language-neutral SQL concepts and query examples.

## The four OOP concepts

- **Encapsulation:** `BankAccount` keeps its balance private and allows changes through methods that validate deposits and withdrawals.
- **Abstraction:** `Shape` defines an `area()` operation without specifying its formula. `Circle` and `Rectangle` provide the formulas.
- **Inheritance:** `Car` extends `Vehicle` and inherits its `start()` method.
- **Polymorphism:** `PolymorphismDemo` shows method overloading (`greet`) and method overriding (`makeSound`).

## Requirements

Install a JDK (Java Development Kit) 8 or later. Confirm both commands are available:

```text
java -version
javac -version
```

## Compile and run

Open a terminal in the `java-examples` directory. Run each demo independently. The commands below work on macOS and Linux; the compiled `.class` files are placed in `out`.

```sh
mkdir -p out
javac -d out src/EncapsulationDemo.java && java -cp out EncapsulationDemo
javac -d out src/AbstractionDemo.java && java -cp out AbstractionDemo
javac -d out src/InheritanceDemo.java && java -cp out InheritanceDemo
javac -d out src/PolymorphismDemo.java && java -cp out PolymorphismDemo
javac -d out src/ConstructorDemo.java && java -cp out ConstructorDemo
```

For Windows PowerShell, create the output folder with:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
```

Then compile and run one demo at a time, replacing `EncapsulationDemo` with the class you want to run:

```powershell
javac -d out src\EncapsulationDemo.java
if ($LASTEXITCODE -eq 0) { java -cp out EncapsulationDemo }
```

## Expected output

### EncapsulationDemo

```text
Withdrawal successful: true
Balance: $120
```

### AbstractionDemo

```text
Circle area: 12.57
Rectangle area: 12.00
```

### InheritanceDemo

```text
Vehicle starts.
Car drives.
```

### PolymorphismDemo

```text
=== Core Java Polymorphism Demo ===

1. Compile-time polymorphism: method overloading
Hello, Java!
Welcome, Colleagues!
Welcome, Colleagues!

2. Runtime polymorphism: method overriding
Dog says: Woof!
Cat says: Meow!
```

### ConstructorDemo

```text
Creating a student:
Person constructor: name = Ava
Student constructor: id = 101
```

`ConstructorDemo` shows that `super(name)` calls the parent (`Person`) constructor before the child (`Student`) constructor continues.
