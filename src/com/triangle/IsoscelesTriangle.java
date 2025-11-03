package com.triangle;

public class IsoscelesTriangle {
	public static void main(String[] args) {
        Triangle triangle = new Triangle();
        String result = triangle.checkTriangle(5, 5, 3);
        System.out.println("Sides: 5, 5, 3 → " + result);
    }
}