package src;

import java.util.*;

public class Game {

    public static void main(String[] args) {

        int boardSize = 8;
        int numberOfAgents = 3;
        int numberOfPhones = 2;

        Matrix matrix = new Matrix(boardSize, numberOfAgents, numberOfPhones);
        Neo neo = new Neo(matrix, 0, 0);

        List<Agent> agentList = new ArrayList<>();
        List<int[]> agentStartPositions = matrix.getAgentPositions();
        for (int i = 0; i < agentStartPositions.size(); i++) {
            int[] startPosition = agentStartPositions.get(i);
            agentList.add(new Agent(matrix, startPosition[0], startPosition[1], i));
        }

        neo.start();
        for (Agent agent : agentList) agent.start();
    }
}