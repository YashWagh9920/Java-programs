public class Insertion {
public void display(int arr[]){
System.out.println("array before sorting ");
for(int i=0;i<arr.length;i++){
System.out.print(" "+arr[i]+" ");
}
System.out.println();
}
public void sort(int arr[]){
int swap;
for(int i=0;i<arr.length;i++){
for (int j=i+1;j<arr.length;j++){
if(arr[i]>arr[j]){
swap =arr[i];
arr[i]=arr[j];
arr[j]=swap;
}
}
}
System.out.println("sorted array is ");
for(int i=0;i<arr.length;i++){
System.out.print(" "+arr[i]+" ");
}
}
public static void main(String args[]){
int arr[]={47,68,37,89,5};
Insertion a= new Insertion();
a.display(arr);
a.sort(arr);
}
}