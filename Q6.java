package AssignmentNo2;

public class Q6 {
	// Q6.java
	class EmployeeBase {
	    protected String name;
	    protected double salary;

	    EmployeeBase(String name, double salary) {
	        this.name = name;
	        this.salary = salary;
	    }

	    void display() {
	        System.out.println("Name: " + name);
	        System.out.println("Salary: " + salary);
	    }
	}

	class Developer extends EmployeeBase {
	    protected String projectName;

	    Developer(String name, double salary, String projectName) {
	        super(name, salary);
	        this.projectName = projectName;
	    }

	    @Override
	    void display() {
	        super.display();
	        System.out.println("Project Name: " + projectName);
	    }
	}

	class Programmer extends Developer {
	    private String progLanguage;

	    Programmer(String name, double salary, String projectName, String progLanguage) {
	        super(name, salary, projectName);
	        this.progLanguage = progLanguage;
	    }

	    @Override
	    void display() {
	        super.display();
	        System.out.println("Programming Language: " + progLanguage);
	    }
	}
}


	
