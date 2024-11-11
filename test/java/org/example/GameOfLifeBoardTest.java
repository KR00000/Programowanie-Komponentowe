package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;

import java.io.PrintStream;
import java.util.Arrays;

class GameOfLifeBoardTest {


    //tstowanie gettera
    @Test
    void tesGetBoard() {
        GameOfLifeBoard board = new GameOfLifeBoard(5, 5);

        board.generateBoard();
        GameOfLifeCell[][] tempBoard = board.getBoard();

     for (int i = 0; i < tempBoard.length; i++) {
         for (int j = 0; j < tempBoard[i].length; j++) {
             assertEquals(board.getBoard()[i][j].getCellValue(), tempBoard[i][j].getCellValue());
         }
     }

    }


    //tstowanie settera
    @Test
    void tesSetBoard() {
        GameOfLifeBoard board = new GameOfLifeBoard(4, 4);



        GameOfLifeCell[][] newBoard = {
                {new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true)},
                {new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(true), new GameOfLifeCell(false)},
                {new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(false)},
                {new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true)},
        };

        board.setBoard(newBoard);

        GameOfLifeCell[][] tempBoard = board.getBoard();
        for (int i = 0; i < tempBoard.length; i++) {
            for (int j = 0; j < tempBoard[i].length; j++) {
                assertEquals(newBoard[i][j].getCellValue(), tempBoard[i][j].getCellValue());
            }
        }

    }
// testowanie czy plansza jest wyswietlana poprawnie
@Test
void testPrintBoard(){
    GameOfLifeBoard board = new GameOfLifeBoard(5, 5);

    GameOfLifeCell[][] newBoard = {
            {new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(true)},
            {new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(true)},
            {new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false)},
            {new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(false)},
            {new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(true), new GameOfLifeCell(true)}
    };

    board.setBoard(newBoard);


    ByteArrayOutputStream outStream = new ByteArrayOutputStream();
    PrintStream originalOut = System.out;
    System.setOut(new PrintStream(outStream));

    board.printBoard();

    System.setOut(originalOut);

    String output =
            "0     1     0     1     1     \r\n" +
            "0     0     1     0     1     \r\n" +
            "1     0     0     0     0     \r\n" +
            "1     0     0     1     0     \r\n" +
            "1     0     1     1     1     \r\n" ;

    assertEquals(output, outStream.toString());
}
//testowanie czy wartosci sa pobierane z poszczegolnych komorek
    @Test
    void testGet() {
        GameOfLifeBoard board = new GameOfLifeBoard(5, 5);

        board.set(1, 3, true);
        board.set(4, 4, false);
        board.set(3, 1, true);

        assertTrue(board.get(1, 3));
        assertFalse(board.get(4, 4));
        assertTrue(board.get(3, 1));
    }

// testowanie ustawiana poszczegolnych komorek
    @Test
    void testSet() {

        GameOfLifeBoard board = new GameOfLifeBoard(5, 5);


        board.set(4, 3, true);

        assertTrue(board.get(4, 3));

        board.set(0, 1, false);

        assertFalse(board.get(0, 1));
    }

// testowanie czy generuja sie rozne tablice
   @Test
   void testGenerateBoard() {

       GameOfLifeBoard board = new GameOfLifeBoard(5, 5);


       board.generateBoard();
       GameOfLifeCell[][] board1 = board.getBoard();


       board.generateBoard();
       GameOfLifeCell[][] board2 = board.getBoard();


       assertFalse(Arrays.deepEquals(board1, board2));
   }


// Testowanie czy program poprawnie zamienia komórki
    @Test
    void testDoStep() {

        GameOfLifeCell[][] testBoard = {
                {new GameOfLifeCell(true), new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(false)},
                {new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false)},
                {new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false)},
                {new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(true)},
                {new GameOfLifeCell(true), new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(true)}
                };

        GameOfLifeCell[][] newTestBoard= {
                {new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(false)},
                {new GameOfLifeCell(true), new GameOfLifeCell(true), new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false)},
                {new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true)},
                {new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(false)},
                {new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false)}
        };


        GameOfLifeBoard board = new GameOfLifeBoard(5, 5);
        board.setBoard(testBoard);

        board.doSimulationStep();

        GameOfLifeCell[][] newBoard = board.getBoard();

        for(int i = 0; i < testBoard.length; i++){
            for(int j = 0; j < testBoard[i].length; j++){
                assertEquals(newTestBoard[i][j].getCellValue(), newBoard[i][j].getCellValue());
            }
        }


    }

    @Test
    void testCountAliveCellsRow() {

        GameOfLifeRow row = new GameOfLifeRow(5);

        row.setCell(0, new GameOfLifeCell(true));
        row.setCell(1, new GameOfLifeCell(false));
        row.setCell(2, new GameOfLifeCell(true));
        row.setCell(3, new GameOfLifeCell(false));
        row.setCell(4, new GameOfLifeCell(true));


        assertEquals(3 , row.countAliveCells());
    }

    @Test
    void testCountDeadCellsRow() {

        GameOfLifeRow row = new GameOfLifeRow(5);

        row.setCell(0, new GameOfLifeCell(true));
        row.setCell(1, new GameOfLifeCell(false));
        row.setCell(2, new GameOfLifeCell(false));
        row.setCell(3, new GameOfLifeCell(false));
        row.setCell(4, new GameOfLifeCell(true));


        assertEquals(3 , row.countDeadCells());
    }

    @Test
    void testCountAliveCellsColumn() {

        GameOfLifeColumn col = new GameOfLifeColumn(5);

        col.setCell(0, new GameOfLifeCell(false));
        col.setCell(1, new GameOfLifeCell(false));
        col.setCell(2, new GameOfLifeCell(true));
        col.setCell(3, new GameOfLifeCell(true));
        col.setCell(4, new GameOfLifeCell(false));

        assertEquals(2 , col.countAliveCells());
    }

    @Test
    void testCountDeadCellsColumn() {

        GameOfLifeColumn col = new GameOfLifeColumn(5);

        col.setCell(0, new GameOfLifeCell(false));
        col.setCell(1, new GameOfLifeCell(false));
        col.setCell(2, new GameOfLifeCell(true));
        col.setCell(3, new GameOfLifeCell(true));
        col.setCell(4, new GameOfLifeCell(false));

        assertEquals(3 , col.countDeadCells());
    }

    @Test
    void testGetRow(){

        GameOfLifeBoard board = new GameOfLifeBoard(3, 3);

        GameOfLifeCell[][] testBoard = {
                {new GameOfLifeCell(true), new GameOfLifeCell(true), new GameOfLifeCell(false)},
                {new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false)},
                {new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(true)}
        };

        board.setBoard(testBoard);

        GameOfLifeRow row = board.getRow(2);

        assertTrue(row.getCell(0).getCellValue());
        assertFalse(row.getCell(1).getCellValue());
        assertTrue(row.getCell(2).getCellValue());



    }

    // sprawdzanie czy kolumny sa dobrze pobierane
    @Test
    void testGetColumn(){
        GameOfLifeBoard board = new GameOfLifeBoard(3, 3);

        GameOfLifeCell[][] testBoard = {
                {new GameOfLifeCell(true), new GameOfLifeCell(true), new GameOfLifeCell(false)},
                {new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false)},
                {new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(true)}
        };

        board.setBoard(testBoard);

        GameOfLifeColumn column = board.getColumn(1);

        assertTrue(column.getCell(0).getCellValue());
        assertFalse(column.getCell(1).getCellValue());
        assertFalse(column.getCell(2).getCellValue());
    }

}