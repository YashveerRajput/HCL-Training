# Smart Hospital Appointment Management System

A small console application written in Core Java. It keeps records in memory, so appointments are cleared when the program exits.

## Requirements

- JDK 17 or newer
- No external libraries

## Compile and run

Open a terminal in this folder and run:

```text
javac *.java
java HospitalAppointmentApp
```

## Sample patient IDs

The brief supplies doctor records but does not give patient records. These sample patients are included so search and booking can be tried:

| ID | Name |
| --- | --- |
| 201 | Rahul |
| 202 | Ananya |
| 203 | Vikram |
| 204 | Meera |

You can change the sample records in `HospitalService.java`.

## Notes

- Appointment IDs start at 5001 each time the application starts.
- If no date is entered while booking, the appointment uses today's date. Enter time in 24-hour `HH:mm` format.
- A booked appointment cannot use the same doctor, date, and time as another booked appointment. Cancelled slots can be booked again.
- Module 3 revenue counts booked appointments only.
- The async report takes a snapshot of appointments, calculates statistics and revenue in separate tasks, and combines the results for display.
- Java features used include records, a sealed interface, `Optional`, switch expressions, `LocalDate`, `LocalTime`, lambdas, method references, streams, collectors, `Callable`, `Future`, `ExecutorService`, `CompletableFuture`, text blocks, and `var`-compatible Java syntax.
