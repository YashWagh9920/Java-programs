import java.util.*;
public class Vowel{
public static void main (String[]args){
Scanner a =new Scanner(System.in);
int count1,count2;
count1=count2=0;
System.out.println("enter the string:-");
String str = a.nextLine();
for(int i=0;i<str.length();i++){
if(str.charAt(i)=='a' || str.charAt(i)=='e'|| str.charAt(i)=='i'|| str.charAt(i)=='o' ||str.charAt(i)=='u')
{
count1++;
}
else
{
count2++;
} 
}
System.out.println("number of vowels in string are "+count1);
System.out.println("number of consonants in string are "+count2);
} 
}