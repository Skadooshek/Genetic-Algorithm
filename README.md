# Genetic Algorithm – Java (Swing GUI)

##  Overview

This project is a configurable implementation of a **Genetic Algorithm (GA)** written in Java with a graphical user interface built using **Swing**.

The application allows users to experiment with different evolutionary strategies by adjusting parameters such as:

* population size
* number of generations
* mutation probability
* crossover probability
* selection, mutation, and crossover methods
* random seed

The algorithm operates on binary chromosomes and evaluates solutions based on a fitness function.

---

## Features

### Configurable Parameters

* Population size
* Number of generations
* Number of input values
* Mutation probability (slider)
* Crossover probability (slider)
* Random seed (optional control)

### Genetic Operators

* **Selection methods:**

  * Roulette
  * Tournament
  * Ranking

* **Crossover methods:**

  * One-point
  * Two-point
  * Uniform

* **Mutation methods:**

  * Bit flip
  * Random reset
  * Gene swap

### Results Display

* Initial average fitness
* Final average fitness
* Best initial fitness
* Best final fitness
* Number of generations
* Best chromosome (preview)

###  Data Handling

* Input data (`numbers.txt`) generated dynamically
* Supports reproducible or fully random runs

---

##  GUI Preview

The application provides a clean interface divided into:

* operator selection panels
* parameter configuration
* results section
* execution button

---

## Project Structure

```
.
├── Main.java
├── Initialization.java
├── Mutation.java
├── Crossover.java
├── Selection.java
├── SurvivorSelection.java
├── FitnessEvaluation.java
├── Individual.java
├── numbers.txt (generated automatically)
```

---

## How It Works

1. Generate random input data (`numbers.txt`)
2. Initialize population (binary chromosomes)
3. Evaluate fitness
4. Repeat for N generations:

   * Select parents
   * Apply crossover
   * Apply mutation
   * Evaluate offspring
   * Select survivors
5. Display final results

---

## Notes

* Using a fixed seed results in deterministic behavior
* Using a dynamic seed produces different results each run
* `numbers.txt` is regenerated on each execution (if enabled)

---

## Technologies

* Java
* Swing (GUI)
* Object-Oriented Programming

---

## Possible Improvements

* Add charts for fitness over generations
* Export results to file
* Multi-threaded execution
* More advanced selection strategies
* Real-time visualization



## License

This project is for educational purposes.