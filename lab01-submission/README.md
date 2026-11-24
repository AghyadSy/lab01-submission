# Lab 01 — Invoice Refactoring

## Team: 1721141560

| Full Name | Student ID | Github | Role |
| :--- | :--- | :--- | :--- |
| Sedrat Al-Muntaha Nedal Fathallah | 1723240409 | [Sedrafthallah](https://github.com/Sedrafthallah) | Analysis + original version |
| Mohammad Aghyad Hosam Sabsaby | 1721141560 | [AghyadSy](https://github.com/AghyadSy) | Refactoring |
| Sedra khaled yassen | 1722164919 | [sedrayassen](https://github.com/sedrayassen) | UML + verification |
| Ahmad Hassan Al-Qalaih | 1722168362 | [AhmadKalleh](https://github.com/AhmadKalleh) | Review and testing |
| Dunya Ghassan Hamada | 1723240420 | [duniaHamada55](https://github.com/duniaHamada55) | Documentation |

---

## Running the Application

### Using Eclipse/IDE
- **Original version:** Run as **Java Application** on `s1.lab1.Main`.
- **Refactored version:** Run as **Java Application** on `s1.lab2.Main`.

### Using Command Line
```bash
# Compile the project
javac -encoding UTF-8 -d bin src/s1/lab1/*.java src/s1/lab2/*.java

# Run original version
java -cp bin s1.lab1.Main

# Run refactored version
java -cp bin s1.lab2.Main
```

---

## Task 1 — Original Version Analysis

The `s1.lab1.Invoice` class violated the **Single Responsibility Principle (SRP)** by combining multiple responsibilities:
- **Data Management:** Managing invoice numbers and items.
- **Calculations:** Applying discounts and taxes.
- **Formatting:** Generating text representation.
- **Storage:** Saving to database or files.
- **Communication:** Sending via Email or WhatsApp.

### Responsibilities and Reasons for Change

| Responsibility | Related Methods/Data | Reason for Change |
| :--- | :--- | :--- |
| **Invoice Data** | `number`, `customerEmail`, `items`, `addItem()` | Changes in the data model. |
| **Calculation** | `calculateTotal()` | Changes in discount/tax rules. |
| **Formatting** | `printInvoice()` | Changes in layout or presentation. |
| **Storage** | `saveToDatabase()`, `DATABASE`, `FILES` | Changes in storage medium or format. |
| **Email** | `sendEmail()` | Changes in email provider or template. |
| **WhatsApp** | `sendwhatsapp()` | Changes in messaging API. |

---

## Task 2 — LCOM1 Analysis

**LCOM1 (Lack of Cohesion in Methods)** measures how methods in a class relate to instance fields.
Formula: `LCOM1 = number of pairs of methods that share no instance fields`.

### Method Field Access

| Symbol | Method | Instance Fields Used |
| :--- | :--- | :--- |
| **A** | `addItem()` | `items` |
| **B** | `calculateTotal()` | `items` |
| **C** | `printInvoice()` | `number`, `items` |
| **D** | `saveToDatabase()` | `number`, `customerEmail` |
| **E** | `sendEmail()` | `number`, `customerEmail` |
| **F** | `sendwhatsapp()` | `number` |

### Pairwise Comparison

| Pair | Shared Field? | Result |
| :--- | :--- | :--- |
| A-B | Yes (`items`) | 0 |
| A-C | Yes (`items`) | 0 |
| A-D | No | +1 |
| A-E | No | +1 |
| A-F | No | +1 |
| B-C | Yes (`items`) | 0 |
| B-D | No | +1 |
| B-E | No | +1 |
| B-F | No | +1 |
| C-D | Yes (`number`) | 0 |
| C-E | Yes (`number`) | 0 |
| C-F | Yes (`number`) | 0 |
| D-E | Yes (`number`, `customerEmail`) | 0 |
| D-F | Yes (`number`) | 0 |
| E-F | Yes (`number`) | 0 |

**Original LCOM1 = 6** (indicating low cohesion).

---

## Task 3 & 4 — Refactoring Design

### New Architecture
The responsibilities were decoupled into specialized classes:

| Class/Interface | Responsibility | LCOM1 |
| :--- | :--- | :--- |
| `Invoice` | Core data & items management | 0 |
| `InvoiceItem` | Line-item data structure | 0 |
| `InvoiceCalculator` | Business logic (Tax/Discount) | N/A |
| `InvoiceFormatter` | Presentation logic | 0 |
| `InvoiceStorage` | Storage abstraction (Interface) | N/A |
| `InvoiceSender` | Communication abstraction (Interface) | N/A |
| `InvoiceService` | Orchestrator (Dependency Injection) | 0 |

---

## Task 5 — Composition Root

The `src/s1/lab2/Main.java` acts as the **Composition Root**, where all dependencies are instantiated and injected:
- `DatabaseInvoiceStorage` / `FileInvoiceStorage`
- `EmailInvoiceSender` / `WhatsappInvoiceSender`
- `InvoiceService`

---

## Verification & Results

### Test Cases
- **Case 1:** 2 Books @ 100 each → Total: **230.00** (15% tax applied).
- **Case 2:** 1 Laptop @ 1200 → Total: **1311.00** (5% discount + 15% tax).

### Evidence
- **UML Diagrams:** [Before](docs/uml-before.png) | [After](docs/uml-after.png)
- **Execution Logs:** [Verification PDF](docs/verification.pdf)

---

## Project Structure

```text
se3-lab01-invoice-team1721141560/
├── docs/                # Diagrams and verification documents
├── src/s1/
│   ├── lab1/           # Original version (Monolithic)
│   └── lab2/           # Refactored version (Clean Code)
├── .gitignore
└── README.md
```
