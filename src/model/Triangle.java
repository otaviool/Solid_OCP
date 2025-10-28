package model;

import java.util.List;
import java.util.ArrayList;

public class Triangle {
    private double base;
    private double height;
    private List<Double> areas = new ArrayList<Double>();

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    public double getBase() {
        return base;
    }

    public double getHeight() {
        return height;
    }

    public double calculateArea() {
        double area = (base * height) / 2;
        areas.add(area);
        return area;
    }

    public List<Double> getAreas() {
        return new ArrayList<Double>(areas);
    }
}