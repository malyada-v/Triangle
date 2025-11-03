package com.triangle.test;

import static  org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.triangle.Triangle;


public class TriangleTest {
    Triangle triangle = new Triangle();

    @Test
    public void testEquilateralValid() {
        assertEquals("Equilateral Triangle", triangle.checkTriangle(5, 5, 5));
    }

    @Test
    public void testInvalidTriangle() {
        assertEquals("Does not form a Triangle", triangle.checkTriangle(1, 2, 3));
    }
}