# Transport System (Composition Example)

This project demonstrates **composition** in Java by separating functionality into distinct class hierarchies (Engines and Drivers).

## Structure
- `Engine`: Interface representing different engine types.
- `Driver`: Interface representing different driver types.
- `CombustionEngine` and `ElectricEngine`: Implement Engine.
- `Human` and `Robot`: Implement Driver.
- `Transport`: Combines an Engine and Driver to perform deliveries.

## Run
```bash
javac src/*.java
java src/Main
```
