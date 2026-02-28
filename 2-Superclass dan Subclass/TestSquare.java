public class TestSquare {
    public static void main(String[] args) {
        Square s1 = new Square();
        System.out.println(s1);

        Square s2 = new Square(4, "blue", false);
        System.out.println(s2);

        Square r = new Square();
        r.setColor("blue");
        r.setSide(2);
        System.out.println("value of side: " + r.getSide());
        System.out.println("value of width: " + r.getWidth());
        System.out.println("value of length: " + r.getLength());
        System.out.println("Area of square r: "+ r.getArea());
        System.out.println("Perimeter of square r: " + r.getPerimeter());
    }
}
