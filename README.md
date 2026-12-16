# assignment1-petri-lab
# Petri Lab

## 1. What the program does
This is a simple simulation of microbes living in a Petri dish. Each microbe has a name, species, energy, size, and generation, and every tick it spends energy to stay alive, eats food if we feed the dish, and divides into a new microbe when its energy reaches 80 or more. The Petri dish keeps all microbes in a fixed-size array, removes dead ones when needed, and prints stats like who has the most energy and the average energy of the colony.

## 2. How to compile and run
Open the terminal in the project folder and run:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
