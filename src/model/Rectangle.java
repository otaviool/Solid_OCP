package model;

import java.util.List;
import java.util.ArrayList;

public class Rectangle {
    private double width;
    private double height;
    private List<Double> areas = new ArrayList<Double>();

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double calculateArea() {
        double area = width * height;
        areas.add(area);
        return area;
    }

    public List<Double> getAreas() {
        return new ArrayList<Double>(areas);
    }
}   

