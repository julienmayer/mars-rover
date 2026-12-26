# Mars Rover Kata

A small educational Java command-line exercise that simulates rovers moving on a rectangular grid. This is a standalone programming exercise, not software from or affiliated with NASA.

## Features

- Multiple rovers, executed sequentially
- Cardinal directions and grid movement
- Boundary checks and validation of positions and commands
- Optional empty command sequences
- JUnit 5 tests for the core behavior and input errors

## Requirements

- Java 17 or later
- Maven 3.6.3 or later

## Build and run

```bash
mvn clean package
java -jar target/rover.jar input.txt
```

The first non-empty line contains the two positive, inclusive maximum grid coordinates. Each rover has an initial `x y direction` line and an optional command line containing only `L` (left), `R` (right) and `M` (move). Blank lines are ignored; a following rover position or end-of-file denotes an empty command sequence. Coordinates are integers, directions are uppercase `N`, `E`, `S` or `W`.

### Example

```text
5 5
1 2 N
LMLMLMLMM
3 3 E
MMRMMRMRRM
```

Expected output:

```text
1 3 N
5 1 E
```

## Test

```bash
mvn test
```

The suite covers rotations, movement, bounds, invalid input, multiple rovers and empty commands. CI runs Maven on Java 17.

## Project structure

- `src/main/java/com/example/rover/Rover.java`: parsing and simulation
- `src/test/java/com/example/rover/RoverTest.java`: JUnit 5 tests
- `input.txt`: example data
- `pom.xml`: build and dependency configuration

## Author

Julien Mayer (EPITA).

## License

[MIT](LICENSE).
