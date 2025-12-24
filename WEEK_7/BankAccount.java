package WEEK_7;
import java.util.Scanner;


/**
 * Write a description of class BankAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount
{
    int accountNumber;
    String holderName;
    int balance;
    
    Scanner val=new Scanner(System.in);
    
    public BankAccount(int accNum, String holNam, int bal){
        this.accountNumber=accNum;
        this.holderName=holNam;
        this.balance=bal;
        
    }
    void depositMoney(){
        System.out.println("Enter amount of money you want to deposit: ");
        int depo=val.nextInt();
        val.nextLine();
        
        balance= balance+depo;
        //System.out.println(balance);
        
    }
    
    void withdrawMoney(){
        System.out.println("Enter the amount of money that you want to withdraw");
        int w=val.nextInt();
        val.nextLine();
        
        if (w>balance){
            System.out.println("Not enough balance");
        }
        else{
            balance=balance-w;
            System.out.println("Withdraw complete");
        }
        
    }

    void displayBalance(){
        System.out.println("The total balance is: "+balance);
    }
}