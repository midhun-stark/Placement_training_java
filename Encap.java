package placement_training_oops;
class Bank{
	private double balance;
	void deposit(double amount) {
		if(amount>0) {
			balance+=amount;
			System.out.println("Deposit successfull");
			System.out.println("Balance: "+balance);
		}
		else {
			System.out.println("Invalid Transaction");
		}
	}
	void withdraw(double amount) {
		if(amount>0) {
			balance-=amount;
			System.out.println("Withdraw successfull");
			System.out.println("Balance: "+balance);
		}
		else {
			System.out.println("Insufficient balance");
		}
	}
	public double getBalance(){
		return balance;
	}
	
}

public class Encap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub 
		//Encapsulation means hiding data in private variables and accessing and modifying the data in public methods.
        //four pillars of oops abstraction, encapsulation, inheritance and polymorphism.
		Bank b=new Bank();
		b.deposit(5000.00);
		b.withdraw(1000.00);
		System.out.println("Showing balance: "+b.getBalance());
		
		
		
		
	}

}
