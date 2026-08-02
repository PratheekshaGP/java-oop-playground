package encapsulation;

public class Main {
    public static void main(String[] args){
        BankAccount account=new BankAccount("Rahul",50000);
        account.setBalance(-4000);
        System.out.println();
        System.out.println();
        account.displayAccount();
    }
}
