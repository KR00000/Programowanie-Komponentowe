package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameOfLifeColumn {

    private List<GameOfLifeCell> cellsCol;

    public GameOfLifeColumn(int size) {
        cellsCol = new ArrayList<>(Collections.nCopies(size, null));
    }

    public void setCell(int cellNumber, GameOfLifeCell cell) {
        cellsCol.set(cellNumber, cell);
    }

    public GameOfLifeCell getCell(int cellNumber){
        return cellsCol.get(cellNumber);
    }


    public int countAliveCells(){
        int licznik = 0;
        for(GameOfLifeCell cell : cellsCol){
            if(cell.getCellValue())
                licznik++;
        }
        return licznik;
    }

    public int countDeadCells(){
        int licznik = 0;
        for(GameOfLifeCell cell : cellsCol){
            if(!cell.getCellValue())
                licznik++;
        }
        return licznik;
    }


}
