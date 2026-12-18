# Lab 4: Bags

The bag ADT, an unordered collection that allows duplicates, used through its interface so the
calling code depends only on what a bag can do, not how it is built.

**Report:** [report.pdf](report.pdf), my full write-up for this lab with the approach, results and output screenshots.

## Problem 1: Hydra

[`problem1-hydra/`](problem1-hydra) · run `java Hydra` and enter the starting head size

Kill a hydra. Every head has a size; cutting a head of size *n* > 1 grows two heads of size
*n* − 1, and a head of size 1 just dies. The simulation keeps the heads in an `Integer` bag
and records one `"chop"` per cut in a `String` bag, both typed as `BagInterface`, and loops one
`simulationStep()` at a time until the head bag is empty. The number of chops is the answer:
2ⁿ − 1 for a starting head of size *n*.

```
The head bag is now Bag[ ]
The work bag is now Bag[ chop chop chop chop chop chop chop chop chop chop chop chop chop chop chop ]
The number of chops required is 15
```

The bag has a fixed capacity of 25, so every `add()` result is checked, and the run stops with
"Computation ended early with a bag overflow" when a hydra is too big. Input that isn't a number
falls back to 10.

**I wrote:** the simulation in `Hydra.java` (the main loop and `simulationStep()`). **Given:** `BagInterface`,
`ArrayBag`, `BagTest`.

## Problem 2: Course manager

[`problem2-course-manager/`](problem2-course-manager) · run `java CourseManagerTest`

A course roster built on my own resizable bag. `MyBagInterface<T>` defines the ADT and
`MyResizableBag<T>` implements it on a generic array that starts with 5 slots and doubles
(`Arrays.copyOf`) whenever it fills, up to a maximum of 50. `CourseManager` holds a
`MyBagInterface<Student>` and enrolls, unenrolls, looks up and clears students, and reports when
the course is full.

```
PASS: Number of students should be 50 after multiple enrollments
PASS: The course should now be full
```

All 34 checks pass.

**I wrote:** `MyBagInterface.java`, `MyResizableBag.java`, `CourseManager.java`.
**Given:** `Student.java`, `CourseManagerTest.java`.

**Concepts:** ADTs, interfaces, generics (and the `Object[]` cast for a generic array), dynamic
array resizing, abstraction, polymorphism.
