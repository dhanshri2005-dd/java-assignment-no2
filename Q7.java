package AssignmentNo2;
import java.util.*;
public class Q7 {
	// Q7.java
	

	abstract class Staff {
	    protected String name, address;

	    Staff(String name, String address) {
	        this.name = name;
	        this.address = address;
	    }

	    abstract double calculateSalary();

	    abstract void display();
	}

	class FullTimeStaff extends Staff {
	    private String department;
	    private double salary;

	    FullTimeStaff(String name, String address, String department, double salary) {
	        super(name, address);
	        this.department = department;
	        this.salary = salary;
	    }

	    double calculateSalary() {
	        double hra = 0.08 * salary;
	        double da = 0.05 * salary;
	        return salary + hra + da;
	    }

	    void display() {
	        System.out.println("Full-Time Staff:");
	        System.out.println("Name: " + name + ", Address: " + address + ", Department: " + department);
	        System.out.println("Total Salary: " + calculateSalary());
	    }
	}

	class PartTimeStaff extends Staff {
	    private int hours;
	    private double rate;

	    PartTimeStaff(String name, String address, int hours, double rate) {
	        super(name, address);
	        this.hours = hours;
	        this.rate = rate;
	    }

	    double calculateSalary() {
	        return hours * rate;
	    }

	    void display() {
	        System.out.println("Part-Time Staff:");
	        System.out.println("Name: " + name + ", Address: " + address + ", Hours: " + hours);
	        System.out.println("Total Salary: " + calculateSalary());
	    }
	}
}


	


