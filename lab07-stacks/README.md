# Lab 7: Stacks

Using the stack, a last-in-first-out structure, to do real work: sorting with stacks alone, and
a stack that knows its minimum instantly.

**Report:** [report.pdf](report.pdf), my full write-up for this lab with the approach, results and output screenshots.

## Problem 1: Stack sort

[`problem1-stack-sort/`](problem1-stack-sort) · run `java StackSort`

Sort an array with no sorting library and no swapping, using only `push`, `pop`, `peek` and
`isEmpty` on two stacks. `lowerValues` holds the smaller values with the largest on top, and
`upperValues` holds the larger values with the smallest on top. Before each value goes in, values
move between the stacks until it fits between the two tops; at the end everything is moved into
one stack in order.

```
  State of the stacks is Stack[ 1 3 8 16 19 ]*Top*	Stack[ 97 85 72 28 21 ]*Top*
Sorted array is: < 1 3 8 16 19 21 28 72 85 97 >
```

**I wrote:** `doStackSort()` in `StackSort.java`. **Given:** `StackInterface`, `VectorStack`, and
`StackSort`'s `main` and helper methods.

## Problem 2: Min stack

[`problem2-min-stack/`](problem2-min-stack) · run `java FindMinInStack`

A stack with `push`, `pop` and `min`, all in O(1) time. `MyStackWithMin` extends
`java.util.Stack<Integer>` and keeps a second, internal stack of minimums: `push` also pushes onto
it when the new value is a new minimum, `pop` also pops it when the minimum leaves, and `min()`
just peeks at it. It trades a little extra memory for constant-time minimums, and handles an empty
stack without crashing.

```
State of the stack is Stack[5, 6, 1, 2, 4]*Top*	//Test case: push 1, 2, 1 + one pop + push 4
Min is 1

Edge case: testing empty stack
Stack is empty, nothing to pop
Stack is empty, there is no min value
```

**I wrote:** `MyStackWithMin`'s `push`, `pop` and `min`. **Given:** the class structure and
test cases in `FindMinInStack.java`.

**Concepts:** the stack ADT, LIFO, time complexity, space-time trade-offs, inheritance and
overriding, polymorphism.
