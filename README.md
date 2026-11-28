# Java OOP Lab Programs

This repository contains Java lab programs covering classes and objects, constructors, method overloading, static members, abstract classes, interfaces, runtime polymorphism, packages, exception handling, and string operations.

## Programs

| Question | Folder | Concepts |
|---|---|---|
| 1 | `Q1_Student` | Classes, objects, methods, arrays |
| 2 | `Q2_Book` | Constructors, static members, method overloading, object return |
| 3(a) | `Q3a_EnergySource` | Abstract class, inheritance, dynamic method dispatch |
| 3(b) | `Q3b_ParkingCharge` | Interface, inheritance, runtime polymorphism |
| 4 | `Q4_Packages` | User-defined packages and imports |
| 5 | `Q5_RailwayReservation` | Custom exceptions, multiple catch clauses, finally |
| 8 | `Q8_EmailOperations` | Java String methods |

Questions 6 and 7 did not include program statements in the supplied list, so folders/programs have not been invented for them.

## Requirements

- JDK 21 or later (JDK 17+ should also work)
- PowerShell, Command Prompt, or a terminal

## Compile and run

Open a terminal in the required question folder, then run:

```powershell
javac Main.java
java Main
```

For Question 4, open a terminal inside `Q4_Packages` and run:

```powershell
javac transaction/Account.java reports/Report.java Main.java
java Main
```

## Output evidence

Each question folder contains an `output.txt` transcript and an `output.png` image of a sample execution. The sample inputs are documented in the corresponding output transcript.
