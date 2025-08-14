import java.util.Scanner;
public class Reverse{
public static void main (String[]args){
String s1;
String rev="";
char b;
Scanner a =new Scanner(System.in);
System.out.println("enter the string");
s1 = a.nextLine();
for (int i =0;i<s1.length();i++)
{
b=s1.charAt(i);
rev=b+rev;
}
System.out.println("the reverse of the string "+s1+" is "+rev);
}
}
