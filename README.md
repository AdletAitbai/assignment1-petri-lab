# Assignment 1: Petri Lab

## 1. Overview
This project is a Java simulation of microbes living in a Petri dish. A `Microbe` can eat, lose energy every tick, divide into a daughter microbe, or die. `PetriDish` stores microbes in a normal array and moves the simulation forward tick by tick.

## 2. How to Compile and Run
From the project root folder:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots and Class Diagram

### Class Diagram
![UML Class Diagram](docs/classes.png)

### Main Simulation Output
![Main Output](docs/screenshots/main-output.png)

### Tests Output
![Tests Output](docs/screenshots/tests-output.png)

## 4. Design Questions & Bug Fix

**Why are there no setters for `species`, `energy`, and `generation`?**
- `species` is `final` because a microbe does not change its species after creation.
- `energy` should only change through `eat()`, `live()`, and `divide()`. With a public setter, external code could break the limits or change energy of a dead microbe.
- `generation` starts at `1` and should only increase inside `divide()` when a daughter is created.

**Why does `tick()` save `int before = count`?**
Saving `before` makes sure the loops only run for microbes that were already in the dish when the tick started. New daughters are added to the end of the array, so they do not run `live()` or `divide()` on the same tick they were born, even if the division rules change later.

**One bug I met and how I fixed it**
When I was writing `Microbe.java`, I pasted `public class Microbe` and the fields a second time inside the file by mistake, which caused compile errors. I deleted the extra block and fixed the brackets.

## 5. AI Use
I used Gemini to understand the task step by step, check edge cases like `Double.NaN` and `Integer.MAX_VALUE`, and write the PlantUML text for the class diagram. IDE AI autocomplete was off. Prompts are saved in my chat history.