class Shape {
    private static int totalShapes = 0;
    protected Point centerPoint;
    public Shape(Point centerPoint) {
        this.centerPoint = centerPoint;
        Shape.totalShapes++;
    }

    public Point getCenterPoint() {
        return centerPoint;
    }

    public static int getTotalShapes() {
        return totalShapes;
    }

    @Override
    public String toString() {
        return "Tâm: " + centerPoint;
    }
}