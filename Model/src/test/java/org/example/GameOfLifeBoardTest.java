package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;

import java.io.File;
import java.io.IOException;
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



    @Test
    void testBoardToString() {
        GameOfLifeBoard board = new GameOfLifeBoard(3, 3);
        board.set(0, 0, true);

        String boardString = board.toString();
        assertNotNull(boardString);
        assertTrue(boardString.contains("board"));
    }

    @Test
    void testRowToString() {
        GameOfLifeRow row = new GameOfLifeRow(3);
        row.setCell(0, new GameOfLifeCell(true));
        String rowString = row.toString();

        assertNotNull(rowString);
        assertTrue(rowString.contains("cellsRow"));
    }

    @Test
    void testColToString() {
        GameOfLifeColumn col = new GameOfLifeColumn(3);
        col.setCell(0, new GameOfLifeCell(true));
        String colString = col.toString();

        assertNotNull(colString);
        assertTrue(colString.contains("cellsCol"));
    }

    @Test
    void testCellToString() {
        GameOfLifeCell cell = new GameOfLifeCell(true);
        String cellString = cell.toString();

        assertNotNull(cellString);
        assertTrue(cellString.contains("value"));
    }


    @Test
    void testBoardHashCode(){
        GameOfLifeBoard board1 = new GameOfLifeBoard(2, 2);
        GameOfLifeBoard board2 = new GameOfLifeBoard(2, 2);
        GameOfLifeBoard board3 = new GameOfLifeBoard(2, 2);

        board1.set(0,0,true);
        board1.set(1,1,false);
        board1.set(0,1,true);
        board1.set(1,0,false);

        board2.set(0,0,true);
        board2.set(1,1,false);
        board2.set(0,1,true);
        board2.set(1,0,false);

        board3.set(0,0,true);
        board3.set(1,1,false);
        board3.set(0,1,false);
        board3.set(1,0,true);

        assertEquals(board1.hashCode(), board2.hashCode());
        assertNotEquals(board1.hashCode(), board3.hashCode());

    }
    @Test
    void testRowHashCode() {
        GameOfLifeRow row1 = new GameOfLifeRow(3);
        GameOfLifeRow row2 = new GameOfLifeRow(3);
        GameOfLifeRow row3 = new GameOfLifeRow(3);

        row1.setCell(0, new GameOfLifeCell(true));
        row1.setCell(1, new GameOfLifeCell(false));
        row1.setCell(2, new GameOfLifeCell(false));

        row2.setCell(0, new GameOfLifeCell(true));
        row2.setCell(1, new GameOfLifeCell(false));
        row2.setCell(2, new GameOfLifeCell(false));

        row3.setCell(0, new GameOfLifeCell(false));
        row3.setCell(1, new GameOfLifeCell(false));
        row3.setCell(2, new GameOfLifeCell(true));

        assertEquals(row1.hashCode(), row2.hashCode());
        assertNotEquals(row1.hashCode(), row3.hashCode());
    }

    @Test
    void testColumnHashCode() {
        GameOfLifeColumn col1 = new GameOfLifeColumn(3);
        GameOfLifeColumn col2 = new GameOfLifeColumn(3);
        GameOfLifeColumn col3 = new GameOfLifeColumn(3);

        col1.setCell(0, new GameOfLifeCell(true));
        col1.setCell(1, new GameOfLifeCell(false));
        col1.setCell(2, new GameOfLifeCell(false));

        col2.setCell(0, new GameOfLifeCell(true));
        col2.setCell(1, new GameOfLifeCell(false));
        col2.setCell(2, new GameOfLifeCell(false));

        col3.setCell(0, new GameOfLifeCell(false));
        col3.setCell(1, new GameOfLifeCell(false));
        col3.setCell(2, new GameOfLifeCell(true));

        assertEquals(col1.hashCode(), col2.hashCode());
        assertNotEquals(col1.hashCode(), col3.hashCode());
    }
    @Test
    void testCellHashCode() {
        GameOfLifeCell cell1 = new GameOfLifeCell(true);
        GameOfLifeCell cell2 = new GameOfLifeCell(true);
        GameOfLifeCell cell3 = new GameOfLifeCell(false);

        assertEquals(cell1.hashCode(), cell2.hashCode());
        assertNotEquals(cell1.hashCode(), cell3.hashCode());
    }

    @Test
    void testBoardEquals(){
        GameOfLifeBoard board1 = new GameOfLifeBoard(2, 2);
        GameOfLifeBoard board2 = new GameOfLifeBoard(2, 2);
        GameOfLifeBoard board3 = new GameOfLifeBoard(2, 2);

        board1.set(0,0,true);
        board1.set(1,1,false);
        board1.set(0,1,true);
        board1.set(1,0,false);

        board2.set(0,0,true);
        board2.set(1,1,false);
        board2.set(0,1,true);
        board2.set(1,0,false);

        board3.set(0,0,true);
        board3.set(1,1,false);
        board3.set(0,1,false);
        board3.set(1,0,true);

        assertTrue(board1.equals(board2));
        assertFalse(board1.equals(board3));
        assertFalse(board1.equals(null));

        GameOfLifeBoard board = new GameOfLifeBoard(2, 2);

        assertFalse(board.equals(new Object()));
        assertTrue(board.equals(board));

    }
    @Test
    void testRowEquals() {
        GameOfLifeRow row1 = new GameOfLifeRow(3);
        GameOfLifeRow row2 = new GameOfLifeRow(3);
        GameOfLifeRow row3 = new GameOfLifeRow(3);

        row1.setCell(0, new GameOfLifeCell(true));
        row1.setCell(1, new GameOfLifeCell(false));
        row1.setCell(2, new GameOfLifeCell(false));

        row2.setCell(0, new GameOfLifeCell(true));
        row2.setCell(1, new GameOfLifeCell(false));
        row2.setCell(2, new GameOfLifeCell(false));

        row3.setCell(0, new GameOfLifeCell(false));
        row3.setCell(1, new GameOfLifeCell(false));
        row3.setCell(2, new GameOfLifeCell(true));

        assertTrue(row1.equals(row2));
        assertFalse(row1.equals(row3));
        assertFalse(row1.equals(null));

        assertFalse(row1.equals(new Object()));
        assertTrue(row1.equals(row1));
    }
    @Test
    void testColumnEquals() {
        GameOfLifeColumn col1 = new GameOfLifeColumn(3);
        GameOfLifeColumn col2 = new GameOfLifeColumn(3);
        GameOfLifeColumn col3 = new GameOfLifeColumn(3);

        col1.setCell(0, new GameOfLifeCell(true));
        col1.setCell(1, new GameOfLifeCell(false));
        col1.setCell(2, new GameOfLifeCell(false));

        col2.setCell(0, new GameOfLifeCell(true));
        col2.setCell(1, new GameOfLifeCell(false));
        col2.setCell(2, new GameOfLifeCell(false));

        col3.setCell(0, new GameOfLifeCell(false));
        col3.setCell(1, new GameOfLifeCell(false));
        col3.setCell(2, new GameOfLifeCell(true));

        assertTrue(col1.equals(col2));
        assertFalse(col1.equals(col3));
        assertFalse(col1.equals(null));

        assertFalse(col1.equals(new Object()));
        assertTrue(col1.equals(col1));
    }

    @Test
    void testCellEquals() {
        GameOfLifeCell cell1 = new GameOfLifeCell(true);
        GameOfLifeCell cell2 = new GameOfLifeCell(true);
        GameOfLifeCell cell3 = new GameOfLifeCell(false);


        assertTrue(cell1.equals(cell2));
        assertFalse(cell1.equals(cell3));
        assertFalse(cell1.equals(null));

        assertFalse(cell1.equals(new Object()));
        assertTrue(cell1.equals(cell1));
    }




    @Test
    void testWriteAndRead() throws IOException, ClassNotFoundException {

        final String TEST_FILE_NAME = "test_board.dat";

        FileGameOfLifeBoardDao dao = new FileGameOfLifeBoardDao(TEST_FILE_NAME);


        GameOfLifeBoard board = new GameOfLifeBoard(3, 3);
        board.set(0, 0, true);
        board.set(1, 1, true);
        board.set(2, 2, true);


        dao.write(board);

        GameOfLifeBoard readBoard = dao.read();

        assertEquals(board, readBoard);


        File file = new File(TEST_FILE_NAME);
        if (file.exists()) {
            file.delete();
        }

    }

    @Test
    void testCellClone() throws CloneNotSupportedException {
        GameOfLifeCell original = new GameOfLifeCell(true);
        GameOfLifeCell cloned = original.clone();
        assertNotSame(original, cloned);
        assertEquals(original, cloned);
    }

    @Test
    public void testRowClone() throws CloneNotSupportedException {
        GameOfLifeRow row = new GameOfLifeRow(3);
        row.setCell(0, new GameOfLifeCell(false));
        row.setCell(1, new GameOfLifeCell(true));
        row.setCell(2, new GameOfLifeCell(false));

        GameOfLifeRow clonedRow = row.clone();

        assertNotNull(clonedRow);
        assertNotSame(row, clonedRow);

        for (int i = 0; i < 3; i++) {
            assertNotSame(row.getCell(i), clonedRow.getCell(i));
            assertEquals(row.getCell(i).getCellValue(), clonedRow.getCell(i).getCellValue());
        }

        row.getCell(1).updateState(false);
        assertNotEquals(row.getCell(1).getCellValue(), clonedRow.getCell(1).getCellValue());

    }

    @Test
    public void testColClone() throws CloneNotSupportedException {
        GameOfLifeColumn col = new GameOfLifeColumn(3);
        col.setCell(0, new GameOfLifeCell(false));
        col.setCell(1, new GameOfLifeCell(true));
        col.setCell(2, new GameOfLifeCell(false));

        GameOfLifeColumn clonedCol = col.clone();

        assertNotNull(clonedCol);
        assertNotSame(col, clonedCol);

        for (int i = 0; i < 3; i++) {
            assertNotSame(col.getCell(i), clonedCol.getCell(i));
            assertEquals(col.getCell(i).getCellValue(), clonedCol.getCell(i).getCellValue());
        }

        col.getCell(1).updateState(false);
        assertNotEquals(col.getCell(1).getCellValue(), clonedCol.getCell(1).getCellValue());

    }

    @Test
    public void testBoardClone() throws CloneNotSupportedException {
        GameOfLifeBoard original = new GameOfLifeBoard(3, 3);
        original.set(0, 0, true);
        original.set(1, 1, true);
        original.set(2, 2, true);
        GameOfLifeBoard cloned = original.clone();
        assertNotSame(original, cloned);
        assertEquals(original, cloned);

        assertTrue(cloned.get(0, 0));
        assertTrue(cloned.get(1, 1));
        assertTrue(cloned.get(2, 2));
    }

    @Test
    void testCompareToTrueFalse() throws CloneNotSupportedException {

        GameOfLifeCell cell1 = new GameOfLifeCell(true);
        GameOfLifeCell cell2 = new GameOfLifeCell(false);

       assertTrue(cell1.compareTo(cell2) > 0);
       assertTrue(cell2.compareTo(cell1) < 0);
       assertTrue(cell2.compareTo(cell2) == 0);
    }

    @Test
    void testCompareToValue() {

        GameOfLifeCell cell1 = new GameOfLifeCell(true);
        cell1.setAliveNeighbors(3);
        GameOfLifeCell cell2 = new GameOfLifeCell(true);
        cell2.setAliveNeighbors(2);
        GameOfLifeCell cell3 = new GameOfLifeCell(true);
        cell3.setAliveNeighbors(2);

        assertTrue(cell1.compareTo(cell2) > 0);
        assertTrue(cell2.compareTo(cell1) < 0);
        assertEquals(0, cell3.compareTo(cell2));
    }



}