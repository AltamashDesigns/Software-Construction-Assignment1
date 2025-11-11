# Cloud Provider System (Interface Segregation Example)

This project demonstrates the Interface Segregation Principle in Java by splitting a large cloud provider interface into multiple smaller, more specific interfaces.

## Structure
- `CloudHostingProvider`: Handles server operations.
- `CDNProvider`: Handles CDN operations.
- `CloudStorageProvider`: Handles file storage and retrieval.
- `Amazon`: Implements all three interfaces.
- `Dropbox`: Implements only storage-related operations.

## Run
```bash
javac src/*.java
java src/Main
```
