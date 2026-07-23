# Crypta

**Crypta** is a Java console application for secure file encryption and decryption, supporting both **AES** (symmetric) and **RSA** (asymmetric) cryptographic algorithms. It combines a guided interactive menu with a full command-line interface (CLI), automatic key management, and persistent file storage — built around clean object-oriented design principles.

---

## Features

- 🔐 File encryption and decryption
- 🔑 AES symmetric encryption support
- 🔑 RSA asymmetric encryption support
- ⚙️ Automatic key generation and management
- 📁 File storage management (original, encrypted, and key files kept separate)
- 🖥️ Interactive menu system
- ⌨️ Command-line interface (CLI) for direct usage
- 💾 Persistent storage using file I/O
- ✅ Unit testing with JUnit

---

## Technologies

| Category | Details |
|---|---|
| Language | Java |
| Testing | JUnit |
| Data Structures | Java Collections Framework |
| Storage | File I/O, serialization |
| Design | Object-Oriented Programming (OOP) |
| Security | Cryptography concepts (AES, RSA) |

---

## Application Structure

The application organizes its data into three dedicated directories:

```
Crypta/
├── pool/         # Original, unencrypted files
├── encrypted/    # Encrypted output files
└── keys/         # Generated AES/RSA encryption keys
```

- **`pool/`** — files to be encrypted are placed here.
- **`encrypted/`** — output location for encrypted files.
- **`keys/`** — stores generated cryptographic keys, required for decryption.

---

## Usage

Crypta can be used either through its **interactive menu** or directly via its **command-line interface**.

### Interactive Menu

On startup, the application presents the following options:

```
1. Encrypt files
2. Decrypt files
3. File management
4. Documentation
5. Command line interface
6. Exit
```

### Command-Line Interface (CLI)

For faster, scriptable usage, Crypta also supports direct commands:

```bash
encrypt -alg aes -file "test.txt"
decrypt -alg rsa -file "secret.txt.rsa"
list -content encrypted
help
exit
```

---

## Encryption

Crypta supports two encryption approaches, each suited to different use cases:

### AES (Symmetric Encryption)

- Uses a single generated AES key.
- The **same key** is used for both encryption and decryption.
- Fast and efficient — well suited for encrypting files directly.

### RSA (Asymmetric Encryption)

- Uses a generated **public/private key pair**.
- The **public key** encrypts the file.
- The **private key** decrypts it.
- Provides stronger separation between encryption and decryption permissions.

### Key Management

- AES keys are generated automatically on first startup.
- RSA public/private key pairs are generated and stored automatically.
- All keys are stored inside the `keys/` directory.

> ⚠️ **Important:** If a key is lost, any files encrypted with it can no longer be decrypted. Keep the `keys/` directory safe.

---

## Project Architecture

Crypta is built using **object-oriented design principles**, with functionality split into modular, single-responsibility components covering:

- Encryption/decryption logic (AES and RSA handling)
- Key generation and management
- File storage and management (pool, encrypted, keys)
- Menu and CLI interaction layers

This separation keeps the codebase maintainable and makes it straightforward to extend with additional algorithms or features.

---

## Testing

The project includes a **JUnit test suite** covering the core functionality of the application, including encryption/decryption logic and file handling behavior.

Testing scope:
- Covers at least 3 core classes
- Includes at least 10 tested methods in total

---

## Example Workflow

A typical usage flow looks like this:

1. Place a file into the `pool/` directory.
2. Select an encryption algorithm (AES or RSA) via the menu or CLI.
3. Encrypt the file.
4. Find the resulting encrypted file inside `encrypted/`.
5. Decrypt it back using the matching key from `keys/`.

---

## Developer Notes

Crypta was developed as a university project at **Budapest University of Technology and Economics (BME)**, created to apply and practice:

- Object-oriented programming
- Java Collections Framework
- File handling and serialization
- Unit testing with JUnit

While originating as coursework, the project was built with production-style structure and practices in mind — clean separation of concerns, testable components, and both a user-friendly menu and a scriptable CLI.
