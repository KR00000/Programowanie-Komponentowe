package org.example;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameOfLifeRow {
    private List<GameOfLifeCell> cellsRow;

    public GameOfLifeRow(int size) {
        cellsRow = new ArrayList<>(Collections.nCopies(size, null));
    }

    public void setCell(int cellNumber, GameOfLifeCell cell) {
        cellsRow.set(cellNumber, cell);
    }

    public GameOfLifeCell getCell(int cellNumber){
        return cellsRow.get(cellNumber);
    }


    public int countAliveCells(){
        int licznik = 0;
        for(GameOfLifeCell cell : cellsRow){
            if(cell.getCellValue())
                licznik++;
        }
        return licznik;
    }

    public int countDeadCells(){
        int licznik = 0;
        for(GameOfLifeCell cell : cellsRow){
            if(!cell.getCellValue())
                licznik++;
        }
        return licznik;
    }
}
