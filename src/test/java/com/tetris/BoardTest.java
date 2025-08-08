package com.tetris;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class BoardTest {

    private Board board;

    @Before
    public void setUp() {
        board = new Board(null);
        board.setStatusBar(new javax.swing.JLabel());
    }

    @Test
    public void testStart() {
        board.start();
        assertNotNull(board);
    }
}
