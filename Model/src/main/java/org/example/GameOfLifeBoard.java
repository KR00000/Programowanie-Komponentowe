package org.example;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;
import java.util.Random;



public class GameOfLifeBoard implements Serializable, Cloneable {

    private static final long serialVersionUID = 1L;

    private GameOfLifeCell[][] board;
    private transient GameOfLifeSimulator simulator;

    public GameOfLifeBoard(int n, int m){
        this.board = new GameOfLifeCell[n][m];
        this.simulator = new PlainGameOfLifeSimulator();

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                board[i][j] = new GameOfLifeCell(false);
            }
        }
    }


   public boolean get(int x, int y){
        return board[x][y].getCellValue();
    }

    public void set(int x, int y, boolean value){
        board[x][y].updateState(value);
    }

    public GameOfLifeCell[][] getBoard() {
        GameOfLifeCell[][] newBoard = new GameOfLifeCell[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                newBoard[i][j] = new GameOfLifeCell(board[i][j].getCellValue());
            }
        }
        return newBoard;
    }

    public void setBoard(GameOfLifeCell[][] board) {
        this.board = board;
    }

    public void generateBoard() {

        Random r = new Random();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j].updateState(r.nextBoolean());
            }
        }

    }

    public GameOfLifeRow getRow(int y){
        GameOfLifeRow row = new GameOfLifeRow(board[y].length);
        for (int x = 0; x < board[y].length; x++){
            row.setCell(x, board[y][x]);
        }
        return row;
    }


    public GameOfLifeColumn getColumn(int x){
        GameOfLifeColumn column = new GameOfLifeColumn(board[x].length);
        for (int y = 0; y < board[x].length; y++){
            column.setCell(y ,board[y][x]);
        }
        return column;
    }




    // wyswietlanie poczatkowej tablicy
    public void printBoard(){
        getBoard();
       for(int i = 0; i < board.length; i++){
           for(int j = 0; j < board[i].length; j++){
               System.out.printf("%-6s", board[i][j].getCellValue() ? 1 : 0);

           }
           System.out.println();
       }
    }


    public void doSimulationStep(){
        simulator.doStep(this);
        //newPrintBoard();
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof GameOfLifeBoard)) return false;
        GameOfLifeBoard other = (GameOfLifeBoard) obj;
        return new EqualsBuilder()
                .append(board, other.board)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(board)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("board", board)
                .toString();
    }


    @Override
    public GameOfLifeBoard clone() {
        try {
            GameOfLifeBoard cloned = (GameOfLifeBoard) super.clone();

            cloned.board = new GameOfLifeCell[board.length][board[0].length];

            for(int i = 0; i < board.length; i++){
                for(int j = 0; j < board[i].length; j++){
                    cloned.board[i][j] = board[i][j].clone();
                }
            }
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }

    }


}


