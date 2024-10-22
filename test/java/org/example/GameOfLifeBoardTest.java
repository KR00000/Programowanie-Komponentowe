package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

class GameOfLifeBoardTest {



// testowanie czy generuja sie rozne tablice
   @Test
   void testGenerateBoard() {

       GameOfLifeBoard board = new GameOfLifeBoard(5, 5);


       board.generateBoard();
       boolean[][] board1 = board.getBoard();


       board.generateBoard();
       boolean[][] board2 = board.getBoard();


       assertFalse(Arrays.deepEquals(board1, board2));
   }


// Testowanie czy program poprawnie zamienia komórki
    @Test
    void testDoStep() {

        boolean[][] testBoard = {
                {true, true, false, true, false},
                {false, false, false, false, false},
                {false, true, false, false, false},
                {true, false, false, true, true},
                {true, true, false, true, true}
                };

        boolean[][] newTestBoard= {
                {false, true, false, true, false},
                {true, true, true, false, false},
                {true, false, false, false, true},
                {false, false, false, true, false},
                {false, false, false, false, false}
        };


        GameOfLifeBoard board = new GameOfLifeBoard(5, 5);
        board.setBoard(testBoard);

        board.doSimulationStep();

        boolean[][] newBoard = board.getBoard();

        for(int i = 0; i < testBoard.length; i++){
            for(int j = 0; j < testBoard[i].length; j++){
                assertEquals(newTestBoard[i][j], newBoard[i][j]);
            }
        }


    }



}