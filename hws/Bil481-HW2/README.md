# Method Suggestion Engine

A basic method suggestion engine implemented in Java.

Given a Java source file and an input word, the program suggests the closest matching
public method names based on string similarity.

This project was implemented as part of **BIL 481 – Coding Assignment 2**.

---

## 🧠 Implementation Focus

This assignment required working with an existing and non-trivial codebase rather than
building everything from scratch.

The main challenge was to understand how the given structure worked, identify where the
required logic should be implemented, and decide which existing components should be
used and how.

The provided codebase was large enough that a trial-and-error approach was not practical.
A clear understanding of the execution flow and abstractions was necessary to implement
the solution correctly.

---

## 🛠 Core Logic

- Java source code is parsed using **ANTLR (Java 8 grammar)**
- Only **public method declarations** are collected
- **Levenshtein distance** is used to measure similarity
- A **TreeSet** is used to efficiently keep the closest K suggestions
- Logging is enabled for debugging and inspection

---

## ▶️ Running the Project

Compile and run using:

```bash
make
```

## Example Run
```bash
make run
```

## Output:
```
Suggestions are found:
getProperty: 2.0
getProperties: 4.0
clearProperty: 6.0
```

## Example Run (Larger Input)
```bash
make run2
```

## Output:
```
Suggestions are found:
toUpperCase: 4.0
compare: 5.0
isEmpty: 6.0
```
The numbers represent the distance between the input word and the suggested method name.
Only the requested number of suggestions is returned.

## 🧪 Logging
Logs are written to:
logs/debug.log
You can inspect them during execution with:
```bash
tail -f logs/debug.log
```

## 📝 Notes
- Only SuggestionEngine.java was modified, as required by the assignment
- The project follows course-defined constraints
- The focus is on code comprehension, correct abstraction usage, and algorithmic reasoning
