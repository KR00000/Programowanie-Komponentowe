package org.example;

import java.util.Random;

public class GameOfLifeBoard {

    private boolean [][] board;
    private GameOfLifeSimulator simulator;

    public GameOfLifeBoard(int n, int m){
        this.board = new boolean[n][m];
        this.simulator = new PlainGameOfLifeSimulator();
    }


    public boolean get(int x, int y){
        return board[x][y];
    }

    public void set(int x, int y, boolean value){
        board[x][y] = value;
    }

    public boolean[][] getBoard() {

        boolean[][] newBoard = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                newBoard[i][j] = board[i][j];
            }
        }
        return newBoard;
    }

    public void setBoard(boolean[][] board) {
        this.board = board;
    }

    public void generateBoard() {

        Random r = new Random();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = r.nextBoolean();
            }
        }

    }


    public int getRows() {
        return board.length;
    }

    // Zwraca liczbę kolumn w planszy
    public int getCols() {
        return (board.length > 0) ? board[0].length : 0;
    }


    // wyswietlanie poczatkowej tablicy
    public void printBoard(){
        generateBoard();
       for(int i = 0; i < board.length; i++){
           for(int j = 0; j < board[i].length; j++){
               System.out.printf("%-6s", board[i][j] ? 1 : 0);

           }
           System.out.println();
       }
    }


    public void doSimulationStep(){
        simulator.doStep(this);
        //newPrintBoard();
    }


  /*  // wyswietlanie nowej tablicy
    public void newPrintBoard(){

        for(int i = 0; i < getRows(); i++){
            for(int j = 0; j < getCols(); j++){
                System.out.printf("%-6s", this.board[i][j] ? 1 : 0);

            }
            System.out.println();
        }
    }*/

}


