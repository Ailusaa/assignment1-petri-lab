# untitled
# Petri Lab: Grow Your First Colony

## 1. What the program does

This program simulates a small colony of microbes in a Petri dish. Microbes can eat, lose energy, divide and die. The Petri dish stores microbes in an array and controls each tick. The program also shows reports about the colony.

## 2. How to compile and run

Compile:

```bash
javac -d out src/*.java
```

Run Main:

```bash
java -cp out Main
```

Run tests:

```bash
java -cp out PetriTests
```

## 3. Screenshots

### Main output

Add a screenshot of the Main program output here.

### Test results
### Main output

![Main 1](docs/screenshots/main1.png)
![Main 2](docs/screenshots/main2.png)
![Main 3](docs/screenshots/main3.png)
![Main 4](docs/screenshots/main4.png)

### Test results

![Test results](docs/screenshots/testResults.png)

## 4. Questions

**Why is there no setter for species, energy and generation?**

Species should not change after creating a microbe. Energy changes only through eating, metabolism and division. Generation is set automatically when a microbe divides.

**Why does tick() save before?**

It saves the original number of microbes. New daughters should not live or divide during the same tick. They start working from the next tick.

**One bug and how I fixed it**

At first, I had a problem with the Main class configuration in IntelliJ. The program could not find the Main class. I fixed the run configuration and selected the correct Main class.

## 5. AI use

I used ChatGPT to understand the assignment, learn Java concepts, write and understand parts of the code, find errors and prepare the class diagram and README. I checked the program by running Main and PetriTests in IntelliJ IDEA.


## Project structure

- `Microbe.java` — represents one microbe.
- `PetriDish.java` — stores and manages microbes.
- `Main.java` — runs the simulation.
- `PetriTests.java` — checks the program.
- `docs/` — contains the UML diagram and screenshots.

## Technologies

- Java 17
- IntelliJ IDEA
- Object-Oriented Programming (OOP)
- GitHub
