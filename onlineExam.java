import java.util.Scanner;

public class onlineExam{
static String username="admin";
static String password="1234";
public static void main(String[] args){
Scanner sc=new Scanner(System.in);

System.out.println("===online Examination system===");
System.out.print("Enter Username:");
String user=sc.nextLine();
System.out.print("Enter Password:");
String pass=sc.nextLine();

if(user.equals(username) && pass.equals(password)){
System.out.println("Login Successfully!");

int score=0;
System.out.println("Question 1");
System.out.println("Java is:");
System.out.println("1.Language");
System.out.println("2.Browser");
System.out.println("3.os");
int ans1=sc.nextInt();

if(ans1==1)
score++;

System.out.println("Question 2");
System.out.println("Which keyword is used to create object?");
System.out.println("1.class");
System.out.println("2.new");
System.out.println("3.void");
System.out.println("ans=");
int ans2=sc.nextInt();
if(ans2==2)
score++;

System.out.println("\n Exam Completed");
System.out.println("Your score:"+score+"/2");

System.out.println("Logout Successfully");
}
else{
System.out.println("Invalid Login");
}
sc.close();
}
}
