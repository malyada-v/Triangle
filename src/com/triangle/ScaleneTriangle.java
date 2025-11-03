package com.triangle;

public class ScaleneTriangle {
	 public static void main(String[] args) {
	        Triangle triangle = new Triangle();
	        String result = triangle.checkTriangle(4, 5, 6);
	        System.out.println("Sides: 4, 5, 6 → " + result);
	    }
}