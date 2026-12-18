# Lab 2: Classes and Inheritance

Object-oriented foundations in Java: modelling a real object as a class that guards its own state,
and extending a class so a child changes only the behaviour it needs to.

**Report:** [report.pdf](report.pdf), my full write-up for this lab with the approach, results and output screenshots.

## Problem 1: Motor boat

[`problem1-motor-boat/`](problem1-motor-boat) · run `java MotorBoatTest`

A `MotorBoat` class with a fuel tank, a maximum speed and a fuel efficiency. Travelling for a time at
a speed burns fuel with the given formula and adds distance. The class enforces the rules
itself: speed can't exceed the maximum, fuel can't exceed the tank, and the boat stops when
the fuel runs out partway through a trip, with the time and distance worked out for the fuel
that was left.

```
We are traveling for 2.0 hours with a speed of 45.
Should use all 1.975 remaining gallons.  The travel time will be 0.9753 and the distance is approximately 43.888 miles
Fuel left is 0.0 and we have gone 98.88888888888889
```

**I wrote:** `MotorBoat.java`. **Given:** `MotorBoatTest.java`.

## Problem 2: School kid

[`problem2-school-kid/`](problem2-school-kid) · run `java SchoolKidTest` and `java ExaggeratingKidTest`

A `SchoolKid` base class (name, age, teacher, greeting, with getters, setters and `toString()`)
and an `ExaggeratingKid` subclass that overrides two methods: `getAge()` adds 2 years, and
`getGreeting()` adds "I am the best." Everything else is inherited, and `super` calls reach the
parent's constructor and methods.

```
But ken should exaggerate his age by 2: 8
and should add to the greeting: Aloha I am the best.
```

**I wrote:** `SchoolKid.java`, `ExaggeratingKid.java`. **Given:** both test classes.

**Concepts:** classes, encapsulation, pre- and post-conditions, inheritance, method overriding, `super`.
