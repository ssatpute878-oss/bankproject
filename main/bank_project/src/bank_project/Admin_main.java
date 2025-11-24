package bank_project;

	import java.util.*;
	public class Admin_main {
	public static void main(String[] args) 
	{
	int choice;
	@SuppressWarnings("resource")
	Scanner sc = new Scanner(System.in);
	BankOperations op = new BankOperations();
	do
	{
	System.out.print("\n0.Exit\n1.Create Account\n2.Balance Check\n3.ShowAccount Details\n4.Deposit\n5.Withdrawl");
	System.out.print("\nEnter any choice from above options: ");
	choice = sc.nextInt();
	switch(choice)
	{
	case 0: //For Exit
	break;
	case 1: //For Account Opening
	op.createAccount();
	break;
	case 2: //For Balance Checking
	op.balanceCheck();
	break;
	case 3: //For Account Details
	op.showAccountDetails();
	break;
	case 4: //For Amount Deposit
	op.depositAmount();
	break;
	case 5: //For Amount Withdrawal
	op.withdrawaAmount();
	break;
	}
	}while(choice!=0);

} 
	}
