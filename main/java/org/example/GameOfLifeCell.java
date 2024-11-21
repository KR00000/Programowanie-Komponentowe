package org.example;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;

public class GameOfLifeCell implements Serializable {

    private boolean value;
    private int aliveNeighbors;

    public GameOfLifeCell(boolean initialValue) {
        this.value = initialValue;
    }

    public boolean getCellValue(){
    return value;
    }

    public void setAliveNeighbors(int count) {
        this.aliveNeighbors = count;
    }

    public boolean nextState() {
        if (value) {

            if (aliveNeighbors < 2 || aliveNeighbors > 3) {
                return false;
            }
            return true;
        } else {

            if (aliveNeighbors == 3) {
                return true;
            }
            return false;
        }
    }

    public void updateState(boolean newState){
        this.value = newState;
    }
    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE)
                .append("value", value)
                .append("aliveNeighbors", aliveNeighbors)
                .toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameOfLifeCell)) {
            return false;
        }
        GameOfLifeCell that = (GameOfLifeCell) obj;
        return new EqualsBuilder()
                .append(value, that.value)
                .append(aliveNeighbors, that.aliveNeighbors)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(value)
                .append(aliveNeighbors)
                .toHashCode();
    }
}
