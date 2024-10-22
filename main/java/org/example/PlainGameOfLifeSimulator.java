package org.example;

public class PlainGameOfLifeSimulator implements GameOfLifeSimulator {

    @Override
    // kopiowanie tablicy oraz zamiana komórek w nowej tablicy
    public void doStep(GameOfLifeBoard board){

        boolean[][] currentBoard = board.getBoard();
        boolean[][] newBoard = new boolean[currentBoard.length][currentBoard[0].length];

        for(int i = 0; i < currentBoard.length; i++){
            for(int j = 0; j < currentBoard[i].length; j++){
                int licznik = 0;

                // obliczanie komorek na podstawie reszty by sprawdzic komorki sasiadujace
                int up = (i - 1 + newBoard.length) % newBoard.length;
                int down = (i + 1) % newBoard.length;
                int left = (j - 1 + newBoard[i].length) % newBoard[i].length;
                int right = (j + 1) % newBoard[i].length;

                if (currentBoard[up][j])
                    licznik++;       // gora
                if (currentBoard[up][left])
                    licznik++;    // lewy-gorny
                if (currentBoard[up][right])
                    licznik++;   // prawy-gorny
                if (currentBoard[down][j])
                    licznik++;     // dol
                if (currentBoard[down][left])
                    licznik++;  // lewy-dolny
                if (currentBoard[down][right])
                    licznik++; // prawy-dolny
                if (currentBoard[i][left])
                    licznik++;     // lewo
                if (currentBoard[i][right])
                    licznik++;    // prawo

                if(licznik == 3) newBoard[i][j] = true;
                else if(licznik == 2 && currentBoard[i][j] != false)newBoard[i][j] = true;
                else newBoard[i][j] = false;

            }
        }
        board.setBoard(newBoard);
    }
}
