package org.example;


import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameOfLifeRow implements Serializable, Cloneable{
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof GameOfLifeRow)) return false;
        GameOfLifeRow other = (GameOfLifeRow) obj;
        return new EqualsBuilder()
                .append(cellsRow, other.cellsRow)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(cellsRow)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("cellsRow", cellsRow)
                .toString();
    }

    @Override
    public GameOfLifeRow clone() {
        try {
            GameOfLifeRow cloned = (GameOfLifeRow) super.clone();

            cloned.cellsRow = new ArrayList<>(cellsRow.size());

            for(GameOfLifeCell cell : this.cellsRow){
                cloned.cellsRow.add(cell != null ? cell.clone() : null);
            }
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

}
