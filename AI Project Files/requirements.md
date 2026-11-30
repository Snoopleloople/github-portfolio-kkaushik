AI Study Assistant Requirements
Project Information

Project Name: AI Study Assistant

Developer: Kartikay Kaushik

Course: COSC 4272 Senior Seminar

Project Type: AI-Assisted Educational Application

Language: C++

Project Overview

The AI Study Assistant is a console-based educational application designed to help students organize and review academic content.

The system allows users to:

Load study notes from a text file
Search notes by keyword
Generate study summaries
Create flashcards
Generate practice quiz questions

The application demonstrates software development skills and AI-inspired educational tools using standard C++.
Functional Requirements
FR-1 Load Notes
Description

The system shall load study notes from a text file.

Input
Plain Text
notes.txt
 
Output
Plain Text
Notes loaded successfully.
FR-2 Display Notes
Description

The system shall display all loaded notes.

Input

User selects:

Plain Text
1. View Notes
Output

Display all notes currently loaded into memory.

FR-3 Search Notes
Description

The system shall allow users to search for keywords.

Input
Plain Text
Keyword
Output

Matching notes containing the keyword.

FR-4 Generate Summary
Description

The system shall generate a simplified study summary from loaded notes.

Input

Loaded notes.

Output

Summary of key concepts.

Example:

Plain Text
Artificial Intelligence
Machine Learning
Large Language Models
FR-5 Create Flashcards
Description

The system shall generate flashcards from notes.

Input

Study notes.

Output
Plain Text
Question:
Explain Artificial Intelligence
 
Answer:
Artificial Intelligence is the simulation of...
FR-6 Generate Quiz
Description

The system shall generate practice quiz questions.

Input

Study notes.

Output
Plain Text
Question 1:
What can you explain about Machine Learning?
