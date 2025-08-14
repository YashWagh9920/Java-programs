import java.util.Scanner;
public class Employee{
String name;
long phonenumber;
int age,salary,presentdays, gross;
public static void main(String[]args){
Employee emp1=new Employee();
 emp1.input();
 emp1.display();
}
public void input(){
Scanner a=new Scanner(System.in);
System.out.println("enter name:");
name=a.nextLine();
System.out.println("enter age:");
age=a.nextInt();
System.out.println("enter base salary :");
salary=a.nextInt();
System.out.println("enter number of present days :");
presentdays=a.nextInt();
System.out.println("enter phone number:");
phonenumber=a.nextLong();
}
public void display(){
salary=salary/30;
gross=presentdays*salary;
System.out.println("** EMPLOYEE DETAILS **");
System.out.println("NAME :"+name);
System.out.println("AGE :"+age);
System.out.println("PHONE NUMBER :"+phonenumber);
System.out.println("NUMBER OF PRESENT DAYS :"+presentdays);
System.out.println("GROSS SALARY :"+gross);
}
}