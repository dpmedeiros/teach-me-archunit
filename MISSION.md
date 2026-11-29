# Mission: enforce architecture during a Java-to-Rust migration

## Why
Use executable architecture rules in everyday Spring Boot work, introducing constraints into existing applications without requiring an immediate rewrite. Carry the same architectural intent into Rust while Java and Rust applications coexist.

## Success looks like
- Write ArchUnit rules, prove that they detect a forbidden dependency, and diagnose failures.
- Freeze reviewed existing violations, prevent new ones, and preserve progress as old violations are removed.
- Choose Rust tools for crate dependencies, module access, and public API compatibility, understanding their limits.
- Check Java/Rust service contracts separately from each application's internal dependencies.

## Constraints
- The learner works with Spring Boot daily and selected Maven on November 24, 2026.
- Follow the Rust teaching project's approach: short lessons, independent exercises, optional hints, and feedback from real checks.
- Include one or two exercises written from scratch in each lesson. Preserve learner code and withhold solutions until an attempt or request.
- Treat freezing as an early topic. Keep later lesson depth responsive to demonstrated understanding.

## Out of scope
No related topic has been explicitly excluded. The first lessons use a small local lab; they do not change workplace applications.
