package AssignmentNo2;
import java.util.Scanner;
public class Q3 {
	

	class Employee {
	    int id;
	    String name;
	    double salary;

	    Employee() {
	        id = 0;
	        name = "";
	        salary = 0.0;
	    }

	    void accept(Scanner sc) {
	        System.out.print("Enter ID: ");
	        id = sc.nextInt();
	        sc.nextLine(); // clear buffer
	        System.out.print("Enter Name: ");
	        name = sc.nextLine();
	        System.out.print("Enter Salary: ");
	        salary = sc.nextDouble();
	    }

	    void display() {
	        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
	    }
	}

	class Manager extends Employee {
	    private double bonus;

	    Manager() {
	        bonus = 0.0;
	    }

	    @Override
	    void accept(Scanner sc) {
	        super.accept(sc);
	        System.out.print("Enter Bonus: ");
	        bonus = sc.nextDouble();
	    }

	    @Override
	    void display() {
	        super.display();
	        System.out.println("Bonus: " + bonus);
	        System.out.println("Total Salary: " + (salary + bonus));
	    }

	    double getTotalSalary() {
	        return salary + bonus;
	    }
	

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter number of Managers: ");
	        int n = sc.nextInt();

	        Manager[] mgrs = new Manager[n];
	        Manager maxMgr = null;

	        for (int i = 0; i < n; i++) {
	            mgrs[i] = Q3();
	            System.out.println("\nEnter details for Manager " + (i + 1));
	            mgrs[i].accept(sc);
	            if (maxMgr == null || mgrs[i].getTotalSalary() > maxMgr.getTotalSalary()) {
	                maxMgr = mgrs[i];
	            }
	        }

	        System.out.println("\n--- Manager with Max Total Salary ---");
	        maxMgr.display();
	    }

		private static Manager Q3() {
			// TODO Auto-generated method stub
			return null;
		}
	}
}

	


