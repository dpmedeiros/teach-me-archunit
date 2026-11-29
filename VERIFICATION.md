# Course verification

Instructor checks performed on November 24, 2026. These results validate supplied material; they do not establish learner completion.

## Java lab

Used Temurin JDK 21.0.13.1 and Maven 3.9.9 with ArchUnit 1.5.1, JUnit Jupiter 5.13.4, and Java release 17 compilation. A separate test-writing agent observed the supplied orientation test fail because no domain classes existed, before the implementation agent added the four fixture classes. The completed lab's `mvn clean test` passed: 1 test, 0 failures, 0 errors, 0 skipped.

The test imports compiled application classes and excludes tests. Java 17 execution itself was not tested; the JVM was Java 21. The lab does not start Spring. Initial SLF4J output about the absent provider means logging uses its no-operation implementation; it did not prevent the test running.

## Freezing behavior

Ten isolated tests used real Java classes compiled with release 17 and the same class name across successive fixture versions:

- Initial evaluation records debt; unchanged debt passes.
- A new forbidden field in the existing class fails without entering the baseline.
- Repairing debt removes its description; subsequent reintroduction fails.
- A missing store fails when creation is disabled. An unchanged rule passes with updates disabled, while an unrecorded repair fails with `StoreUpdateFailedException`.
- Moving only source lines passes. A changed rule description can create a new entry in an existing store when updates remain enabled, even with creation disabled.

All 10 passed. The temporary test source and reports are under `/tmp/archunit-course-validation`; they may be removed by system cleanup. The published 1.5.1 sources and official documentation were also inspected. The course keeps the learner's exercise implementations unwritten.

## Rust dependency policy

Used cargo-deny 0.22.1, Cargo/Rust 1.98.0, and regex 1.13.2 resolved from `regex@1`. The official Linux release binary's SHA-256 matched its release metadata. Tests ran in temporary projects under `/tmp`.

| Experiment | Observed result |
| --- | --- |
| Unused regular regex dependency; `cargo check` | Passed |
| Deny regex in `deny.toml`; `cargo deny check bans` | Exit 2 with `error[banned]` |
| Remove regex; rerun policy | Exit 0, `bans ok` |
| Re-add regex; rerun policy | Exit 2, banned again |
| App depends on permitted wrapper; wrapper depends on regex | Passed |
| Add a direct app-to-regex dependency | Failed with unmatched-wrapper and banned diagnostics |

cargo-modules, cargo-semver-checks, the independent ArchUnitRust crate, Pact, and Buf were researched in primary documentation but were not installed or exercised. Their hands-on lessons remain planned.

## Teaching review

An independent reviewer checked the initial scope and freeze explanations. Each ready lesson has a learner-authored policy exercise, expected pass/fail behavior, and a feedback loop. The second lesson uses a fresh service-to-web rule so the learner's first test remains intact. The shared stylesheet comes from the existing Rust course.

Checked all 36 local links across the six HTML documents and their local HTML anchors; all resolved. Opened lesson 1 in the browser and inspected its narrow-panel layout. The three references and remaining lessons share the same stylesheet; they were reviewed as text but not separately inspected at every viewport size.
