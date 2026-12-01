# Guided Climbs - AE2 starting point

## Introduction 

This is an implementation of the majority of the AE1 group project, though some functionality not required 
for AE2 has been omitted.

It is *not* perfect by any means, indeed certain bad design decisions have been made deliberately, so you
can improve upon it.

You **must** use this project as your starting point for AE2. Do **not** use your own group project
solution, or any other starting point. It is setup already as a Kotlin Multiplatform project, so you can
add Compose code to this without having to change any configuration files. You will, however, have to
alter the `main()` (inside `desktopApp`) to create a `Window` and render your `App`, as shown in the
notes. At the moment the `main()` simply launches a console app.

If it does not build or run on your system **please let me know as soon as possible and by the end of term (Dec 18th) at the absolute latest**, and 
ideally bring your laptop in. If there are problems it's likely to be due to version incompatibilities. 
Do **NOT** simply give up and start a new and unrelated project.

## Instructions


You should begin AE2 by performing an *analysis and design* as directed in the brief. Create a domain model,
use case diagrams, use case texts, sequence diagrams and finally a class diagram which **MUST** be derived
from your sequence diagrams.

Your diagrams *must* be added to the repo and you *must* make regular commits as you perform your analysis 
and design.

Then, and only then, begin coding. You will need to start with this initial code and adjust it so that it
matches your sequence and class diagrams.

You **must** make continuous Git commits as you code and push to GitHub.

You **must** also continuously work on the report, as implied in the brief. Add to the report every time
you add significant new analysis and design or coding content. Place the report in a separate Markdown
file, `REPORT.md`.


## General Kotlin Multiplatform project info (auto-generated)

This is a Kotlin Multiplatform project targeting Desktop (JVM).

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
    - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
    - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
      For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
      the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
      Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
      folder is the appropriate location.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and
options:

- Desktop app:
    - Hot reload: `./gradlew :desktopApp:hotRun --auto`
    - Standard run: `./gradlew :desktopApp:run`

### Running tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Desktop tests: `./gradlew :shared:jvmTest`

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
