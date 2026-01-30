#  Call Graph Generator

A Java-based call graph generator.

Given a Java source file, the program analyzes method declarations and method calls,
and produces a structured representation of **caller → callee relationships**.

This project was implemented as part of **BIL 481 – Coding Assignment 1**.

---

## 🧠 Implementation Focus

This assignment required working on top of a **large, generated codebase** produced by
ANTLR rather than writing a small standalone program.

The main challenge was to:

- Understand the structure of generated parser and listener classes
- Identify where method declarations and method calls appear in the parse tree
- Decide which listener events should be overridden
- Build a correct mental model before writing any code

Because of the size and complexity of the codebase, a trial-and-error approach was not
practical. A **systematic and well-reasoned approach** was required.

---

## 🛠 Core Logic

- Java source code is parsed using **ANTLR (Java 8 grammar)**
- The parse tree is traversed using a custom listener
- Active package and class context are tracked
- Method declarations and method calls are detected
- Caller → callee relationships are recorded

---

## ▶️ Running the Project

Compile the project:

    javac *.java

Run the analyzer on a Java file:

    cat input/test.java | java CallGraphListener

---

## 📸 Example Console Output

The following output shows how method calls are detected during parse tree traversal:

![image](https://user-images.githubusercontent.com/74079494/204899846-6a6ffed4-d4ae-44e6-b4bc-123848599971.png)

This trace displays:
- Active package and class
- Each method being analyzed
- Whether a method call is within the same class or across different classes
- The target method of each call

---

## 🖼 Graph Visualization

The collected relationships can be converted into a **directed graph** using Graphviz:

    cat input/test.java | java CallGraphListener | dot -Tpng -o output/test.png

This generates a visual call graph where:
- Nodes represent methods
- Directed edges represent caller → callee relationships

---

## 📝 Notes

- Only `CallGraphListener.java` was implemented, as required
- ANTLR-generated files were not modified
- The project follows course-defined constraints
- The focus is on **parse tree traversal, code comprehension, and relationship modeling**
