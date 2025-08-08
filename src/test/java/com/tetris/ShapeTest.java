package com.tetris;

import org.junit.Test;
import static org.junit.Assert.*;

public class ShapeTest {

    @Test
    public void testRotate() {
        Shape shape = new Shape();
        shape.setShape(Shape.Tetrominoe.LineShape);

        // Rotate right
        Shape rotatedRight = shape.rotateRight();
        assertEquals(-shape.y(0), rotatedRight.x(0));
        assertEquals(shape.x(0), rotatedRight.y(0));

        // Rotate left
        Shape rotatedLeft = shape.rotateLeft();
        assertEquals(shape.y(0), rotatedLeft.x(0));
        assertEquals(-shape.x(0), rotatedLeft.y(0));
    }
}
