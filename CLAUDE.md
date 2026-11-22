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
- RabbitMQ
- Awaitility
- AssertJ
- Jackson

## Project structure

```
docs/                                         # business requirements
src/test/resources/requirements/
├── functional/<domain>/                      # feature files per domain
└── technical/                                # technical requirements
src/test/java/pl/es8it/mas/autotests/
├── common/                                   # code shared by all domains
└── <domain>/                                 # steps, hooks, client, config, context of a domain
```

## Code style

- Write feature files in short, plain business language.
- Never put technical details or configurable values in feature files.
- Use one step sentence per meaning; one step does one thing.
- Do not write comments in code, except `// TODO:`.
- Do not concatenate strings with `+`.
- Do not hard-code values that a contract or configuration provides.
- Keep shared code in `common`, domain code in its domain package.
- Prefer the simplest solution that works.
- Never remove requirements (feature rows, technical properties) or dependencies without asking.

## Key commands

```bash
./gradlew build
```

## Workflow

Stop only where a step says so; otherwise continue automatically.

1. Update the requirements in `docs/`.
2. Propose commit; after approval, run steps 3–5 automatically.
3. Mirror each `docs/` domain as a one-word folder in `functional/`.
4. Add a feature file per user story; avoid near-duplicate steps.
5. Propose amending step 2 commit; after approval, ask to continue.
6. Ensure a Suite in `pl.es8it.mas.autotests` runs all features.
7. Stub steps with `PendingException("Pending implementation")`, otherwise `// TODO: Pending implementation`.
8. Ensure `./gradlew compileTestJava` passes.
9. Propose a commit message; after approval, ask to continue.
10. Implement the next UC from the feature files.
11. Propose commit; after approval, repeat 10 until all UCs done.
12. Add every repeating pattern to this file.

## Git

- Never commit without an approved commit message.
- Never push.

## Do not touch
