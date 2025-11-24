package bank_project;

import java.util.Scanner;
import com.bankproj.model.Account;

public class BankOperations {
    private final Scanner sc = new Scanner(System.in);
    private final Account ac = new Account();

    public void createAccount() {
        System.out.println("\n...Welcome to SBI...");
        System.out.println("Please fill all the details carefully to create your account.\n");

        System.out.print("Enter CustomerId: ");
        ac.setCustomerId(sc.nextInt());
        sc.nextLine(); // consume newline

        System.out.print("Enter Account Number: ");
        ac.setAccountNo(sc.nextLong());
        sc.nextLine();

        System.out.print("Enter Mobile Number: ");
        ac.setContact(sc.nextLong());
        sc.nextLine();

        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();
        ac.setCustomerName(name);

        System.out.print("Enter Address: ");
        String addr = sc.nextLine();
        ac.setCustomerAddress(addr);

        System.out.print("Enter PAN Number: ");
        String pan = sc.nextLine();
        ac.setPANNo(pan);

        System.out.println("Minimum Amount to be deposited is Rs.500/-.");
        while (true) {
            System.out.print("Enter initial deposit amount: ");
            double amt = sc.nextDouble();
            if (amt >= 500) {
                ac.setAmount(amt);
                break;
            } else {
                System.out.println("Enter the amount more than Rs.500");
            }
        }
        System.out.println("Account Created Successfully...");
    }

    // show account details
    public void showAccountDetails() {
        System.out.print("Enter your Customer ID: ");
        int cId = sc.nextInt();
        if (cId == ac.getCustomerId()) {
            System.out.println("Customer Account Number: " + ac.getAccountNo());
            System.out.println("Name of Customer: " + ac.getCustomerName());
            System.out.println("Customer Address: " + ac.getCustomerAddress());
            System.out.println("Customer Mobile Number: " + ac.getContact());
            System.out.println("Customer PAN Number: " + ac.getPANNo());
        } else {
            System.out.println("Customer ID does not match.");
        }
    }

    // deposit
    public void depositAmount() {
        System.out.print("Enter your Customer ID: ");
        int cId = sc.nextInt();
        if (cId == ac.getCustomerId()) {
            System.out.print("Enter the Amount to be deposited: ");
            double amt = sc.nextDouble();
            double amt_dep = ac.getAmount() + amt;
            ac.setAmount(amt_dep);
            System.out.println("Amount Deposited Successfully....");
            System.out.println("Your current Balance is : " + ac.getAmount());
        } else {
            System.out.println("Customer ID does not match.");
        }
    }

    // withdraw
    public void withdrawAmount() {
        System.out.print("Enter your Customer ID: ");
        int cId = sc.nextInt();
        if (cId == ac.getCustomerId()) {
            System.out.print("Enter the Amount to be withdrawn: ");
            double amt = sc.nextDouble();
            if (ac.getAmount() > 0) {
                if (amt <= ac.getAmount()) {
                    double amt_with = ac.getAmount() - amt;
                    ac.setAmount(amt_with);
                    System.out.println("Please collect your cash....");
                } else {
                    System.out.println("Insufficient Funds...");
                }
            } else {
                System.out.println("Insufficient Funds...");
            }
            System.out.println("Your current Balance is : " + ac.getAmount());
        } else {
            System.out.println("Customer ID does not match.");
        }
    }

    // balance check
    public void balanceCheck() {
        System.out.print("Enter your Customer ID: ");
        int cId = sc.nextInt();
        if (cId == ac.getCustomerId()) {
            System.out.println("Customer Name: " + ac.getCustomerName());
            System.out.println("Customer Account Number: " + ac.getAccountNo());
            System.out.println("Current Balance is: " + ac.getAmount());
        } else {
            System.out.println("Customer ID does not match.");
        }
    }
}