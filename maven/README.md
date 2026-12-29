# Maven

https://www.youtube.com/watch?v=q6z_UCBM5Ek&t=28406s
@15:34:14
sample-app

What Maven does:

- Create the standard project folder structure
- Download and manage required dependencies/libraries automatically
- Execute unit test cases using testing frameworks like JUnit
- Compile the project's source code
- Package the project into depoyable formats such as JAR or WAR

## pom.xml File

The `pom.xml` file is like the `package.json` file for npm.

## New Maven Project

Create a new maven project using the following command (see [Maven in 5 Minutes](https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html)):

```bash
mvn archetype:generate -DgroupId=com.mycompany.app -DartifactId=my-app -DarchetypeArtifactId=maven-archetype-quickstart -DarchetypeVersion=1.5 -DinteractiveMode=false
```

Set the working directory to the newly created project folder:

```bash
cd my-app
```

The application can now be packaged by running:

```bash
mvn package
```

## Maven Terminologies

- Archetype: The pre-defined folder structure you want to use for your project. E.g. `maven-archetype-quickstart` -> Java standalone application; `maven-archetype-webapp` -> Java web application.
- Group ID: Organization or company name. Usually in reverse domain name convention, e.g. `com.google`.
- Artifact ID: Name of the project/module.
- Version: Version of the project. E.g. 0.0.1-SNAPSHOT (under development), 1.0-RELEASE (final version).
- Packaging Type: jar or war (for web applications), jar is default.
- Maven Dependencies: Libraries or external modules required for project development.
- Maven Goals: Used to perform specific steps in the Maven build lifecycle. E.g. clean, compile, test, package, deploy. Use:

```bash
mvn <goal>
```

- Maven Repositories: Storage locations where to find Maven dependencies (artifacts/libraries). E.g. central / remote / local repository.

### Maven Goals

- clean: Deletes the target directory to remove previously compiled files.
- compile: converts .java files into .class files. Generate target directory to store compiled .class files.
- test: compile + test (execute unit tests).
- package: compile + test + package (package project into jar/war file and store in target directory).
- clean package: clean + package
