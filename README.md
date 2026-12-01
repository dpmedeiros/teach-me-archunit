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

## Add a lesson

Open your local clone in Codex with the Matt Pocock Skills plugin enabled. Type `$` in the chat composer and select `mattpocock-skills:teach`. [Install the plugin](https://github.com/mattpocock/skills#1-get-the-skills) · [Read the teach skill](https://github.com/mattpocock/skills/blob/main/skills/productivity/teach/SKILL.md)

> Continue the ArchUnit course with a short lesson in the Java lab. Give me a rule to write and show me how to introduce a forbidden dependency to check that the rule catches it.

Ask the agent to read `MISSION.md` for the course goals and pick a primary reading from `RESOURCES.md`. Have it follow the existing lessons, reuse `assets/course.css`, and save the next numbered HTML lesson under `lessons/`. Link the new lesson from `index.html` and open the link in your browser.

Your progress stays local in `learning-records/`. In a fresh clone, tell the agent what you've already practiced so it can choose where to start.
