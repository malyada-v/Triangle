package com.triangle;

public class RightAngledTriangle {
	public static void main(String[] args) {
        Triangle triangle = new Triangle();
        String result = triangle.checkTriangle(3, 4, 5);
        System.out.println("Sides: 3, 4, 5 → " + result);
    }
}