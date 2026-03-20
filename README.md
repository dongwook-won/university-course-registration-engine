# University Course Registration Engine

A production-grade, object-oriented CLI system for managing university course registration—student enrollment, section scheduling, tuition calculation, and graduation eligibility.

[![Java](https://img.shields.io/badge/Java-17+-ED8B00?logo=openjdk)](https://openjdk.org/)
[![Maven](https://img.shields.io/badge/Maven-3.8+-C71A36?logo=apache-maven)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

---

## Overview

This engine implements a full registration workflow with **polymorphic student types** (Resident, Non-Resident, Tri-State, International), a **custom generic `List<E>` ADT** with dynamic resizing, **selection sort** for ordered outputs, and domain-driven validation (prereqs, time conflicts, credit caps). Designed for clarity, extensibility, and adherence to OOP principles.

---

## Tech Stack

| Component       | Technology                          |
|----------------|-------------------------------------|
| Language       | Java 17+                            |
| Build          | Maven 3.8+                          |
| Testing        | JUnit 4, Hamcrest                   |
| Architecture   | OOP, polymorphism, custom ADTs      |

---

## Key Features

- **Polymorphic Student Model**: `Resident`, `NonResident`, `TriState`, `International` with type-specific tuition logic
- **Custom Generic List**: `List<E>` with `Comparable`-based sorting, iterator support
- **Section Scheduling**: Open/close sections, room/instructor conflict detection, capacity limits
- **Enrollment Rules**: Prerequisite checks, time-slot conflicts, credit caps (20 max, 12 min for international)
- **Tuition Calculation**: Per-student-type rates, scholarships (resident), study-abroad handling
- **Graduation Eligibility**: 120+ credits, ordered by major

---

## Quick Start

### Prerequisites

- **JDK 17+** (OpenJDK or Oracle)
- **Maven 3.8+** (optional; IntelliJ / Eclipse work without it)

### Run from Command Line

```bash
# Clone the repository
git clone https://github.com/your-username/university-course-registration-engine.git
cd university-course-registration-engine

# Build and run (Maven)
mvn compile exec:java

# Or compile and run manually
javac -d out -sourcepath src src/project2/RegistrationRunner.java src/project2/Frontend.java src/project2/*.java src/util/*.java
java -cp out project2.RegistrationRunner
```

**Note:** Run from the **project root** so `data/students.txt` is found.

### Load Sample Data

Use the `L` command to load students from `data/students.txt`:

```
L
```

---

## Command Reference

| Command | Description                          |
|---------|--------------------------------------|
| `L`     | Load students from `data/students.txt` |
| `AR`    | Add Resident                         |
| `AN`    | Add Non-Resident                     |
| `AT`    | Add Tri-State (NY/CT)                |
| `AI`    | Add International                    |
| `R`     | Remove student                       |
| `S`     | Set scholarship (resident)           |
| `O`     | Open section                         |
| `C`     | Close section                        |
| `E`     | Enroll student in section            |
| `D`     | Drop from section                    |
| `PS`    | Print student list                   |
| `PL`    | Print sections by classroom          |
| `PC`    | Print sections by course             |
| `PT`    | Print tuition dues                   |
| `PG`    | Print graduation-eligible students   |
| `Q`     | Quit                                 |

---

## Project Structure

```
├── src/
│   ├── project2/          # Domain & CLI
│   │   ├── RegistrationRunner.java
│   │   ├── Frontend.java
│   │   ├── Student.java, Resident.java, NonResident.java, TriState.java, International.java
│   │   ├── Profile.java, Major.java, Course.java, Instructor.java, Classroom.java
│   │   ├── Section.java, Schedule.java, StudentList.java
│   │   └── *_Test.java
│   └── util/
│       ├── List.java      # Custom generic list
│       ├── Sort.java      # Selection sort
│       ├── Date.java
│       └── DateTest.java
├── data/
│   └── students.txt       # Sample student data
├── test-commands.txt      # CLI test input
├── sample-output.txt      # Expected output for validation
├── pom.xml
└── README.md
```

---

## Results / Evaluation

- All commands validated against `test-commands.txt` → `sample-output.txt`
- Tuition calculations verified for Resident, Non-Resident, Tri-State, International
- Edge cases: invalid dates, duplicate enrollments, time conflicts, credit limits, major-only prerequisites

---

## Run Tests

```bash
mvn test
```

---

## Generate Javadoc

```bash
mvn javadoc:javadoc
# Output: target/site/apidocs/
```

---

## License

MIT License. See [LICENSE](LICENSE) for details.
