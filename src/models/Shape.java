package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points;
    public Shape() {
        points = new ArrayList<>();
    }
    public void addPoint(Point p) {
        points.add(p);
    }
    public double calculatePerimeter() {
        double perimeter = 0;

        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            perimeter += current.distance(next);
        }

        return perimeter;
    }
    public double getAverageSide() {
        return calculatePerimeter() / points.size();
    }

    public double getLongest() {
        double longest = 0;

        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            double length = current.distance(next);

            if (length > longest) {
                longest = length;
            }
        }
        return longest;
    }
    public int getNumberOfPoints() {
        return points.size();
    }

    public Point getPoint(int index) {
        return points.get(index);
    }

}
