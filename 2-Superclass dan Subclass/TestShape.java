public class TestShape {
    public static void main(String[] args) {
        Shape s1 = new Shape();
        System.out.println(s1);

        Shape s2 = new Shape("red", false);
        System.out.println(s2);

        Shape s3 = new Shape();
        s3.setColor("blue");
        s3.setFilled(false);
        System.out.println("A Shape with color of "+ s3.getColor() +
                            " and " + (s3.isFilled() ? "filled" : "not filled"));

    }
}
