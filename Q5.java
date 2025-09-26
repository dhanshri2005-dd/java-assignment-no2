package AssignmentNo2;

public class Q5 {
	// Q5.java
	interface Operation {
	    double PI = 3.142;

	    void area();
	    void volume();
	}

	class Circle implements Operation {
	    protected double radius;

	    Circle(double radius) {
	        this.radius = radius;
	    }

	    public void area() {
	        double area = PI * radius * radius;
	        System.out.println("Circle Area: " + area);
	    }

	    public void volume() {
	        System.out.println("Circle has no volume.");
	    }
	}

	class Cylinder extends Circle {

	    private double height;

	    Cylinder(double radius, double height) {
	        super(radius);
	        this.height = height;
	    }

	    public void area() {
	        double surfaceArea = 2 * PI * radius * (radius + height);
	        System.out.println("Cylinder Surface Area: " + surfaceArea);
	    }

	    public void volume() {
	        double vol = PI * radius * radius * height;
	        System.out.println("Cylinder Volume: " + vol);
	    }
	}


}
