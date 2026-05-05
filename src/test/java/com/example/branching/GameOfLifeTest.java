package com.example.branching;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class GameOfLifeTest {

    @Test
    void featureSetF1_dieDueToUnderpopulation() {
        boolean currentlyAlive = true;
        int liveNeighbors = 1;

        boolean nextState = GameOfLife.nextGenerationState(currentlyAlive, liveNeighbors);

        assertFalse(nextState, "A live cell with fewer than two live neighbors should die due to underpopulation.");
    }
}
