package encapsulation;

public class BankAccount {
    private String accountHolder;
    private double balance;
    public BankAccount(String accountHolder,double balance){
        this.accountHolder=accountHolder;
        this.balance=balance;
    }
    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        if(balance<0)
            System.out.println("Invalid balance");
        else {
            this.balance = balance;
            System.out.println("Balance updated");
        }
    }
    public void displayAccount(){
        System.out.println("Account:"+accountHolder);
        System.out.println("Balance:"+balance);
    }
}
