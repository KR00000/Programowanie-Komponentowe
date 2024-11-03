package org.example;

import java.util.ArrayList;
import java.util.List;

public class GameOfLifeColumn {

    private List<GameOfLifeCell> cellsCol = new ArrayList<>();

    public void addCell(GameOfLifeCell cell){
        cellsCol.add(cell);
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
