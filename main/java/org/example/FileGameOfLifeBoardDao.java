package org.example;

import java.io.*;

public class FileGameOfLifeBoardDao implements Dao<GameOfLifeBoard>, AutoCloseable {

    private String filename;

    public FileGameOfLifeBoardDao(String filename) {
        this.filename = filename;
    }


    @Override
    public GameOfLifeBoard read() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))){
            return (GameOfLifeBoard) ois.readObject();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void write(GameOfLifeBoard board) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(board);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public void close() throws Exception {
        System.out.println("Closing " + filename);
    }
}
