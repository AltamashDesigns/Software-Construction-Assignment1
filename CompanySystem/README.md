# Company System (Factory Method Example)

This project demonstrates the Factory Method design principle in Java.

## Structure
- `Employee`: Interface defining the common behavior.
- Concrete employees: `Designer`, `Artist`, `Programmer`, `Tester`.
- `Company`: Abstract class that defines a template method `createSoftware()` and an abstract factory method `getEmployees()`.
- Concrete companies: `GameDevCompany`, `OutsourcingCompany`.
- `Main`: Runs the system demonstrating polymorphism and abstraction.

## Run
```bash
javac src/*.java
java src/Main
```
