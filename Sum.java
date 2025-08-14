
import java.util.Scanner ;
public class Temp {
public static void main(String[] args) {
Scanner a= new Scanner(System.in);
int cel, fah;
System.out.print("enter the temprature in celcius
:");
cel=a.nextInt();
fah=9/5*cel+32;
System.out.println("the given temprature in
fahrenheit is "+fah);
}
}
