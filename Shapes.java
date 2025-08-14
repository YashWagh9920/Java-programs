import java.util.Scanner;
abstract class Area{
int a ,b ;
abstract public void area();
}
class Rectangle extends Area {
public void area(){
Scanner s =new Scanner(System.in);
System.out.println("**RECTANGLE**");
System.out.println("enter length:");
a=s.nextInt();
System.out.println("enter breadth:");
b=s.nextInt();
System.out.println("area of rectangle :"+a*b);
System.out.println();
}
}
class Triangle extends Area {
public void area(){
Scanner s =new Scanner(System.in);
System.out.println("**TRIANGLE**");
System.out.println("enter height:");
a=s.nextInt();
System.out.println("enter base:");
b=s.nextInt();
System.out.println("area of triangle :"+0.5*a*b);
System.out.println();
}
}
class Circle extends Area {
public void area(){
Scanner s =new Scanner(System.in);
System.out.println("**CIRLCE**");
System.out.println("enter radius:");
a=s.nextInt();
System.out.println("area of circle :"+3.14*a*a);
System.out.println();
}
}
class Shapes{
public static void main (String[]args){
Rectangle r =new Rectangle();
r.area();
Triangle t=new Triangle();
t.area();
Circle c =new Circle();
c.area();
}
}

