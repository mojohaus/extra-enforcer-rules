# Agent guide for extra-enforcer-rules

## Layout

- One jar module with Maven Enforcer rules in `org.codehaus.mojo.extraenforcer`: `dependencies`
  (`BanDuplicateClasses`, `BanCircularDependencies`, `EnforceManagedDepsRule`,
  `EarModuleClasspath`), `encoding` (`RequireEncoding`) and `model` (the `Require*` rules for
  roles, project URL and diverging properties). `sisu-maven-plugin` generates the component index,
  so a new rule needs the Sisu `@Named` annotation like the existing ones.
- It is not a Maven plugin, so there is no plugin descriptor. The plugin report is disabled in the
  POM, and the rules are documented in the Markdown pages in `src/site/markdown`.
- The enforcer version the rules build and test against is the `maven-enforcer-plugin.version`
  property. The build bans `org.apache.maven.enforcer:enforcer-rules` (MOJO-1949): depend on
  `enforcer-api` only.

## Build gates

- Main code must use the Java 8 API: mojo-parent sets `maven.compiler.release` to 8.
- On JDK 17+, `process-sources` formats Java (palantir-java-format) and Markdown locally and checks them when `CI` is set. Run `mvn spotless:apply` after Markdown edits.
- The rules compile against the Maven 3.9.x release in `mavenVersion`; building the project needs
  the Maven version in `minimalMavenBuildVersion`. There is no `<prerequisites>` element, because
  the artifact is not a plugin.
- `.github/workflows/maven.yml` calls the MojoHaus `maven-verify.yml` workflow in `mojohaus/.github`.
  Branches in this repository build under the push event.

## Unit tests

For rule changes, include one project the rule should reject and one it should accept. Assert the
reported violation on the rejected project.

- Unit tests use JUnit 5 and Mockito. The rules are tested directly, with `ArtifactBuilder` and
  `ClassFileHelper` in `dependencies` for building artifacts and class files, and the files in
  `src/test/resources` for the encoding rule.
- Prefer a unit test. Add an integration test only for what needs a real Maven build: the rule
  configuration read from a POM, resolved dependencies, or multi-module reactors.

## Integration tests

- They live in `src/it`, one directory per test, and run the goal `enforcer:enforce` (set in the
  invoker configuration) through the `run-its` profile. A mock repository (`mrm-maven-plugin`)
  serves `src/it-repo` to them through `src/it/settings.xml`; the invoker plugin installs the rules
  into `target/local-repo`, and `addTestClassPath` makes the test classes available to the
  `verify.groovy` scripts, such as `BanDuplicateClassesLogParser`.
- Run a subset:

  ```shell
  mvn -B -P run-its verify -Dinvoker.test=require-encoding-utf8,require-project-url-present
  ```
- Keep fixtures independent. Invoker runs one test per core (`invoker.parallelThreads` 1C).
- The forked builds get `JAVA_TOOL_OPTIONS=-XX:TieredStopAtLevel=1 -XX:+UseSerialGC`, so every JVM
  prints a `Picked up JAVA_TOOL_OPTIONS` line on stderr.
- Write `verify.groovy` as `assert` statements. Invoker fails a script whose last expression is
  anything other than `true` or `null`, so a trailing `list.each { }` fails the test; use a `for`
  loop.

## Dependencies

- Dependabot excludes `src/it`, `src/it-repo` and `src/test/resources` from version updates
  (`exclude-paths`), so the fixtures keep their old versions on purpose. Security updates can still
  propose them; close those pull requests.
- Deliberate pins in `.github/dependabot.yml`: every `org.apache.maven` artifact is ignored, so
  Maven and Enforcer versions change by hand through `mavenVersion` and
  `maven-enforcer-plugin.version`; Mockito stays below 5 because it needs Java 11 and the build
  still runs on JDK 8.

## Documentation updates

Update affected docs in the same PR for user or contributor changes. Internal refactors need no docs.

- A new rule or parameter, or a changed default: its page in `src/site/markdown` (one
  `<ruleName>.md` per rule), and the rule list in `src/site/markdown/index.md`. The Javadoc of a
  rule is not published, so the page is the user guide.
- Update the menu in `src/site/site.xml` when pages change. Preserve published URLs.
- The site pages are plain Markdown, not Velocity templates. The first plugin declaration
  on `usage.md` writes the versions as `<version><!-- latest release --></version>`, and the
  other examples leave the version out, so they never go stale.
- Keep requirements, build and release steps in `README.md`.
- Record new conventions, gates and fixtures here.

Check the result with `mvn site` and open `target/site/index.html`.

## Pull requests

- Squash or rebase only. Release Drafter uses PR titles and labels, so describe the change for users.

