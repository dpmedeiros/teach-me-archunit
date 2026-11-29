# Teach me ArchUnit

A progressive course for a Spring Boot developer introducing architecture checks into existing Java applications and preparing for Rust. Each lesson includes an exercise you implement yourself.

## Start here

Open [index.html](index.html) in a browser for the course home page, available lessons, references, and roadmap.

1. [Catch a forbidden Java dependency](lessons/0001-catch-a-forbidden-dependency.html): import compiled classes, read a rule, then write and challenge your own rule.
2. [Freeze existing violations](lessons/0002-freeze-existing-violations.html): record existing debt, reject new violations, and prevent a repaired violation from returning.
3. [Enforce a Rust dependency constraint](lessons/0003-enforce-a-rust-dependency-constraint.html): choose a complementary tool and write a crate-dependency policy.

Start with lesson 1. Lesson 2 is ready because freezing is your priority; lesson 3 is an optional migration track. Later lessons will be written as you complete exercises and identify what needs more practice. Available lessons are not recorded as completed learning.

## Run the Java lab

Use a JDK version 17 or later and Maven 3.9 or later. The project compiles for Java 17 and pins ArchUnit 1.5.1 and JUnit Jupiter 5.13.4.

```sh
cd "/home/dmedeiros/Documents/ChatGPT/Teach me ArchUnit/exercises/architecture-lab"
mvn test
```

The initial result should include one passing `OrientationTest`. The lab contains a small controller/service/repository arrangement with ordinary Java classes. ArchUnit reads their bytecode without a Spring context. See [setup](SETUP.md) for the temporary toolchain used to verify the course on this machine.

## Keep nearby

- [First rules and terminology](reference/archunit-first-steps.html).
- [Freezing and CI workflow](reference/freezing-workflow.html).
- [Java and Rust constraint tools](reference/java-rust-constraints.html).
- [Course direction and progress](NOTES.md), [mission](MISSION.md), and [primary sources](RESOURCES.md).

When you finish an exercise, return with your code and test output. We will review the rule's meaning and try a counterexample before adding a learning record.
