package org.example;


import java.util.ArrayList;
import java.util.List;

public class GameOfLifeRow {
    private List<GameOfLifeCell> cellsRow = new ArrayList<>();

    public void addCell(GameOfLifeCell cell){
        cellsRow.add(cell);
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
