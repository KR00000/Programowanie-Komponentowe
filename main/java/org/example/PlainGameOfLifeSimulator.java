package org.example;

public class PlainGameOfLifeSimulator implements GameOfLifeSimulator {

    @Override
    // kopiowanie tablicy oraz zamiana komórek w nowej tablicy
    public void doStep(GameOfLifeBoard board){

        GameOfLifeCell[][] currentBoard = board.getBoard();

        for(int i = 0; i < currentBoard.length; i++){
            for(int j = 0; j < currentBoard[i].length; j++){

                int licznik = 0;

                // obliczanie komorek na podstawie reszty by sprawdzic komorki sasiadujace
                int up = (i - 1 + currentBoard.length) % currentBoard.length;
                int down = (i + 1) % currentBoard.length;
                int left = (j - 1 + currentBoard[i].length) % currentBoard[i].length;
                int right = (j + 1) % currentBoard[i].length;

                if (currentBoard[up][j].getCellValue())
                    licznik++;       // gora
                if (currentBoard[up][left].getCellValue())
                    licznik++;    // lewy-gorny
                if (currentBoard[up][right].getCellValue())
                    licznik++;   // prawy-gorny
                if (currentBoard[down][j].getCellValue())
                    licznik++;     // dol
                if (currentBoard[down][left].getCellValue())
                    licznik++;  // lewy-dolny
                if (currentBoard[down][right].getCellValue())
                    licznik++; // prawy-dolny
                if (currentBoard[i][left].getCellValue())
                    licznik++;     // lewo
                if (currentBoard[i][right].getCellValue())
                    licznik++;    // prawo

                currentBoard[i][j].setAliveNeighbors(licznik);
            }
       }
        for (int i = 0; i < currentBoard.length; i++) {
            for (int j = 0; j < currentBoard[i].length; j++) {

                boolean nextState = currentBoard[i][j].nextState();
                currentBoard[i][j].updateState(nextState);
            }
        }
        board.setBoard(currentBoard);
    }
}
