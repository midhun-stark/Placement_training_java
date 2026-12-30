package placement_training_oops;
class BankAccount{
	long acc_no;
	String ifsc_code;
	double balance;
	BankAccount(long acc_no, String ifsc_code, double balance){
		this.acc_no=acc_no;
		this.ifsc_code=ifsc_code;
		this.balance=balance;
	}
}
class SavingsAccount extends BankAccount{
	double intrest_rate;
	SavingsAccount(long acc_no, String ifsc_code, double balance, float intrest_rate){
		super(acc_no,ifsc_code,balance);
		this.intrest_rate=intrest_rate;
	}
	void display() {
		System.out.println(acc_no);
		System.out.println(ifsc_code);
		System.out.println(balance);
		System.out.println(intrest_rate);
	}
}
public class Bank_acc_super_cons {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount bac=new BankAccount(780808099,"INDBK001",500.00);
		SavingsAccount sac=new SavingsAccount(780808099,"INDBK001",500.00,2);
		sac.display();
		

	}

}
