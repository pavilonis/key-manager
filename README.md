# Key Manager

## Windows installation

Install a standard 64-bit Java 25 runtime for Windows. JavaFX is supplied by the
application package; a Java runtime with JavaFX bundled is no longer required.

Create an application directory (for example, `C:\Users\<username>\key-manager`).
Place the [application JAR](https://github.com/pavilonis/key-manager/releases)
built for your platform and [app.properties](app.properties) in that directory.
Update the configuration with your local settings.

From a terminal in the application directory, run:

```powershell
java --enable-native-access=ALL-UNNAMED -jar key-manager-1.8.jar
```

The native-access option permits the JavaFX and serial-port libraries to load
their native code without Java 25's access warning.

For startup after login, create a shortcut to the command above with the
application directory as its working directory. Place it in the Windows startup
directory (open Start → Run and enter `shell:startup`).

## Development

Use JDK 25 and Maven 3.9 or newer. Confirm Maven is using Java 25:

```sh
mvn --version
mvn clean verify
```

Maven supplies JavaFX controls, media and Swing integration, including the native
libraries for the build platform. Build on Windows for a Windows deployment;
a JAR built for Linux or macOS will not contain the correct native libraries.

To start the application from the project directory containing `app.properties`:

```sh
mvn spring-boot:run
```

For direct IDE execution, use main class `lt.pavilonis.keymanager.Spring`,
JDK 25, VM option `--enable-native-access=ALL-UNNAMED`, and the project
directory as the working directory.

The desktop application requires a display, a configured REST service and the
serial scanner. Verify these on the actual deployment computer before replacing
an existing working installation.
