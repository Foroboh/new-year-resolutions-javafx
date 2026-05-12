# New-year-resolutions-javafx

## Overview
This JavaFX application helps manage a list of New Year’s resolutions. I created it for a CIS course assignment to practice using the MVC (Model-View-Controller) pattern, event handling, and JavaFX GUI design.

## Technologies Used
* Java
* JavaFX
* MVC architecture with separate model, views, and controller
* NetBeans IDE

## Main Features
* Display a list of current New Year’s resolutions
* Confirm or cancel individual resolutions
* Keep a history of all actions taken on each resolution
* Use separate windows for the main view and the history view

## Architecture
The application uses the MVC structure:
* Model: Stores the list of resolutions and tracks their status and history
* View: JavaFX windows for the main resolution list and the history window
* Controller: Handles all user actions, updates the model, and refreshes the views

The views do not communicate with each other directly. All updates go through the controller, as required by the course.

## How to Run
1. Open the project in NetBeans.
2. Ensure Java and JavaFX are configured in the IDE.
3. Build and run the main JavaFX application class.
4. Use the buttons in the main window to confirm or nullify resolutions and view the history.

## What I Learned
This project gave me practice with JavaFX layouts, event handling, and dividing responsibilities between the model, view, and controller. It also helped me get better at working with multiple windows and keeping the GUI responsive and consistent.
