package com.triangle.test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.triangle.Triangle;
public class RightAngledTriangleTest {
	Triangle triangle = new Triangle();

    @Test
    public void testRightAngledValid() {
        assertEquals("Right-angled Triangle", triangle.checkTriangle(3, 4, 5));
    }

   

    @Test
    public void testInvalidTriangle() {
        assertEquals("Does not form a Triangle", triangle.checkTriangle(1, 2, 3));
    }
}