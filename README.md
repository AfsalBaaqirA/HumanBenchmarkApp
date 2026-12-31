# Human Benchmark App

A modern Java 21 Swing application for testing reaction speed, aiming accuracy, and short-term memory.

## Features

### Aim Trainer

- Presents 30 circular targets in the play area.
- Randomizes target position after each successful click.
- Counts missed clicks on the arena.
- Reports accuracy, missed clicks, average response time, and total elapsed time.

### Memory Match

- Supports 10 difficulty levels.
- Includes Easy and Hard word sets.
- Temporarily reveals every card for memorization.
- Hides the cards and requires matching pairs.
- Tracks mistakes and elapsed time.

## Architecture

The application uses separate packages for the entry point, games, UI, and result models:

```text
src/main/java/com/humanbenchmark/
  app/       Application entry point
  games/aim  Aim Trainer window and game state
  games/memory Memory Match window and game state
  model/     Immutable AimResult and MemoryResult records
  ui/        Main menu, Swing theme, reusable widgets, info windows

src/test/java/com/humanbenchmark/
  model/     JUnit tests for result data
```

SOLID-oriented choices include:

- single-responsibility game windows
- immutable result records
- a shared UI theme/factory
- separate navigation and game entry points
- package boundaries that reduce coupling

## Requirements

- Java 21 or newer
- Maven 3.9 or newer

## Build

```bash
mvn clean package
```

## Run

```bash
java -jar target/human-benchmark-app-2.0-SNAPSHOT.jar
```

## Test

```bash
mvn test
```

## Development

The project uses Maven as the build and dependency system. No external runtime libraries are required.

## Original Games

This project was originally maintained as a small Swing application in a monolithic Java file. It has been refactored into Java 21 packages with modern menus, cards, controls, result dialogs, and testable result models.
