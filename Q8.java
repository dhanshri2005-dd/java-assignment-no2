package AssignmentNo2;

public class Q8 {
	// Q8.java
	interface CreditCardInterface {
	    void viewCreditAmount();
	    void useCard(double amount);
	    void payCredit(double amount);
	    void increaseLimit(double amount);
	}

	class SilverCardCustomer implements CreditCardInterface {
	    protected String name;
	    protected String cardNumber;
	    protected double creditAmount = 0;
	    protected double creditLimit = 50000;

	    SilverCardCustomer(String name, String cardNumber) {
	        this.name = name;
	        this.cardNumber = cardNumber;
	    }

	    public void viewCreditAmount() {
	        System.out.println(name + "'s Credit Used: " + creditAmount + ", Limit: " + creditLimit);
	    }

	    public void useCard(double amount) {
	        if (creditAmount + amount <= creditLimit) {
	            creditAmount += amount;
	            System.out.println("Transaction Successful. Used: " + amount);
	        } else {
	            System.out.println("Transaction Failed. Limit exceeded.");
	        }
	    }

	    public void payCredit(double amount) {
	        if (amount <= creditAmount) {
	            creditAmount -= amount;
	            System.out.println("Payment Successful. Paid: " + amount);
	        } else {
	            System.out.println("Payment exceeds credit amount.");
	        }
	    }

	    public void increaseLimit(double amount) {
	        System.out.println("Silver card users can't increase limit.");
	    }
	}

	class GoldCardCustomer extends SilverCardCustomer {
	    private int increaseCount = 0;

	    GoldCardCustomer(String name, String cardNumber) {
	        super(name, cardNumber);
	        this.creditLimit = 100000;
	    }

	    @Override
	    public void increaseLimit(double amount) {
	        if (increaseCount < 3 && amount <= 5000) {
	            creditLimit += amount;
	            increaseCount++;
	            System.out.println("Credit limit increased by " + amount + ". New limit: " + creditLimit);
	        } else {
	            System.out.println("Limit increase failed. Max 3 times, 5000 each allowed.");
	        }
	    }
	}
}


	