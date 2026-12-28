# mas-autotests

## What it is

Automated E2E tests for the MAS application.

## Tech stack

- Java
- Gradle
- Cucumber
- JUnit Platform
- PicoContainer
- REST Assured
- WireMock
- Awaitility
- AssertJ
- Jackson

## Project structure

```
src/test/resources/
└── features/                                 # feature files, one per user story
src/test/java/pl/es8it/mas/autotests/
├── common/                                   # code shared by all domains
└── <domain>/                                 # steps, hooks, client, config, context of a domain
```

## Code style

- Write feature files in short, plain business language, without technical details or configurable values.
- Use one step sentence per meaning; one step does one thing.
- Do not write code comments, except `// TODO:`.
- Do not concatenate strings with `+`.
- Do not hard-code values that a contract or configuration provides.
- Prefer the simplest solution that works.
- Never remove requirements (feature rows, technical properties) or dependencies without asking.

## Key commands

- Build and test: `./gradlew build`
- Compile only: `./gradlew compileTestJava`

## Workflow

Stop only where a step says so; otherwise continue automatically.

1. Ask for the requirement ID (e.g. `US-0001`).
2. Read it from `requirements/business-requirements.md`.
3. Add its feature file; avoid near-duplicate steps.
4. Propose a commit; after approval, ask to continue.
5. Ensure a Suite in `pl.es8it.mas.autotests` runs all features.
6. Stub steps with `PendingException("Pending implementation")`, otherwise `// TODO: Pending implementation`.
7. Ensure the code compiles.
8. Propose a commit; after approval, ask to continue.
9. Implement the next UC from the feature file.
10. Propose a commit; after approval, repeat from 9 until all UCs are done.
11. Add every repeating pattern to this file.

## Git

- Never commit without an approved commit message.
- Never push.

## Do not touch
