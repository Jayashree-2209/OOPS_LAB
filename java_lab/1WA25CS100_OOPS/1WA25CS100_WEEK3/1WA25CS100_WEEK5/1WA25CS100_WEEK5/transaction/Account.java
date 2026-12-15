
package transaction;
public class Account{
private int accountnumber;
private double balance;
}
public Account(int accountnumber,double balance){
this.accountnumber=accountnumber;
this.balance=double balance;
}
public void deposit(double amount){
if (amount>0){
balance+=amount;
System.out.println("Amount deposited is Rs."+amount);
}
else{
System.out.println("Invalid account number")
}
}
public void withdraw(double amount){
if(amount<0){
System.out.println("Invalid amount");
}
else if (amount<=balance){
balance-=amount;
System.out.println("Amount withdrawed is Rs."+amount);
}
else{
System.out.println("Balance is insufficient");
}
public int getaccountnumber(){
return accountnumber;
}
public int getbalance(){
return balance;
}
}