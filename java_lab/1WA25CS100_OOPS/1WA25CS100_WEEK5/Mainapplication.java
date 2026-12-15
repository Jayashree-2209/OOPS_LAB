import transaction.Account;
import reports.Transactionreport;
public class Mainapplication{
public static void main(String args[]){
Account acc=new Account(1001,50000);
Transactionreport rep=new Transactionreport();
System.out.println("---Initial account details---");
rep.generateReport(acc);
acc.deposit(2000);
acc.withdraw(1500);
}
}
