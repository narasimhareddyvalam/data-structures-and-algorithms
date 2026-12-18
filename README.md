# Data Structures and Algorithms Using Java

Data structures and algorithms using Java, built from their abstract data types (ADTs) up: bags on
arrays and on linked nodes, stacks, a stack that returns its minimum in O(1), dynamic programming
and recursion, along with the object-oriented design they rest on (interfaces, generics,
inheritance, encapsulation and polymorphism).

| Lab | Problem | What it covers |
|---|---|---|
| [Lab 2](lab02-classes-and-inheritance) | [1. Motor boat](lab02-classes-and-inheritance/problem1-motor-boat) | Modelling a real object as a class with validated state |
| | [2. School kid](lab02-classes-and-inheritance/problem2-school-kid) | Inheritance, overriding and `super` |
| [Lab 4](lab04-bags) | [1. Hydra](lab04-bags/problem1-hydra) | Simulating work with two bags through `BagInterface` |
| | [2. Course manager](lab04-bags/problem2-course-manager) | A resizable array-based bag of my own, from 5 slots up to 50 |
| [Lab 6](lab06-linked-bags) | [1. Linked bag extensions](lab06-linked-bags/problem1-linked-bag-extensions) | Equality, random removal, duplicating and de-duplicating a linked bag |
| | [2. Counting bag](lab06-linked-bags/problem2-counting-bag) | A generic linked bag that counts how often each item appears |
| [Lab 7](lab07-stacks) | [1. Stack sort](lab07-stacks/problem1-stack-sort) | Sorting an array with nothing but two stacks |
| | [2. Min stack](lab07-stacks/problem2-min-stack) | A stack with O(1) `push`, `pop` and `min` |
| [Lab 9](lab09-dynamic-programming-and-recursion) | [1. Tile arrangements](lab09-dynamic-programming-and-recursion/problem1-tile-arrangements) | Dynamic programming in O(n) |
| | [2. Linked list intersection](lab09-dynamic-programming-and-recursion/problem2-linked-list-intersection) | Finding where two linked lists meet, in O(m + n) |
| | [3. Table seating](lab09-dynamic-programming-and-recursion/problem3-table-seating) | Recursion and backtracking around a circular table |

## Structure

```
data-structures-and-algorithms/
├── lab02-classes-and-inheritance/
│   ├── README.md
│   ├── problem1-motor-boat/
│   └── problem2-school-kid/
├── lab04-bags/
│   ├── README.md
│   ├── problem1-hydra/
│   └── problem2-course-manager/
├── lab06-linked-bags/
│   ├── README.md
│   ├── problem1-linked-bag-extensions/
│   └── problem2-counting-bag/
├── lab07-stacks/
│   ├── README.md
│   ├── problem1-stack-sort/
│   └── problem2-min-stack/
└── lab09-dynamic-programming-and-recursion/
    ├── README.md
    ├── problem1-tile-arrangements/
    ├── problem2-linked-list-intersection/
    └── problem3-table-seating/
```

## Running a problem

Every problem folder compiles on its own with plain Java (any JDK 17 or later), with no build
tool or libraries. For example:

```bash
cd lab07-stacks/problem2-min-stack
javac *.java
java FindMinInStack
```

Each lab's README names the class to run for every problem.

Written for INFO 6205, Program Structures and Algorithms, at Northeastern University. Each
problem starts from the course's starter code (interfaces, test classes and `main` methods); the
lab READMEs say which parts I wrote.
