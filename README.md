# PawCare: Pet Clinic Manager

A Java Swing desktop program for a small pet clinic, built with the MVC pattern.
CS5003NI Data Structures and Specialist Programming, Coursework 1 (Milestone 1).

## Run it
Needs JDK 17 or newer.

* NetBeans: File > Open Project > choose this folder, then press F6.
* Terminal (inside this folder):
  `javac -d out src/pawcare/*.java src/pawcare/model/*.java src/pawcare/view/*.java src/pawcare/controller/*.java`
  then `java -cp out pawcare.Main`

Login: `admin` / `admin123`

## Structure
| Package | Job | Classes |
|---|---|---|
| `pawcare.model` | The data | `Visit`, `Pet`, `Category`, `ClinicData` |
| `pawcare.view` | The screens | `LoginFrame`, `MainFrame`, `Theme`, `PawLogo` |
| `pawcare.controller` | Connects the two | `ClinicController` |

## How one "Add visit" travels through MVC
1. `MainFrame` (view) reads the text fields when the button is clicked.
2. It passes them to `ClinicController.addVisit`.
3. The controller checks the input. If something is wrong it throws an exception,
   and the view shows the message.
4. If it is fine, the controller creates a `Visit` and adds it to the `ArrayList` in `ClinicData` (model).
5. The view asks the controller for the visits again and redraws the table.

## Milestone 1 scope
Login, list of visits and adding a visit. Data is held in memory, so it resets when the program closes.
