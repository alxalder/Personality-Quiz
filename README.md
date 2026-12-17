# Personality-Quiz

Project Overview

The Personality Quiz Application is a Java-based program that predicts whether a user leans toward introversion or extroversion based on their answers to five personality questions.

The application provides a simple graphical user interface (GUI) where users can select between two answer choices for each question. At the end of the quiz, the program calculates the scores and displays a personality result.

This project was developed for INFO C 211 – Programming II.

Features

Five personality questions.

Two answer choices for each question.

Interactive graphical user interface built with Java Swing.

Automatic scoring system.

Three possible results:

Introvert

Extrovert

Balanced Personality

Option to restart the quiz and take it again.

Technologies Used

Java: Main programming language.

Java Swing: Used to create the graphical user interface.

ArrayList: Stores the quiz questions.

NetBeans IDE: Development environment.

Maven: Project build and execution management.

Project Structure

The application consists of two Java classes:

1. QuizQuestion.java

Represents an individual quiz question. It stores the question and its two answer choices. It also includes a constructor and getter methods to access the information.

2. PersonalityQuiz.java

Contains the main application logic. It creates the questions, displays the graphical interface, records the user's answers, calculates the scores, and displays the final result.

How the Application Works

The user opens the application.

The program displays the first personality question.

The user selects one of the two available answers.

Selecting Answer A adds one point to the introvert score.

Selecting Answer B adds one point to the extrovert score.

After answering all five questions, the application compares the scores.

The program displays the corresponding personality result.

Scoring System

Result

Condition

Introvert

Introvert score is higher

Extrovert

Extrovert score is higher

Balanced Personality

Both scores are equal

How to Run the Project

Open the project in Apache NetBeans.

Make sure both Java files are located in the com.mycompany.personalityquiz package.

Open PersonalityQuiz.java.

Run the file or run the project.

The personality quiz window will appear.

Project Purpose

The purpose of this project is to apply Java programming concepts learned in INFO C 211, including object-oriented programming, classes, objects, constructors, methods, encapsulation, conditional statements, event handling, and ArrayLists.

Note: This quiz is intended for educational and entertainment purposes. It is not a scientifically validated psychological assessment.
