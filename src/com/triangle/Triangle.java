package com.triangle;

import java.util.*;

public class Triangle {

    public String checkTriangle(double a, double b, double c) {
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "Does not form a Triangle";
        } else if (a == b && b == c) {
            return "Equilateral Triangle";
        } else if (a == b || b == c || a == c) {
            return "Isosceles Triangle";
        } else if ((a * a + b * b == c * c) ||
                   (b * b + c * c == a * a) ||
                   (a * a + c * c == b * b)) {
            return "Right-angled Triangle";
        } else {
            return "Scalene Triangle";
        }
    }
    
}