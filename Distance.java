public class Distance{
public static void main(String[]args){

Distanceoverloading obj1 =new Distanceoverloading();
obj1.dispoints(50,50,100,120);
obj1.dispoints(10,15);
obj1.dispoints();
}
}
 class Distanceoverloading {
 public void dispoints(int x1,int y1,int x2,int y2){
System.out.println("first point coordinates:"+x1+" "+y1);
System.out.println("second point coordiantes :"+x2+" "+y2);
int dx=x2-x1;
int dy=y2-y1;
int a=dx*dx;
int b=dy*dy;
int c=a+b;
System.out.println("DISTANCE BETWEEN TWO POINTS IS "+Math.sqrt(c));
}
public void dispoints(int x1, int y1){
int x2=20,y2=30;
System.out.println("first point coordinates:"+x1+" "+y1);
System.out.println("second point coordiantes :"+x2+" "+y2);
int dx=x2-x1;
int dy=y2-y1;
int a=dx*dx;
int b=dy*dy;
int c=a+b;
System.out.println("DISTANCE BETWEEN TWO POINTS IS :"+Math.sqrt(c));
}
public void dispoints() {
int x1=10,y1=30,x2=50,y2=60;
System.out.println("first point coordinates:"+x1+" "+y1);
System.out.println("second point coordiantes :"+x2+" "+y2);
int dx=x2-x1;
int dy=y2-y1;
int a=dx*dx;
int b=dy*dy;
int c=a+b;
System.out.println("DISTANCE BETWEEN TWO POINTS IS :"+Math.sqrt(c));
}
}