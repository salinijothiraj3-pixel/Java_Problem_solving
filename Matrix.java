//Matrix Addition

import java.util.Scanner;
public class Matrix{
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int r=sc.nextInt();
    int c=sc.nextInt();
    int[][] a=new int[r][c];
    int[][] b=new int[r][c];
    for(int i=0;i<r;i++)
    for(int j=0;j<c;j++)
    a[i][j]=sc.nextInt();
    for(int i=0;i<r;i++)
    for(int j=0;j<c;j++)
    b[i][j]=sc.nextInt();
    for(int i=0;i<r;i++){
    for(int j=0;j<c;j++){
        System.out.print(a[i][j]+b[i][j]+"");
        System.out.println();
    }
    }

}
} 


//matrix multiplication

import java.util.Scanner;
public class Matrix{
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int r1=sc.nextInt(),c1=sc.nextInt();
    int r2=sc.nextInt(),c2=sc.nextInt();
    int[][] a=new int[r1][c1];
    int[][] b=new int[r2][c2];
    for(int i=0;i<r1;i++)
    for(int j=0;j<c1;j++)
    a[i][j]=sc.nextInt();
    for(int i=0;i<r2;i++)
    for(int j=0;j<c2;j++)
    b[i][j]=sc.nextInt();
    int[][] res=new int[r1][c2];
     for(int i=0;i<r1;i++)
    for(int j=0;j<c2;j++)
    for(int k=0;k<c1;k++)
    res[i][j] +=a[i][k]+b[k][j];
      for(int i=0;i<r1;i++){ 
    for(int j=0;j<c2;j++)
    System.out.print(res[i][j]+" ");
     System.out.println();}
}}


//transpose of matrix

import java.util.Scanner;
public class Matrix{
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int r=sc.nextInt();
    int c=sc.nextInt();
    int[][] a=new int[r][c];
    int[][] t=new int[c][r];
    for(int i=0;i<r;i++)
    for(int j=0;j<c;j++)
    a[i][j]=sc.nextInt();
      for(int i=0;i<r;i++)
    for(int j=0;j<c;j++)
    t[j][i]=a[i][j];
      for(int i=0;i<r;i++){ 
    for(int j=0;j<c;j++)
    System.out.print(t[i][j]+" ");
    System.out.println();
    }
}}


//search element in matrix

import java.util.Scanner;
public class Matrix{
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int r=sc.nextInt();
    int c=sc.nextInt();
    int[][] a=new int[r][c];
   
    for(int i=0;i<r;i++)
    for(int j=0;j<c;j++)
    a[i][j]=sc.nextInt();
    int k=sc.nextInt();
     for(int i=0;i<r;i++){ 
    for(int j=0;j<c;j++){ 
        if(a[i][j]==k){
            System.out.print("Found element at"+i+","+j);
            break;        }
    }
     }}}



    //Max and Min in matrix

    import java.util.Scanner;
public class Matrix{
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int r=sc.nextInt();
    int c=sc.nextInt();
    int[][] a=new int[r][c];
   
    for(int i=0;i<r;i++)
    for(int j=0;j<c;j++)
    a[i][j]=sc.nextInt();
    int max=a[0][0],min=a[0][0];
    for(int i=0;i<r;i++)
    for(int j=0;j<c;j++){
        if(a[i][j]>max)
        max=a[i][j];
        if(a[i][j]<min)
        min=a[i][j];

    }
    System.out.print(max+" "+min);
}}

//row with maximum sum


import java.util.Scanner;
public class Matrix{
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int r=sc.nextInt();
    int c=sc.nextInt();
    int[][] a=new int[r][c];
   
    for(int i=0;i<r;i++)
    for(int j=0;j<c;j++)
    a[i][j]=sc.nextInt();
    int maxsum=Integer.MIN_VALUE,index=0;
    for(int i=0;i<r;i++){
        int sum=0;
    for(int j=0;j<c;j++)
    sum+=a[i][j];
    if (sum>maxsum){
        maxsum=sum;
        index=i;
    }

    }
    System.out.print(index);
}}

//identity matrix
import java.util.Scanner;
public class Matrix{
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    
    int[][] a=new int[n][n];
   
    for(int i=0;i<n;i++)
    for(int j=0;j<n;j++)
    a[i][j]=sc.nextInt();

    boolean identity=true;
     for(int i=0;i<n;i++)
    for(int j=0;j<n;j++)
    if((i==j && a[i][j]!=1)||(i!=j && a[i][j]!=0))
    identity =false;
    System.out.print(identity);
}}


//symmetric matrix

import java.util.Scanner;
public class Matrix{
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    
    int[][] a=new int[n][n];
   
    for(int i=0;i<n;i++)
    for(int j=0;j<n;j++)
    a[i][j]=sc.nextInt();

    boolean symmetric=true;
     for(int i=0;i<n;i++)
    for(int j=0;j<n;j++)
    if( a[i][j]!=a[j][i])
    symmetric =false;
    System.out.print(symmetric);
}}


//rotate matrix

import java.util.Scanner;
public class Matrix{
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    
    int[][] a=new int[n][n];
   
    for(int i=0;i<n;i++)
    for(int j=0;j<n;j++)
    a[i][j]=sc.nextInt();
    for(int i=0;i<n;i++)
    for(int j=0;j<n;j++){
        int temp=a[i][j];
        a[i][j]=a[j][i];
        a[j][i]=temp;

    }
    for(int i=0;i<n;i++){
    for(int j=n-1;j>=0;j--)
    System.out.print(a[i][j]+" ");
    }}
    }

   //diagonal sum


  import java.util.Scanner;
public class Matrix{
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    
    int[][] a=new int[n][n];
   
    for(int i=0;i<n;i++)
    for(int j=0;j<n;j++)
    a[i][j]=sc.nextInt();
    int sum=0;
    for(int i=0;i<n;i++)
    sum+=a[i][i];
    System.out.print(sum);
}}
    
