package reports;
import transaction.Account;
public class Transactionreport{
public void generateReport(Account acc){
System.out.println("---Transaction details---");
System.out.println("Account number:"+acc.getaccountnumber());
System.out.println("Current balance:"+acc.getbalance());
}
}