# mvn-fun Notes (A1-A14)

## 1) What is a Build Tool for?

1. Goal of the build process
- Convert source code into a runnable/distributable artifact (for Java: `.jar`).
- Make build outputs reproducible and consistent.

2. Start and end of build process
- Starts when source code and build definition (`pom.xml`) are available.
- Ends when tested, packaged artifacts are produced.

3. Typical build tasks
- Resolve dependencies.
- Compile sources and tests.
- Execute tests/checks.
- Package artifacts and optionally publish/deploy.

4. Why build automation?
- Reduces manual errors and repetitive work.
- Makes builds reproducible on every machine and CI server.
- Detects regressions early via automated test runs.

5. Other build tools
- Gradle
- Apache Ant
- Bazel

6. What is CI?
- Continuous Integration (CI) means frequent integration of changes into a shared branch.
- Every integration triggers automated build/test to detect integration errors quickly.

7. What are nightly builds?
- Scheduled builds (usually once per night) that run broader checks/reports.
- Useful to detect issues that may not appear in quick per-commit pipelines.

## 4) Maven Lifecycle Commands

- `mvn validate`: validates project structure and POM.
- `mvn compile`: compiles main sources into `target/classes`.
- `mvn test`: compiles tests and runs unit tests.
- `mvn package`: creates distributable artifact (e.g., JAR).
- `mvn verify`: runs checks after package (integration/verification steps).
- `mvn install`: installs artifact into local Maven repo.
- `mvn deploy`: publishes artifact to remote repository.
- `mvn clean`: removes previous build output (`target`).

## 13) Build Process + CI Summary

- Build process transforms source code into executable artifacts.
- In this project, typical flow is:
  - dependency resolution
  - `compile`
  - `test`
  - `package`
- CI repeats this process automatically on every push/merge request to keep the main branch buildable.
- Nightly jobs complement CI with scheduled full builds/reports.

