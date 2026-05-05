package com.example.branching;

public class GameOfLife {

    public static void main(String[] args) {
        boolean currentlyAlive = true;
        int liveNeighbors = 1;

        boolean nextState = nextGenerationState(currentlyAlive, liveNeighbors);
        System.out.println("Rule 1 - underpopulation: " + nextState);
    }

    public static boolean nextGenerationState(boolean currentlyAlive, int liveNeighbors) {
        if (currentlyAlive && liveNeighbors < 2) {
            return false;
        }
        return currentlyAlive;
    }
}
