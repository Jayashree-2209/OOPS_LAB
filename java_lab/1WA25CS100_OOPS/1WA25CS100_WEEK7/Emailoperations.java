import java.util.Scanner;
public class Emailoperations{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter email:");
String email=sc.nextLine();

System.out.println("Length:"+email.length());

email=email.trim();
System.out.println("Trimmed emal:"+email);
int pos=email.indexOf('@');
if(pos!=-1){
String username=email.substring(0,pos);
System.out.println("Username:"+username);
String domain=email.substring(pos+1);
System.out.println("Domain:"+domain);
if (domain.equalsIgnoreCase("bmsce.ac.in")){
System.out.println("Student belongs to bmsce");
}
else{
System.out.println("Student doesn't belong to bmsce");
}
}
else{
System.out.println("Invalid email,@ not found");
}
String lower=email.toLowerCase();
System.out.println("Lowercase"+lower);
System.out.println("Enter prefix:");
String prefix=sc.nextLine();
if(email.startsWith(prefix)){
System.out.println("Email starts with the prefix");
}
else{
System.out.println("Email doesn't start with the prefix");
}
if(email.toLowerCase().endsWith("bmsce.ac.in")){
System.out.println("Email ends with the valid domain");
}
else{
System.out.println("Email doesn't end with the valid domain");
}
String updated=email.replace("bmsce.ac.in","cse.bmsce.ac.in");
System.out.println("Updated Email:"+updated);
System.out.println("Enter a sequence to search:");
String sequence=sc.nextLine();
if(email.contains(sequence)){
System.out.println("Email contains:"+sequence);
}
else{
System.out.println("Email does not contain:"+sequence);
}
System.out.println("Enter another email");
String email2=sc.nextLine().trim();
if(email.equalsIgnoreCase(email2)){
System.out.println("Both emails are same");
}
else{
System.out.println("Both emails are not same");
}
sc.close();
}
}










