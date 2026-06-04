import java.util.*;
class TwoDarray{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
int arr[][]=new int[3][4];
Math.random();
for(int i=0;i<3;i++){
    for(int j=0;j<4;j++){

    
    arr[i][j]=(int)(Math.random()*10);
    System.out.print(arr[i][j]+" ");
}
System.out.println();
}
for(int[] n:arr){
    for(int m:n){
        System.out.print(m+" ");
    }
    System.out.println();
}
    }
}