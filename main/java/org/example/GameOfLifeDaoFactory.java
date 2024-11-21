package org.example;

public class GameOfLifeDaoFactory {
    public static Dao<GameOfLifeBoard> createFileDao(String filename) {
    return new FileGameOfLifeBoardDao(filename);
    }
}
