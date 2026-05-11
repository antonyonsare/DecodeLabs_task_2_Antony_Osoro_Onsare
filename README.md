# Student Grade Calculator

## DecodeLabs Java Internship – Project 2

A robust Java application that calculates total marks, average percentage, and letter grades for a student across multiple subjects.

## Features

- Takes marks for any number of subjects
- Validates input (0-100 range, non-numeric protection)
- Calculates total marks and average percentage
- Assigns letter grades (A, B, C, D, F) based on configurable thresholds
- Displays subject scores and pass/fail status
- Fully modular code with reusable methods


## How to Run

1. **Compile:**
   ```bash
   javac StudentGradeCalculator.java
   ```

2. **Run:**
   ```bash
   java StudentGradeCalculator
   ```

## Example Interaction

```
   STUDENT GRADE CALCULATOR
==================================================
Enter number of subjects: 4
Subject 1 marks (0-100): 85
Subject 2 marks (0-100): 92
Subject 3 marks (0-100): 78
Subject 4 marks (0-100): 89

==================================================
           RESULTS
==================================================
Subject 1:  85 marks
Subject 2:  92 marks
Subject 3:  78 marks
Subject 4:  89 marks
--------------------------------------------------
Total Marks: 344
Average Percentage: 86.00%
Grade: B
Status: PASS
==================================================
```