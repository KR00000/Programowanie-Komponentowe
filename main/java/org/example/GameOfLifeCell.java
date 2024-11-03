package org.example;

public class GameOfLifeCell {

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

}
