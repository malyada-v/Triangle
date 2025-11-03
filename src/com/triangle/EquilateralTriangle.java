package com.triangle;
public class EquilateralTriangle {
	public static void main(String[] args) {
        Triangle triangle = new Triangle();
        String result = triangle.checkTriangle(5, 5, 5);
        System.out.println("Sides: 5, 5, 5 → " + result);
    }
}