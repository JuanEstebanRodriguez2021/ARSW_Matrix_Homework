package src;

public class Agent extends Thread {

    private Matrix matrix;
    private int currentRow, currentCol;
    private final String agentSymbol;

    public Agent(Matrix matrix, int initialRow, int initialCol, int id) {
        this.matrix = matrix;
        int boardLimit = matrix.getGridSize();
        this.currentRow = Math.max(0, Math.min(initialRow, boardLimit - 1));
        this.currentCol = Math.max(0, Math.min(initialCol, boardLimit - 1));
        this.agentSymbol = "A";
    }

    @Override
    public void run() {
        try {
            while (!matrix.isPlayerStarted()) {
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            interrupt();
            return;
        }

        while (!isInterrupted()) {
            int[] neoPosition = matrix.getNeoPosition();

            int[] nextPosition = moveTowardsNeo(neoPosition[0], neoPosition[1]);

            boolean hasMoved = matrix.moveCharacters(currentRow, currentCol, nextPosition[0], nextPosition[1], agentSymbol);

            if (hasMoved) {
                this.currentRow = nextPosition[0];
                this.currentCol = nextPosition[1];
            }

            try {
                Thread.sleep(25000);
            } catch (InterruptedException e) {
                interrupt();
                break;
            }
        }
    }

    private int[] moveTowardsNeo(int neoRow, int neoCol) {
        int nextRow = currentRow;
        int nextCol = currentCol;

        int verticalDistance = neoRow - currentRow;
        int horizontalDistance = neoCol - currentCol;

        if (Math.abs(verticalDistance) > Math.abs(horizontalDistance)) {
            nextRow += Integer.compare(verticalDistance, 0);
        } else {
            nextCol += Integer.compare(horizontalDistance, 0);
        }

        return new int[]{nextRow, nextCol};
    }
}