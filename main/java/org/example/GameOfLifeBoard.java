package org.example;

import java.util.Random;

public class GameOfLifeBoard {

    boolean [][] board;


    public GameOfLifeBoard(int n, int m){

        this.board = new boolean[n][m];
    }


    public boolean[][] getBoard() {
        return board;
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

    public boolean[][] copyBoard(boolean[][] board){

        boolean[][] newBoard = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                newBoard[i][j] = board[i][j];
            }
        }
        return newBoard;
    }


// kopiowanie tablicy oraz zamiana komórek w nowej tablicy
    public boolean[][] doStep(boolean[][] board){

        boolean[][] newBoard = copyBoard(board);

       for(int i = 0; i < board.length; i++){
           for(int j = 0; j < board[i].length; j++){
               int licznik = 0;

            // obliczanie komorek na podstawie reszty by sprawdzic komorki sasiadujace
               int up = (i - 1 + newBoard.length) % newBoard.length;
               int down = (i + 1) % newBoard.length;
               int left = (j - 1 + newBoard[i].length) % newBoard[i].length;
               int right = (j + 1) % newBoard[i].length;

               if (board[up][j])
                   licznik++;       // gora
               if (board[up][left])
                   licznik++;    // lewy-gorny
               if (board[up][right])
                   licznik++;   // prawy-gorny
               if (board[down][j])
                   licznik++;     // dol
               if (board[down][left])
                   licznik++;  // lewy-dolny
               if (board[down][right])
                   licznik++; // prawy-dolny
               if (board[i][left])
                   licznik++;     // lewo
               if (board[i][right])
                   licznik++;    // prawo

               if(licznik == 3) newBoard[i][j] = true;
               else if(licznik == 2 && board[i][j] != false)newBoard[i][j] = true;
               else newBoard[i][j] = false;

           }
       }
    return newBoard;
   }


    // wyswietlanie nowej tablicy
    public void newPrintBoard(boolean[][] newBoard){

        for(int i = 0; i < newBoard.length; i++){
            for(int j = 0; j < newBoard[i].length; j++){
                System.out.printf("%-6s", newBoard[i][j] ? 1 : 0);

            }
            System.out.println();
        }
    }

}


