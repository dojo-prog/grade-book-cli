# Dojo Gradebook System

A Java-based Command Line Interface (CLI) application for managing student academic records, subjects, grades, and class performance reports.

## Overview

**Dojo Gradebook System** is a console-based application designed to help educational administrators and instructors manage student records and academic performance.

The application provides a structured interface for student registration, subject management, grade recording, and performance reporting. It follows object-oriented programming principles and uses a service-oriented structure to separate application responsibilities.

## Features

### Student Management

- Register new students with automatically generated student numbers.
- View all registered students.
- Search for students by student number.

### Subject Management

- Add subjects with names and optional descriptions.
- View all registered subjects.
- Search for subjects by subject code.

### Grade Management

- Record grades for students in specific subjects and grading periods.
- Update existing grade entries.
- View all grades associated with a particular student.

### Reports & Statistics

- Calculate individual student grade averages.
- View student rankings sorted by average grade.
- Generate class performance summaries, including:
  - Total number of students and grade entries.
  - Overall class average.
  - Highest and lowest grades.
  - Top 3 performing students.

## Technology Stack

| Technology      | Purpose                         |
| --------------- | ------------------------------- |
| Java 17         | Core programming language       |
| Apache Maven    | Build and dependency management |
| JUnit 5         | Unit testing                    |
| JDK Collections | In-memory data management       |

## Project Structure

```text
src/
├── main/
│   └── java/
│       └── com/dojo/
│           ├── application/
│           ├── model/
│           ├── service/
│           ├── dto/
│           ├── exception/
│           └── ...
└── test/
    └── java/
        └── com/dojo/
            ├── model/
            └── service/
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or higher.
- Apache Maven 3.6 or higher.

### Installation

Clone the repository:

```bash
git clone <repository-url>
```

Navigate to the project directory:

```bash
cd dojo-gradebook-cli
```

### Build the Project

```bash
mvn clean package
```

### Run the Application

Using Maven:

```bash
mvn exec:java
```

Alternatively, run the packaged JAR:

```bash
java -jar target/student-grade-management-system-cli-1.0-SNAPSHOT.jar
```

## Usage

Upon launching the application, the main menu provides the following options:

```text
========================================
             DOJO GRADEBOOK
========================================

1. Student Management
2. Subject Management
3. Grade Management
4. Reports & Statistics
5. Exit

========================================
Choose an option:
```

Each section provides additional menu options for managing records and viewing academic information.

Navigation is performed through numbered menu selections.

## Data Model

### Student

Represents a registered student.

- `studentNumber` – Automatically generated unique student identifier.
- `name` – Student's full name.
- `gradeEntries` – Collection of the student's grade records.

### Subject

Represents an academic subject.

- `code` – Automatically generated unique subject code.
- `name` – Subject name.
- `description` – Optional subject description.

### GradeEntry

Represents a student's grade in a particular subject and grading period.

- `student` – Associated student.
- `subject` – Associated subject.
- `gradingPeriod` – Academic grading period.
- `grade` – Recorded numerical grade.

## Generated Identifiers

### Student Numbers

Format:

```text
STU-{YEAR}-{5-DIGIT NUMBER}
```

Examples:

```text
STU-2026-00001
STU-2026-00002
STU-2026-00003
```

### Subject Codes

Format:

```text
SUB-{FIRST 3 LETTERS OF SUBJECT NAME}-{5-DIGIT NUMBER}
```

Examples:

```text
SUB-MAT-00001
SUB-PHY-00002
SUB-ENG-00003
```

## Testing

Unit tests are implemented using **JUnit 5** to verify model behavior, service operations, business rules, and grade calculations.

Run the test suite using:

```bash
mvn test
```

## License

This project is open source. Feel free to use, modify, and distribute it.
