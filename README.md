# Student Record Management System

A console-based Java application for managing student records, written for Programming 1 (Unit 3).

## Features

- Add a student (ID, name, age, grade)
- Update a student's name, age or grade (press Enter to keep the current value)
- View one student by ID, or enter `0` to view all
- Input validation and duplicate ID detection
- Automatic letter grade
- Holds up to 100 students

## Requirements

Java Development Kit (JDK) 8 or later.

## How to run

```bash
javac StudentManagement.java
java StudentManagement
```

## Menu

| Choice | Action |
|---|---|
| 1 | Add new student |
| 2 | Update student information |
| 3 | View student details |
| 4 | Exit |

## Grading scale

| Grade | Letter |
|---|---|
| 90 and above | A |
| 80 to below 90 | B |
| 70 to below 80 | C |
| 60 to below 70 | D |
| Below 60 | F |

## Design

The program uses a single class with static methods, and stores records in parallel static arrays.

## Limitations

Records are kept in memory only and are lost when the program exits.

## Author

Innocent Kileo ([@SWE-Kileo](https://github.com/SWE-Kileo))
