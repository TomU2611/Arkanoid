# Arkanoid

A Java desktop take on the classic brick-breaker game, built as a computer science
course project. Control the paddle, keep the balls in play, and clear the blocks
across four levels.

## Play on Windows

Download and run `Arkanoid.exe`.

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

```text
src/main/java/     Java source, grouped into package-matching directories
lib/               Bundled runtime library (biuoop)
tools/             Checkstyle tool JAR
config/            Checkstyle configuration and application manifest
build.xml          Ant build, run, check, and packaging tasks
```

`Ass6Game` is the application entry point. The game logic is separated into
packages for gameplay, game objects, mechanics, geometry, and interfaces.
