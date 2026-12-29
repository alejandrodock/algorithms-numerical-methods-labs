# Algorithms, Data Structures & Numerical Methods Engineering Labs

[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Languages: C++ · Java · Python · MATLAB](https://img.shields.io/badge/Languages-C%2B%2B%20%7C%20Java%20%7C%20Python%20%7C%20MATLAB-00599C.svg)]()
[![ECAD: KiCad](https://img.shields.io/badge/Hardware-KiCad%20PCB-314CB0.svg)](https://www.kicad.org/)

Foundational computer science, numerical analysis, and analog electronics coursework laboratories in **C++**, **Java**, **Python**, **MATLAB**, and **KiCad** *(completed during early B.Sc. Electronic Engineering semesters at UMSA)*.

---

## Executed Numerical Convergence Benchmark

Generated directly from the implemented root-finding (**Bisection** vs. **False Position / Regula Falsi**) and iterative linear solver (**Gauss–Seidel**) algorithms:

![Numerical Methods Convergence](docs/screenshots/numerical-methods-convergence.png)

---

## Repository Structure

| # | Module | Language / Tool | Key Topics |
|---|---|---|---|
| **01** | [`01-cpp-algorithms-and-data-structures/`](01-cpp-algorithms-and-data-structures/) | C++, Python | Matrices, determinants, **LU factorization**, oblique triangles, 2×2 linear systems, **pointers, linked lists, queues, binary trees**, recursion (Ackermann, Fibonacci, GCD, binary conversion), and OOP classes |
| **02** | [`02-java-oop-and-sorting/`](02-java-oop-and-sorting/) | Java (Swing / CLI) | Object-oriented modeling, quadratic solvers, vector & string sorting algorithms (selection/direct sort), K-th element search, and desktop form interfaces |
| **03** | [`03-numerical-methods-python/`](03-numerical-methods-python/) | Python | Root-finding (**Bisection**, **False Position**), linear solvers (**Gaussian Elimination**, **Gauss–Jordan**, **Gauss–Seidel**), interpolation, and numerical integration (**Gaussian Quadrature**) |
| **04** | [`04-numerical-methods-matlab/`](04-numerical-methods-matlab/) | MATLAB / Octave | Matrix methods and numerical engineering scripts |
| **05** | [`05-analog-electronics-kicad-pcb/`](05-analog-electronics-kicad-pcb/) | KiCad | Schematic and PCB layout for an undergraduate analog electronics lab project |
| **06** | [`data-structures-java/`](data-structures-java/) | Java (Swing / OOP) | Linear & circular **queues**, **stacks**, **singly / circular / doubly circular linked lists**, and **recursion** laboratories with GUI forms |

---

## Running Examples

```bash
# C++ LU factorization lab
g++ -std=c++17 "01-cpp-algorithms-and-data-structures/Codigos ETN307 Laboratorio/LAB3/factorizacion LU.cpp" -o lu_factorization
./lu_factorization

# Python numerical solver example
python 03-numerical-methods-python/Gauss_Seidel.py
```

---

## Author & License

Developed by **Ivan Alejandro Mendoza Mendoza** (`iamendoza@ieee.org`). Licensed under the [MIT License](LICENSE).
