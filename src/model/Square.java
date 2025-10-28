package model;

import java.util.ArrayList;
import java.util.List;

public class Square {
    private double side;
    private List<Double> areas = new ArrayList<>();

    public Square(double side) {
        this.side = side;
    }

    public double getSide() {
        return side;
    }

    public double calculateArea() {
        double area = side * side;
        areas.add(area);
        return area;
    }

    public List<Double> getAreas() {
        return new ArrayList<>(areas);
    }
}  
