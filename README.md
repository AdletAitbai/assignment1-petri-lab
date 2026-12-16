# Assignment 1: Petri Lab

## 1. Overview
This program simulates a colony of microbes living inside a Petri dish in Java. Each microbe has a name, species, energy, size, generation, and alive/dead status, and it can eat, spend energy, divide, or die. The `PetriDish` class stores microbes in a fixed-size array and moves time forward tick by tick. Validation rules in constructors and setters protect all fields so invalid inputs never crash the program.

## 2. How to Compile and Run
From the project root folder, run these commands in the terminal:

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
- `species` is `final` because a microbe cannot change its biological species after it is created.
- `energy` should only change through the simulation rules (`eat()`, `live()`, and `divide()`). If there were a `setEnergy()` method, external code could break encapsulation, revive a dead microbe, or bypass energy limits.
- `generation` starts at `1` and should only increase automatically when a daughter is created inside `divide()`.

**Why does `tick()` save `int before = count`, even though a daughter (energy <= 50) could not divide in its first tick anyway?**
Saving `before` freezes the number of microbes that existed at the start of the tick. It ensures that newly added daughters (placed at indexes from `before` onwards) are not processed by either `live()` or `divide()` in the same tick. Even if the division threshold or max energy rules change in the future, saving `before` prevents chain divisions inside a single tick.

**One bug I met and how I fixed it**
While writing `Microbe.java`, I accidentally pasted the class header `public class Microbe` and all fields a second time inside the already opened class, which caused duplicate field and compilation errors. I cleared the duplicate wrapper so there was only one class declaration and formatted the file properly.

## 5. AI Use
I used Gemini to understand the assignment specification step by step, review my Java classes (`Microbe`, `PetriDish`, `Main`, `PetriTests`) for validation edge cases like `Double.NaN` and `int` overflow, and generate the PlantUML syntax for the class diagram. AI code completion in IntelliJ IDEA was turned off. Prompts are saved in my chat history.