package src;

import java.util.*;

public class Matrix{

    private int boardSize;
    private final String wallSymbol = "#";
    private final String phoneSymbol = "T";
    private final String emptyCell = " ";
    private String[][] board;
    private boolean neoHasStarted = false;

    public Matrix(int size, int numberOfAgents, int numberOfPhones){
        this.boardSize = size;
        this.board = new String[boardSize][boardSize];
        
        for (int row = 0; row < boardSize; row ++){
            for (int col = 0; col < boardSize; col ++){
                board[row][col] = emptyCell;
            }
        }
        
        placePhones(numberOfPhones);
        placeWalls();
        placeAgents(numberOfAgents);
        board[0][0] = "N";
        drawBoard();
    }

    public synchronized boolean moveCharacters(int fromRow, int fromCol, int toRow, int toCol, String characterSymbol){
        if(toRow < 0 || toRow >= boardSize || toCol < 0 || toCol >= boardSize){
            return false;
        }

        if (!isCellFree(toRow, toCol, characterSymbol)){
            return false;
        }

        String destinationContent = board[toRow][toCol];
        board[fromRow][fromCol] = emptyCell;
        board[toRow][toCol] = characterSymbol;

        drawBoard();


        if (destinationContent.equals(phoneSymbol) && characterSymbol.equals("N")) {
            drawBoard();
            System.out.println("Neo ha escapado, ganaste");
            System.exit(0);
        }
 
        if (destinationContent.equals("N") && characterSymbol.startsWith("A")) {
            drawBoard();
            System.out.println("Neo fue atrapado, perdiste");
            System.exit(0);
        }
             
        return true;
    }

    public boolean isCellFree(int row, int col, String characterSymbol){
        if (characterSymbol.equals("N")){
            return board[row][col].equals(emptyCell) || board[row][col].equals(phoneSymbol);
        } else if (characterSymbol.startsWith("A")){
            return board[row][col].equals(emptyCell) || board[row][col].equals("N");
        }
        return false;
    }

    public synchronized int[] getNeoPosition(){
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                if (board[row][col].equals("N")) return new int[]{row, col};
            }
        }
        return null;
    }

    public void placeWalls(){
        Random randomWalls = new Random();
        int numberOfWalls = randomWalls.nextInt(1, boardSize);
        int wallsPlaced = 0;
        while (wallsPlaced < numberOfWalls) {
            int randomRow = randomWalls.nextInt(1, boardSize);
            int randomCol = randomWalls.nextInt(1, boardSize);
            if (board[randomRow][randomCol].equals(emptyCell)) {
                board[randomRow][randomCol] = wallSymbol;
                wallsPlaced++;
            }
        }
    }

    public void placeAgents(int numberOfAgents){
        Random randomAgents = new Random();
        for (int i = 0; i < numberOfAgents; i++) {
            int randomRow = randomAgents.nextInt(1, Math.max(2, boardSize - 1));
            int randomCol = randomAgents.nextInt(1, Math.max(2, boardSize - 1));
            while (!board[randomRow][randomCol].equals(emptyCell)) {
                randomRow = randomAgents.nextInt(1, Math.max(2, boardSize - 1));
                randomCol = randomAgents.nextInt(1, Math.max(2, boardSize - 1));
            }
            board[randomRow][randomCol] = "A";
        }
    }

    public void placePhones(int numberOfPhones){
        Random randomPhones = new Random();
        int phonesPlaced = 0;
        while (phonesPlaced < numberOfPhones) {
            int rowChoice = randomPhones.nextInt(2);
            int colChoice = randomPhones.nextInt(2);
            int targetRow = (rowChoice == 0) ? 0 : (boardSize - 1);
            int targetCol;
            if (targetRow == 0) {
                targetCol = boardSize - 1;
            } else {
                targetCol = (colChoice == 0) ? 0 : (boardSize - 1);
            }
            if (board[targetRow][targetCol].equals(emptyCell)) {
                board[targetRow][targetCol] = phoneSymbol;
                phonesPlaced++;
            }
        }
    }

    public synchronized List<int[]> getAgentPositions() {
        List<int[]> agentPositions = new ArrayList<>();
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                if (board[row][col].equals("A")) {
                    agentPositions.add(new int[]{row, col});
                }
            }
        }
        return agentPositions;
    }
 
    public synchronized List<int[]> getPhonePositions() {
        List<int[]> phonePositions = new ArrayList<>();
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                if (board[row][col].equals(phoneSymbol)) {
                    phonePositions.add(new int[]{row, col});
                }
            }
        }
        return phonePositions;
    }

    
    public synchronized void drawBoard() {

        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
        }
        
        StringBuilder boardDisplay = new StringBuilder();
        boardDisplay.append("\n");
        
        for (int row = 0; row < boardSize; row++) {
            boardDisplay.append("+");
            
            for (int col = 0; col < boardSize; col++) {
                boardDisplay.append("---+");
            }
            boardDisplay.append("\n");
            
            for (int col = 0; col < boardSize; col++) {
                 boardDisplay.append("| ").append(board[row][col]).append(" ");
            }

        boardDisplay.append("|\n");
    }

    boardDisplay.append("+");
    for (int col = 0; col < boardSize; col++) {
        boardDisplay.append("---+");
    }
    boardDisplay.append("+\n");

    System.out.println(boardDisplay.toString());
    }

    public void setPlayerStarted(boolean started){
        this.neoHasStarted = started;
    }

    public boolean isPlayerStarted(){
        return neoHasStarted;
    }

    public int getGridSize(){
        return boardSize;
    }

}