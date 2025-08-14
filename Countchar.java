import java.util.Scanner;
public class Countchar{
public static void main (String[]args){
String exp ;
Scanner a =new Scanner(System.in);
System.out.println("enter the string");
exp = a.nextLine();
System.out.println("Enter the alphabet whose occurance have to be found :");
String s=a.nextLine();
char alpbet=s.charAt(0);
int count=0;
for (int i =0;i<exp.length();i++)
{
if (exp.charAt(i)==alpbet)
count++;
}
System.out.println("the occurance of character '"+alpbet+"' in the string "+exp+" is "+count);
}
}
