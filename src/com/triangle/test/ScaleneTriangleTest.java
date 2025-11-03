package com.triangle.test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.triangle.Triangle;
public class ScaleneTriangleTest {
	Triangle triangle = new Triangle();

    @Test
    public void testScaleneValid() {
        assertEquals("Scalene Triangle", triangle.checkTriangle(4, 5, 6));
    }

   
    @Test
    public void testInvalidTriangle() {
        assertEquals("Does not form a Triangle", triangle.checkTriangle(1, 2, 3));
    }
}