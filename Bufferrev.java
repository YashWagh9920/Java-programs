import java.util.Scanner ;
public class Bufferrev{
public static void main(String[]args){
Scanner a =new Scanner(System.in);
System.out.println("enter the sentence to be reversed");
String str1=a.nextLine();
StringBuffer sb1= new StringBuffer(str1);
System.out.println("the reverse of given sentence is : "+sb1.reverse());
System.out.println("the length of  given sentence is :"+sb1.length());
System.out.println("enter the second sentence to be reversed");
String str2=a.nextLine();
StringBuffer sb2= new StringBuffer(str2);
System.out.println("the reverse of given sentence is :"+sb2.reverse());
System.out.println("the length of  given sentence is :"+sb2.length());
System.out.println("the sentence after appending is :"+sb1.reverse().append(sb2.reverse()));
}
}

