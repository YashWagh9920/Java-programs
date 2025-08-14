import java.util.Scanner;
class Area{
int length ,breadth,side;
double radius;
public static void main(String[] args)
 {Area a1= new Area(10,30);
 Area a2= new Area(7);
  Area a3= new Area();
 }
Area()
  {Scanner a= new Scanner(System.in);
   System.out.print("Enter radius= ");
    radius= a.nextDouble();
System.out.println("radius :"+radius);
   System.out.println("Area of circle= "+3.14*radius*radius);
   System.out.println();
  }

 Area(int l, int b)
 {
  length= l;
  breadth= b;
System.out.println("length :"+l);
System.out.println("breadth :"+b);
  System.out.println("Area of rectangle= "+l*b);
  System.out.println();
 }
 
 Area(int s)
 {
  side= s;
  System.out.println("Side= "+side);
  System.out.println("Area of square= "+side*side);
  System.out.println();
 }
}

