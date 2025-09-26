package AssignmentNo2;

public class SETAQ1 {
	// Point.java
	class Point {
	    protected int x, y;

	    Point() {
	        x = y = 0;
	    }

	    Point(int x, int y) {
	        this.x = x;
	        this.y = y;
	    }

	    public void display() {
	        System.out.println("Point: (" + x + ", " + y + ")");
	    }
	}

	class ColorPoint extends Point {
	    private String color;

	    ColorPoint(int x, int y, String color) {
	        super(x, y);
	        this.color = color;
	    }

	    public void display() {
	        System.out.println("ColorPoint: (" + x + ", " + y + "), Color: " + color);
	    }
	}

	class Point3D extends Point {
	    private int z;

	    Point3D(int x, int y, int z) {
	        super(x, y);
	        this.z = z;
	    }

	    public void display() {
	        System.out.println("Point3D: (" + x + ", " + y + ", " + z + ")");
	    }
	}

}
