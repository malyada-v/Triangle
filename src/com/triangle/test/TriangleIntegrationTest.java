package com.triangle.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import com.triangle.Triangle;

public class TriangleIntegrationTest {

    @Test
    public void testEquilateralTriangleIntegration() {
        Triangle triangle = new Triangle();
        String result = triangle.checkTriangle(5, 5, 5);
        assertEquals("Equilateral Triangle", result);
    }

    @Test
    public void testIsoscelesTriangleIntegration() {
        Triangle triangle = new Triangle();
        String result = triangle.checkTriangle(5, 5, 8);
        assertEquals("Isosceles Triangle", result);
    }

    @Test
    public void testScaleneTriangleIntegration() {
        Triangle triangle = new Triangle();
        String result = triangle.checkTriangle(4, 5, 6);
        assertEquals("Scalene Triangle", result);
    }

    @Test
    public void testRightAngledTriangleIntegration() {
        Triangle triangle = new Triangle();
        String result = triangle.checkTriangle(3, 4, 5);
        assertEquals("Right-angled Triangle", result);
    }

    @Test
    public void testInvalidTriangleIntegration() {
        Triangle triangle = new Triangle();
        String result = triangle.checkTriangle(1, 2, 3);
        // Matches your code’s exact invalid message
        assertEquals("Does not form a Triangle", result);
    }
}