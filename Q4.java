package AssignmentNo2;

import java.security.Permission;

public class Q4 {
	

	
	    String name, city;

	    public void Person(String name, String city) {
	        CapitalString cs = new CapitalString();
	        this.name = cs.capitalize(name);
	        this.city = cs.capitalize(city);
	    }

	    public void display() {
	        System.out.println("Name: " + name + ", City: " + city);
	    }

	    public static void main(String[] args) {
	        Person p = new Permission("john", "mumbai");
	        p.display();  // Output: Name: John, City: Mumbai
	    }
	}
	

