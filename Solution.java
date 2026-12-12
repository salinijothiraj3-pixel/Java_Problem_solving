import java.util.*;
public class Solution{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();
        int age=sc.nextInt();
        System.out.println("name is:"+name);
        System.out.println("age is:"+age);
    }
}

//Maximum subarray

import java.util.*;
public class Solution{
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter a size:");
       int n=sc.nextInt();
       
       int[] arr=new int[n];
       System.out.println("Enter a element:");
       for(int i=0;i<n;i++) {
        arr[i]=sc.nextInt();
       }
       int maxSum=arr[0];
       int currentSum=arr[0];
       for(int i=1;i<n;i++){
        currentSum=Math.max(arr[i],currentSum+arr[i]);
        maxSum=Math.max(maxSum,currentSum);
       }
       System.out.println(maxSum);
    }
}

//Reverse an array

import java.util.Scanner;
public class Solution{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Size :");
        int n=sc.nextInt();
        
        int[] arr=new int[n];
        System.out.println("Enter a element: ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int start=0,end=n-1;
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
        System.out.println("Reversed Array : ");
        for(int num:arr)
         System.out.print(num +" ");
    }
}

//

import java.util.Scanner;
public class Solution{
    public static void main(String[] args){
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int[] arr=new int[n];
      for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
      }
      for(int i=n/2;i>=0;i--){
        for(int j=n/2;j<n;j++){
           if(arr[i]>=0 && arr[j]<0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                break;
        }
        }
      }
      for(int i=0;i<n;i++){
         System.out.print(arr[i]+" ");
      }
     
    }
}

import java.util.Scanner;
public class Solution{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        for(int i=0;i<str.length();i++){
            char ch1=str.charAt(i);
            int count=0;
            for(int j=0;j<i;j++){
                
                char ch2=str.charAt(j);
                if(ch1==ch2){
                    count++;
                    break;
                }
                 
            }
            if(count==0){
                System.out.print(ch1);
             }
        }
       
        }
}

import java.util.Scanner;
public class Solution{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[][] arr=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
            arr[i][j]=sc.nextInt();
            }
        }
          int tar=sc.nextInt();
          boolean key=false;
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr.length;col++){
                if(arr[row][col]==tar){
                   key=true;
                   break;
                }
        }
        if(key){
                    break;
            }
        }
            System.out.print(key);
    }
}

import java.util.Scanner;
public class Solution{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        String[] str=new String[n];
        for(int i=0;i<n;i++){
            str[i]=sc.nextLine();
        }
        String ans="";
        for(int i=0;i<str[0].length();i++){
            char ch=str[0].charAt(i);
            boolean equal=true;
        
        for(int j=0;j<n;j++){
            if(i>=str[j].length() || str[j].charAt(i)!=ch){
                equal=false;
                break;
            }
        }
        if(equal){
            ans=ans+ch;
        }
        else{
            break;
        }
        }
        System.out.print("\""+ans+"\"");
    }
}

import java.util.Scanner;
public class Solution{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str1=sc.nextLine();
        int n=sc.nextInt();
        String[] str=new String[n];
        for(int i=0;i<n;i++){
         str[i]=sc.nextLine();
        }
        String sum=" ";
        for(int i=0;i<str1.length();i++){
          char ch=str1.charAt(i);
        for(int j=0;j<str[j].length();j++){
            char ch1=str[i].charAt(j);
            if(ch==ch1){
                sum=sum+ch1;
                break;
            }
        }
        }
        if(sum.equals(str)){
            System.out.print("true");
        }
        else{
            System.out.print("false");
        }
    }
}
//Maximum row sum and maximum column sum

import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int m=sc.nextInt();
	int[][] arr=new int[n][m];
	for(int i=0;i<n;i++){
	    for(int j=0;j<m;j++){
	        arr[i][j]=sc.nextInt();
	    }
	}
	int maxrow=Integer.MIN_VALUE;
	for(int i=0;i<n;i++){
	    int rowsum=0;
	  for(int j=0;j<m;j++){
	      rowsum=rowsum+arr[i][j];
	      if(rowsum>maxrow){
	          maxrow=rowsum;
	      }
	  }  
	}
	int maxcol=Integer.MIN_VALUE;
	for(int i=0;i<m;i++){
	    int colsum=0;
	  for(int j=0;j<n;j++){
	      colsum=colsum+arr[j][i];
	      if(colsum>maxcol){
	          maxcol=colsum;
	      }
	  }  
	}
	int sum=maxrow+maxcol;
	System.out.print(sum);
	
	}
}
    
