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

##3. Screenshots
Main output: docs/tests1...test4.png

Tests output: docs/testsPetriTest.png

4. Questions and a bug I fixed
Why no setters for species, energy, and generation; A microbe's species shouldn't change after it is created. Energy should only change when the microbe eats, lives a tick, or divides, otherwise someone could just set energy to 100 anytime and break the simulation. Generation also only increases when a microbe divides, so setting it manually doesn't make sense.

Why save before = count in tick(); When microbes divide during a tick, the new daughter microbes get added to the end of the array (at index before and higher). Saving before makes sure we only loop over the microbes that were already in the dish at the start of the tick, so newborn microbes wait until the next tick to act. Same logic in minecraft entity.

One bug I met and fixed: At first I wrote energy = energy + food inside eat(). When I tested passing a huge number like Integer.MAX_VALUE, int overflowed into a negative number instead of capping at 100. I fixed it by checking if (food >= 100 - energy) energy = 100; before adding.

5. AI use
claude as additional teacher who explain but never does readymade code 
