# MineSweeper

Requires JDK 21. Maven downloads the JavaFX dependencies automatically; a separate JavaFX SDK is unnecessary. The existing Java files remain in `src/`.

## Run on Windows

From the project folder in PowerShell:

```powershell
.\mvnw.cmd compile
.\mvnw.cmd javafx:run
```

The first run needs an internet connection to download Maven and the dependencies. `JAVA_HOME` must point to JDK 21.

## IntelliJ IDEA

Open `pom.xml` as a Maven project, or right-click it in the existing project and select **Add as Maven Project**. Use the project's Java 21 SDK.

Run **MineSweeper (JavaFX)** from the run configuration menu, or run **Plugins > javafx > javafx:run** in the Maven tool window.

`MineSweeperApp` opens a basic 400 x 400 JavaFX window, ready for the game interface. `Main` still prints the board to the console.
