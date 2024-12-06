package org.example;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameOfLifeColumn implements Serializable, Cloneable {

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
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof GameOfLifeColumn)) return false;
        GameOfLifeColumn other = (GameOfLifeColumn) obj;
        return new EqualsBuilder()
                .append(cellsCol, other.cellsCol)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(cellsCol)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("cellsCol", cellsCol)
                .toString();
    }

    @Override
    public GameOfLifeColumn clone() {
        try {
            GameOfLifeColumn cloned = (GameOfLifeColumn) super.clone();

            cloned.cellsCol = new ArrayList<>(cellsCol.size());
            for(GameOfLifeCell cell : this.cellsCol){
                cloned.cellsCol.add(cell != null ? cell.clone() : null);
            }
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

}
