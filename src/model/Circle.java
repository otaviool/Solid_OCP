package model;

import java.util.ArrayList;
import java.util.List;

public class Circle {
    private double radius;
    private final List<Double> areas = new ArrayList<>();

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double calculateArea() {
        double area = Math.PI * Math.pow(radius, 2);
        areas.add(area);
        return area;
    }

    public List<Double> getAreas() {
        return new ArrayList<>(areas);
    }
}