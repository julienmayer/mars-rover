package com.example.rover;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Simulates the navigation of robotic rovers on a rectangular plateau.
 */
public class Rover {

    enum Direction {
        N, E, S, W;

        public Direction turnLeft() {
            return values()[(this.ordinal() + 3) % 4];
        }

        public Direction turnRight() {
            return values()[(this.ordinal() + 1) % 4];
        }
    }

    static class Position {
        int x, y;
        Direction dir;

        Position(int x, int y, Direction dir) {
            this.x = x;
            this.y = y;
            this.dir = dir;
        }

        void move() {
            switch (dir) {
                case N -> y++;
                case E -> x++;
                case S -> y--;
                case W -> x--;
            }
        }

        @Override
        public String toString() {
            return x + " " + y + " " + dir;
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java -jar rover.jar input.txt");
            return;
        }

        try {
            List<String> outputs = executeFromFile(args[0]);
            outputs.forEach(System.out::println);
        } catch (Exception e) {
            System.err.println("Erreur : " + e.getMessage());
        }
    }

    public static List<String> executeFromFile(String filename) throws IOException {
        List<String> allLines;

        // Lire toutes les lignes et fermer le fichier immédiatement
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            allLines = reader.lines()
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .toList();
        }

        if (allLines.isEmpty()) {
            throw new IllegalArgumentException("Fichier vide ou mal formaté");
        }

        // Lecture des dimensions du plateau
        String[] plateauDims = allLines.get(0).split("\\s+");
        if (plateauDims.length != 2) {
            throw new IllegalArgumentException("Dimensions du plateau incorrectes");
        }

        int maxX = Integer.parseInt(plateauDims[0]);
        int maxY = Integer.parseInt(plateauDims[1]);

        if (maxX <= 0 || maxY <= 0) {
            throw new IllegalArgumentException("Les dimensions du plateau doivent être strictement positives");
        }

        List<String> results = new ArrayList<>();

        // Une ligne de position peut suivre un rover sans commandes.
        // On ne consomme donc la ligne suivante que si elle n'est pas une position.
        int i = 1;
        while (i < allLines.size()) {
            String positionLine = allLines.get(i++);
            String commandsLine = "";
            if (i < allLines.size() && !isPositionLine(allLines.get(i))) {
                commandsLine = allLines.get(i++);
            }

            Position pos = parseInitialPosition(positionLine);
            validateStartPosition(pos, maxX, maxY);
            executeCommands(pos, commandsLine, maxX, maxY);
            results.add(pos.toString());
        }

        return results;
    }

    private static boolean isPositionLine(String line) {
        return line.matches("[+-]?\\d+\\s+[+-]?\\d+\\s+\\S+");
    }

    private static Position parseInitialPosition(String line) {
        String[] parts = line.trim().split("\\s+");
        if (parts.length != 3)
            throw new IllegalArgumentException("Position initiale mal formatée : " + line);

        int x = Integer.parseInt(parts[0]);
        int y = Integer.parseInt(parts[1]);
        Direction dir = Direction.valueOf(parts[2]);
        return new Position(x, y, dir);
    }

    private static void validateStartPosition(Position pos, int maxX, int maxY) {
        if (pos.x < 0 || pos.y < 0 || pos.x > maxX || pos.y > maxY) {
            throw new IllegalArgumentException("Position initiale hors du plateau : " + pos);
        }
    }

    private static void executeCommands(Position pos, String commands, int maxX, int maxY) {
        for (char command : commands.toCharArray()) {
            switch (command) {
                case 'L' -> pos.dir = pos.dir.turnLeft();
                case 'R' -> pos.dir = pos.dir.turnRight();
                case 'M' -> {
                    pos.move();
                    if (pos.x < 0 || pos.y < 0 || pos.x > maxX || pos.y > maxY) {
                        throw new IllegalArgumentException("Rover sorti du plateau : " + pos);
                    }
                }
                default -> throw new IllegalArgumentException("Invalid command: " + command);
            }
        }
    }
}
