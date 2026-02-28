public class Cylinder extends Circle { // Save as "Cylinder.java"
    private double height; // private variable

    // Constructor with default color, radius and height
    public Cylinder() {
        super(); // call superclass no-arg constructor Circle()
        this.height = 1.0;
    }

    // Constructor with default radius, color but given height
    public Cylinder(double height) {
        super(); // call superclass no-arg constructor Circle()
        this.height = height;
    }

    // Constructor with default color, but given radius, height
    public Cylinder(double radius, double height) {
        super(radius); // call superclass constructor Circle(radius)
        this.height = height;
    }

    // A public method for retrieving the height
    public double getHeight() {
        return height;
    }

    // A public method for computing the volume of cylinder
    // use superclass method getArea() to get the base area
    public double getVolume() {
        return super.getArea() * height;
    }

    // A public method for computing the surface area of cylinder
    // use superclass method getArea() to get the base area
    @Override
    public double getArea() {
        return 2 * Math.PI * getRadius() * height + 2 * super.getArea();
    }

    // A public method for retrieving the base area of cylinder
    // use superclass method getArea() to get the base area
    public double getAreaParent() {
        return super.getArea();
    }

    /** * Return a self-descriptive string of this instance in the form of
     * Cylinder: subclass of Circle[radius=?,color=?] height=? base area=? volume=? surface area=?
     * use super class toString to add Circle[radius=?,color=?]
     */
    @Override
    public String toString() { // di dalam kelas Cylinder
        return "Cylinder: subclass of " + super.toString() // menggunakan toString() milik Circle
                + " height=" + height
                + " base area=" + super.getArea()
                + " volume=" + getVolume()
                + " surface area=" + getArea();
    }
}

