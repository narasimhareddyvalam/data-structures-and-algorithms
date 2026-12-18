# Lab 9: Dynamic Programming and Recursion

Three ways to avoid doing work twice or doing it blindly: building answers up from smaller ones,
walking two linked lists in step, and generating only the arrangements that can still be valid.

**Report:** [report.pdf](report.pdf), my full write-up for this lab with the approach, results and output screenshots.

## Problem 1: Tile arrangements

[`problem1-tile-arrangements/`](problem1-tile-arrangements) · run `java TileArrangements`

Count the ways to fill a row of *n* tiles with black and white when no two black tiles may touch.
A row of length *i* ends in either a white tile (any valid row of *i* − 1 before it) or a black
tile (which needs a white tile before it, so any valid row of *i* − 2), so
`arr[i] = arr[i-1] + arr[i-2]`, with `arr[0] = 1` and `arr[1] = 2`. Filling the table bottom-up
takes O(n) time; the answers grow like Fibonacci numbers, so they are stored as `long`.

```
The total number of valid tile arrangements for n = 5 is: 13
The total number of valid tile arrangements for n = 50 is: 32951280099
Time taken: 5 ms
```

**I wrote:** `countValidArrangements(int n)`. **Given:** `main` and its test values.

## Problem 2: Linked list intersection

[`problem2-linked-list-intersection/`](problem2-linked-list-intersection) · run `java FindIntersectionTest`

Find the node where two singly linked lists join. Intersection means the *same node object*, so
the comparison is by reference (`==`), not by value. Count both lengths, advance the longer
list's pointer by the difference, then walk both together until the pointers meet (or reach the
end, and return `null`). O(m + n) time, O(1) extra space, with null checks for empty lists.

```
Test case 3 passed for input - {1, 2, 3, 4, 5} & {1, 2, 3, 4, 5}
Test case 4 passed for input - {1, 2, 3, 4, 5} & {6, 7, 8, 9, 10}
Test case 5 passed for input - {1, 2, 3, 4, 5} & {}
```

All 5 test cases pass.

**I wrote:** `findNode(Node headA, Node headB)` in `FindIntersection.java`. **Given:** `Node.java`,
`FindIntersectionTest.java`.

## Problem 3: Table seating

[`problem3-table-seating/`](problem3-table-seating) · run `java TableSeating` and enter *n*

List every way to seat *n* people of two kinds, A and C, around a round table so that no two C's
sit next to each other. A recursive `generate()` builds each seating one seat at a time and only
tries C when the previous seat isn't C, so invalid seatings are never built. Because the table
is round, a finished seating is also rejected when the first and last seats are both C.

```
Please enter the value of n: 4
AAAA
AAAC
AACA
ACAA
ACAC
CAAA
CACA

Total number of arrangements is 7.
```

Zero or negative *n* gives 0 arrangements.

**I wrote:** `TableSeating.java`.

**Concepts:** dynamic programming, recurrences, overflow and choosing `long`, linked-list
traversal, reference vs. value equality, recursion, backtracking and pruning.
