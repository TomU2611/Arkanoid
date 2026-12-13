# Arkanoid

A Java desktop take on the classic brick-breaker game, built as a computer science
course project. Control the paddle, keep the balls in play, and clear the blocks
across four levels.

## Play on Windows

The Windows build is a portable app: it includes its own Java runtime, so Java
does not need to be installed on the computer that runs it.

1. Open the repository's **Actions** tab and select **Build Windows app**.
2. Open the latest successful run and download the `Arkanoid-Windows-x64`
   artifact.
3. Extract the downloaded ZIP, open the `Arkanoid` folder, and run
   `Arkanoid.exe`.

The app opens a level-selection dialog. Enter any combination of levels `1` to
`4` separated by spaces (for example, `1 2 3 4`).

## Controls

| Key | Action |
| --- | --- |
| Left / Right arrows or A / D | Move the paddle |
| P | Pause |
| Space | Continue past pause or end-of-game screen |

## Levels

| Number | Level |
| --- | --- |
| 1 | Direct Hit |
| 2 | Wide Easy |
| 3 | Green |
| 4 | Rows |

## Build from source

You need a JDK 21 or newer and [Apache Ant](https://ant.apache.org/). The
`biuoop-1.4.jar` game library is included in this repository.

```shell
ant run
```

Create a runnable JAR and its library folder:

```shell
ant jar
java -jar dist/Arkanoid.jar
```

On Windows, create the portable app folder, including `Arkanoid.exe` and a
bundled Java runtime:

```shell
ant package
```

The app image is written to `build/app-image/Arkanoid/`. It can be zipped and
shared as a folder; no installer is required. The GitHub Actions workflow builds
this app image on Windows and publishes it as a downloadable artifact.

## Project structure

- `Ass6Game.java` - application entry point and level selection
- Java source files in the repository root - gameplay, physics, geometry,
  levels, and shared interfaces organized by Java package
- `biuoop-1.4.jar` - bundled graphics and input library
