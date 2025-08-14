public class Matrixmulti{
public static void main(String[]args){
int a[][]={{4,5,7},{2,7,1},{5,3,9}};
int b[][]={{3,4,8},{5,9,2},{2,8,5}};
int c[][]=new int[3][3];
System.out.println("first matrix");
for(int i=0;i<3;i++){
for(int j=0;j<3;j++){
System.out.print(" "+a[i][j]+" ");
}
System.out.println();
}
System.out.println("second matrix");
for(int i=0;i<3;i++){
for(int j=0;j<3;j++){
System.out.print(" "+b[i][j]+" ");
}
System.out.println();
}
System.out.println("multiplication of matrices:");
for(int i=0;i<3;i++){
for(int j=0;j<3;j++){
c[i][j]=0;
for(int k=0;k<3;k++){
c[i][j]=c[i][j]+a[i][k]*b[k][j];
}
System.out.print(" "+c[i][j]+" ");
}
System.out.println();
}

}
}