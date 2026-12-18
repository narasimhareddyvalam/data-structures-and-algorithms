# Lab 6: Linked Bags

The same bag ADT as Lab 4, now built on a chain of linked nodes instead of an array: one ADT, two
very different implementations.

**Report:** [report.pdf](report.pdf), my full write-up for this lab with the approach, results and output screenshots.

## Problem 1: Linked bag extensions

[`problem1-linked-bag-extensions/`](problem1-linked-bag-extensions) · run `java BagExtensionsTest`

Four operations added to `LinkedBag`:

| Method | How it works |
|---|---|
| `equals` | Two bags are equal when every item appears the same number of times, in any order, so it compares frequencies rather than positions |
| `remove()` | Removes a random item without breaking the chain: walk to a random node, copy the first node's data into it, then drop the first node, in O(1) once the node is found |
| `duplicateAll` | Adds a second copy of every item: `[A, B, A]` becomes `[A, B, A, A, B, A]` |
| `removeDuplicates` | Keeps one of each item: `[A, A, B, B, C]` becomes `[A, B, C]` |

All 38 checks in the given test class pass, including empty bags, single items and a bag larger
than the array-based version could hold.

**I wrote:** the four methods in `LinkedBag.java`. **Given:** `BagInterface`, the rest of
`LinkedBag`, `BagExtensionsTest`.

## Problem 2: Counting bag

[`problem2-counting-bag/`](problem2-counting-bag) · run `java CountingBagTest`

A generic `CountingBag<T>` on linked nodes, for a shopper who wants to know how many items are
in the bag and how many of each. It implements `add`, both `remove`s, `getFrequencyOf`,
`contains`, `getCurrentSize`, `isEmpty`, and `countAndDisplay()`, which prints every distinct
item with its count and must leave the bag exactly as it was.

```
  Strawberry 13
  Pineapple 13
  Peach 12
  Pear 12
  Lime 1
  Dragon Fruit 3
  Blackberry 4
```

**I wrote:** `CountingBag.java`. **Given:** `CountingBagInterface`, `CountingBagTest`.

**Concepts:** singly linked lists, node traversal and safe removal, frequency counting, generics,
interfaces as contracts, encapsulation.
