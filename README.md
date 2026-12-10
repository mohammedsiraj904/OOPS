# Java OOPS Lab Programs

This repository contains Java lab programs covering object-oriented programming, packages, exception handling, strings, enumerations, generics, and Java collections.

## Programs

| Question | Folder | Topic / Concepts |
|---|---|---|
| 1 | `Q1_Student` | Student class, objects, accepting and displaying student details |
| 2 | `Q2_Book` | Constructors, method overloading, static members, object arguments and returning objects |
| 3(a) | `Q3a_EnergySource` | Abstract class, inheritance, method overriding and dynamic method dispatch |
| 3(b) | `Q3b_ParkingCharge` | Interfaces, inheritance, method overriding and runtime polymorphism |
| 4 | `Q4_Packages` | User-defined packages, importing classes and transaction reports |
| 5 | `Q5_RailwayReservation` | Exception handling, custom exceptions, multiple catch clauses and finally |
| 8 | `Q8_EmailOperations` | String operations and comparisons |
| 9 | `Q9_BusReservation_Synchronization` | Multithreading, race condition and synchronization in a bus reservation system |
| 10 | `Q10_Enumeration_Autoboxing` | Enumerations, wrapper classes, autoboxing and unboxing |
| 11 | `Q11_Generics_PatientRecord` | Generic classes and `BufferedReader` |
| 12(a) | `Q12a_BusRoute_LinkedList` | `LinkedList` operations for bus route management |
| 12(b) | `Q12b_Placement_ArrayList_HashMap` | `ArrayList`, `HashMap` and `Iterator` for placement registration |

## Folder Contents

Most question folders contain:
- `Main.java` — Java source code.
- `input.txt` — sample input, where applicable.
- `output.txt` — captured console output.
- `output.png` — screenshot-style image of the captured console output.

Question 4 uses separate package files (`transaction` and `reports`) along with its main application.

## Question 9

The Bus Reservation System synchronization program was implemented independently. Keep your existing Question 9 `.java` source file in `Q9_BusReservation_Synchronization/`. The program should demonstrate:
1. Multiple threads attempting to reserve the same seat.
2. The race condition when the booking operation is not synchronized.
3. Safe access to the shared seat resource when the booking operation is synchronized.

## Compile and Run

For a folder containing a single `Main.java` file, open a terminal in that folder and run:

```bash
javac Main.java
java Main
```

For Question 4, compile from inside the `Q4_Packages` folder:

```bash
javac transaction/Account.java reports/Report.java Main.java
java Main
```

## Notes

- Questions 6 and 7 are not included because their problem statements were not provided.
- Run interactive programs in a terminal and enter the requested input.
- Sample outputs are provided for reference; actual output can vary for interactive input and multithreaded execution.
