package src;

import java.util.*;

public class Neo extends Thread{
    private Matrix matrix;
    private int currentRow;
    private int currentCol;
    private final String neoSymbol = "N";
    private final Random random = new Random();

    public Neo(Matrix matrix, int initialRow, int initialCol){
        this.matrix = matrix;
        this.currentRow = initialRow;
        this.currentCol = initialCol;
    }

    @Override
    public void run(){
        while(!isInterrupted()){
            List<int[]> availablePhones = matrix.getPhonePositions();
            int nearPhoneRow = -1;
            int nearPhoneCol = -1;

            if (!availablePhones.isEmpty()){
                int shortDistance = Integer.MAX_VALUE;
                for(int[] phonePosition: availablePhones){
                    int distanceToPhone = Math.abs(phonePosition[0]-currentRow) + Math.abs(phonePosition[1]-currentCol);
                    if(distanceToPhone < shortDistance){
                        shortDistance = distanceToPhone;
                        nearPhoneRow = phonePosition[0];
                        nearPhoneCol = phonePosition[1];

                    }
                }
            }
            
            int[] nextPosition;
            if(nearPhoneRow >= 0){
                nextPosition = moveTowardsPhone(nearPhoneRow, nearPhoneCol);
            } else {
                nextPosition = moveRandomly();
            }

            int nextRow = nextPosition[0];
            int nextCol = nextPosition[1];
            boolean hasMoved = matrix.moveCharacters(currentRow, currentCol, nextRow, nextCol, neoSymbol);

            if(hasMoved){
                this.currentRow = nextRow;
                this.currentCol = nextCol;
                matrix.setPlayerStarted(true);
            }

            try{
                Thread.sleep(20000);
            }catch (InterruptedException e){
                interrupt();
                break;
            }
        }
    }

    private int[] moveTowardsPhone(int phoneRow, int phoneCol){
        int nextRow = currentRow;
        int nextCol = currentCol;
        int verticalMove = phoneRow - currentRow;
        int horizontalMove = phoneCol -currentCol;

        if (Math.abs(verticalMove)> Math.abs(horizontalMove)){
            nextRow += Integer.compare(verticalMove,0);
        } else if (Math.abs(horizontalMove) > 0){
            nextCol += Integer.compare(horizontalMove,0);
        }

        return new int[]{nextRow, nextCol};
    }

    private int[] moveRandomly(){
        int[] possibleSteps = new int[] {-1, 0, 1};
        int randomRow = currentRow;
        int randomCol = currentCol;
        int attempts = 0;

        while (attempts < 10){
            int verticalMove = possibleSteps[random.nextInt(3)];
            int horizontalMove = possibleSteps[random.nextInt(3)];
            if (verticalMove == 0 && horizontalMove == 0) { 
                attempts++; 
                continue; 
                }
            randomRow = currentRow + verticalMove;
            randomCol = currentCol + horizontalMove;
            if (randomRow >= 0 && randomRow < matrix.getGridSize() && randomCol >= 0 && randomCol < matrix.getGridSize()) {
                return new int[]{randomRow, randomCol};
            }
        }
        
        return new int[]{currentRow, currentCol};
    }

}