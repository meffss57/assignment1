package models;

public class ShapeAnalyzer {
    public static boolean isApproximatelyRegular(Shape shape, double tolerance) {
        double avg = shape.getAverageSide();

        for (int i = 0; i < shape.getNumberOfPoints(); i++) {
            Point current = shape.getPoint(i);
            Point next = shape.getPoint((i + 1) % shape.getNumberOfPoints());

            double length = current.distance(next);

            if (Math.abs(length - avg) > tolerance) {
                return false;
            }
        }
        return true;
    }

    public static String getComplexityLevel(Shape shape) {
        int sides = shape.getNumberOfPoints();

        if (sides <= 3) {
            return "Simple";
        }
        else if (sides <= 6) {
            return "Medium";
        }
        else {
            return "Complex";
        }
    }
}
