# Breakout

A Java 17 Breakout (brick-breaker) game for Windows, with a Persian-language guide.

## Requirements

- Java 17 or newer (JDK 17+ if you want to build from source)

## Run

Double-click `Run.bat`, or:

```
java -jar Breakout.jar
```

## Build from source

Double-click `Build.bat`, or from a terminal with a JDK 17+ on `PATH`:

```
javac --release 17 -encoding UTF-8 -sourcepath src -d build/classes src\breakout\Main.java
jar --create --file Breakout.jar --main-class breakout.Main -C build/classes .
```

`Build.bat` produces a fresh `Breakout.jar` next to the script.

## Contents

| Path | Description |
| --- | --- |
| `Breakout.jar` | Ready-to-run game |
| `Run.bat` | Launches the game |
| `Build.bat` | Rebuilds `Breakout.jar` from `src/` |
| `Guide-FA.html` | Guide in Persian |
| `src/` | Java source (`controller`, `model`, `storage`, `view`) |
| `Breakout-Windows.zip` | Original distributable archive |

## Guide

Open `Guide-FA.html` in a browser for instructions, controls and troubleshooting.
