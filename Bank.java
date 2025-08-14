public class Bank{
public static void main(String args[])
{
BankAccount b2=new BankAccount("ROHIT",12345678,"SAVINGS",1000);
b2.deposit(100);
b2.withdraw(100);
b2.display();
}
}
class BankAccount
{
private String name;
private long accno;
private String type;
private double bal;
BankAccount(String n, long accnumber, String t, double b){
name=n;
accno=accnumber;
type=t;
bal=b;
}
public void deposit(int amt){
bal=bal+amt;
System.out.println("Amount deposited: Rs. "+amt);
System.out.println("Balance: Rs. "+bal);
}
public void withdraw(int amt){
if(amt<=bal){
bal = bal - amt;
System.out.println("Amount withdrawn: Rs. "+amt);
System.out.println("Balance: Rs. "+bal);
}
else{
System.out.println("Insufficient Balance");
}
}
public void display(){
System.out.println("--BANK DETAILS--");
System.out.println("Name: "+name);
System.out.println("Balance: Rs. "+bal);
System.out.println("Account type: "+type);
System.out.println("Account number: "+accno);

}
}
