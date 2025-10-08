class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(Point centerPoint, double width, double height) {
        super(centerPoint);
        this.width = width;
        this.height = height;
    }

    @Override
    public String toString() {
        return "Hình chữ nhật - Rộng: " + width + ", Cao: " + height + ", " + super.toString();
    }
}
