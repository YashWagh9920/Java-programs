import java.util.Vector ;
import java.util.Scanner; 
public class Vectormth{
public static void main(String[]args){
Scanner a=new Scanner(System.in);
Vector<String>exp=new Vector<String>();
System.out.println("Enter the four strings :");
String st1=a.nextLine();
String st2=a.nextLine();
String st3=a.nextLine();
String st4=a.nextLine();
exp.add(st1);
exp.add(st2);
exp.add(st3);
exp.add(st4);
System.out.println("the vector is as shown below :");
System.out.print("\t"+exp);
System.out.println();
System.out.println("enter the position where element is to be deleted");
int b=a.nextInt();
exp.remove(b);
System.out.println("the vector after removing the element is as shown below :");
System.out.print("\t"+exp);
System.out.println();
System.out.println("enter the position where string is to be inserted ");
int c=a.nextInt();
a.nextLine();
System.out.println("enter the string to be added :");
String st5=a.nextLine();
exp.insertElementAt(st5,c);
System.out.println("the vector after inserting the element is :");
System.out.print("\t"+exp);
}
}




