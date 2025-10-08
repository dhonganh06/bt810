import java.util.List;
import java.util.ArrayList;
public class Main {
    private List<Shape> shapesList;

    public Main() {
        this.shapesList = new ArrayList<>();
    }

    public void createShapes() {
        System.out.println(" Khởi tạo các hình khối ");

        Point p1 = new Point(10, 20);
        Point p2 = new Point(-5, 0);
        Point p3 = new Point(15, 15);
        Point p4 = new Point(0, 0);

        shapesList.add(new Rectangle(p1, 5, 10));
        shapesList.add(new Square(p2, 7));
        shapesList.add(new Circle(p3, 3.5));
        shapesList.add(new Circle(p4, 12));

        System.out.println( shapesList.size());
    }

    public void run() {
        System.out.println("Số lượng hình đã khởi tạo");
        int totalCreated = Shape.getTotalShapes();
        System.out.println("Tổng số lượng hình đã khởi tạo");
        System.out.println("Danh sách chi tiết các hình");
        for (int i = 0; i < shapesList.size(); i++) {
            System.out.println("Hình " + (i + 1) + ": " + shapesList.get(i));
        }
        System.out.println();
        System.out.println("Danh sách Tâm điểm");
        System.out.println("Danh sách các đối tượng Point:");

        for (int i = 0; i < shapesList.size(); i++) {
            Point center = shapesList.get(i).getCenterPoint();
            System.out.println("Tâm hình " + (i + 1) + ": " + center);
        }
    }
    public static void main(String[] args) {
        Main program = new Main();
        program.run();
    }
}
