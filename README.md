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

## Data structures

Every structure below is used through an interface (an ADT), so the code that uses it depends
only on what it can do, not how it is built. *n* is the number of items.

| Data structure | How it is built | Operations and cost | Where |
|---|---|---|---|
| **Fixed-size array bag** (`ArrayBag<T>`) | Generic array with a fixed capacity of 25; removing an item moves the last item into its place | `add` and `remove()` O(1); `remove(item)`, `contains`, `getFrequencyOf` O(n); `add` returns `false` when full | Lab 4, problem 1 |
| **Resizable array bag** (`MyResizableBag<T>`) | Generic array (an `Object[]` cast to `T[]`) that starts with 5 slots and doubles with `Arrays.copyOf` (5 → 10 → 20 → 40 → 50) up to a cap of 50 | `add` amortized O(1), O(n) when it resizes; `contains`, `remove(item)` O(n), removal swaps in the last item so no shifting | Lab 4, problem 2 |
| **Linked bag** (`LinkedBag<T>`) | Singly linked chain of private `Node`s; new items go at the front | `add` O(1); `remove()` (random item) and `remove(item)` O(n) to find the node, then O(1) by copying the first node's data into it and dropping the first node; `getFrequencyOf` O(n) | Lab 6, problem 1 |
| **Counting bag** (`CountingBag<T>`) | Singly linked chain, generic | Same costs as the linked bag; `countAndDisplay()` O(n²), read-only | Lab 6, problem 2 |
| **Stack** (`VectorStack<T>`) | `java.util.Vector` behind `StackInterface` | `push`, `pop`, `peek`, `isEmpty` O(1) (`push` amortized) | Lab 7, problem 1 |
| **Min stack** (`MyStackWithMin`) | Extends `java.util.Stack<Integer>` and keeps a second, internal stack of the minimums so far | `push`, `pop`, `min` all O(1); up to O(n) extra space | Lab 7, problem 2 |
| **Singly linked list** (`Node`) | Nodes holding an `int` and a `next` reference, with three overloaded constructors | Walking the list O(n) | Lab 9, problem 2 |
| **Dynamic programming table** | `long[]` of size *n* + 1, `long` because the counts outgrow `int` by *n* = 50 | Filled bottom-up in O(n) | Lab 9, problem 1 |

## Algorithms

| Algorithm | Time | Extra space | How it works | Where |
|---|---|---|---|---|
| **Worklist simulation** (Hydra) | O(2ⁿ) steps for a head of size *n* | O(n) heads | Take a head out of the bag; record a chop; a head of size *k* > 1 puts two heads of size *k* − 1 back. Total chops = 2ⁿ − 1 | Lab 4, problem 1 |
| **Array doubling** | Amortized O(1) per add | O(n) | When the array is full, copy into one twice the size, capped at 50 | Lab 4, problem 2 |
| **Multiset equality** | O(n²) | O(1) | Same size, and every item has the same frequency in both bags, whatever the order | Lab 6, problem 1 |
| **Random removal without breaking the chain** | O(n) | O(1) | Walk to a random node, overwrite it with the first node's data, unlink the first node | Lab 6, problem 1 |
| **Duplicate all** | O(n) | O(n) | Copy the bag to an array, add each item again | Lab 6, problem 1 |
| **Remove duplicates in place** | O(n²) | O(1) | For each node, unlink every later node with equal data | Lab 6, problem 1 |
| **Frequency count** | O(n²) | O(1) | For each node, print it only if no earlier node holds the same item, with its count | Lab 6, problem 2 |
| **Two-stack sort** | O(n²) worst case | O(n) | Keep smaller values in one stack (largest on top) and larger values in the other (smallest on top); move values across until the new one fits between the tops, then pour everything into one stack | Lab 7, problem 1 |
| **O(1) minimum tracking** | O(1) per operation | O(n) | Push onto the min stack when a value is ≤ the current minimum; pop it when that value leaves | Lab 7, problem 2 |
| **Bottom-up dynamic programming** | O(n) | O(n) | `arr[i] = arr[i-1] + arr[i-2]` with `arr[0] = 1`, `arr[1] = 2`: a row ends in white (any row of *i* − 1) or in black after white (any row of *i* − 2). The counts are Fibonacci numbers | Lab 9, problem 1 |
| **Length-aligned two-pointer walk** | O(m + n) | O(1) | Count both lengths, move the longer list's pointer ahead by the difference, then step both until they reach the same node (`==`, by reference) | Lab 9, problem 2 |
| **Recursive backtracking with pruning** | Proportional to the number of valid seatings | O(n) recursion depth | Build a seating one seat at a time; only try C after a seat that isn't C, and reject a finished seating whose first and last seats are both C (the table is round) | Lab 9, problem 3 |

## Object-oriented design

- **Abstraction and interfaces as contracts:** `BagInterface`, `MyBagInterface`, `CountingBagInterface`
  and `StackInterface` say what a structure does; the classes decide how.
- **Encapsulation:** the arrays, `firstNode` and `numberOfEntries` are private and
  changed only through methods, with pre- and post-conditions on each.
- **Generics:** every bag and stack takes a type parameter `<T>`.
- **Inheritance and overriding:** `ExaggeratingKid extends SchoolKid`; `MyStackWithMin extends
  Stack<Integer>` and overrides `push` and `pop`, calling `super`.
- **Polymorphism:** code holds a `BagInterface<Integer>` or a `MyBagInterface<Student>` and works with
  any implementation behind it.
- **Reference vs. value equality:** `==` to find the shared node, `equals` to compare items.

## Structure

```
data-structures-and-algorithms/
├── lab02-classes-and-inheritance/
│   ├── README.md
│   ├── report.pdf
│   ├── problem1-motor-boat/
│   └── problem2-school-kid/
├── lab04-bags/
│   ├── README.md
│   ├── report.pdf
│   ├── problem1-hydra/
│   └── problem2-course-manager/
├── lab06-linked-bags/
│   ├── README.md
│   ├── report.pdf
│   ├── problem1-linked-bag-extensions/
│   └── problem2-counting-bag/
├── lab07-stacks/
│   ├── README.md
│   ├── report.pdf
│   ├── problem1-stack-sort/
│   └── problem2-min-stack/
└── lab09-dynamic-programming-and-recursion/
    ├── README.md
    ├── report.pdf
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
