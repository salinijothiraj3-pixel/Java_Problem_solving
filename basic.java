import java.util.Scanner;
class emc{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        if(num1==num2){
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }
    }
}


import java.util.Scanner;
class emc{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        
        String RCB="Win";
        
        if(RCB.equals("Win")){
            System.out.print("ee sala cup nambdhey");
        }
        else{
            System.out.print("cup illa");
        }
    }
}



import java.util.Scanner;
class emc{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        
        String meghana=sc.nextLine();
        if(meghana.equals("dead")){
            System.out.print("Surya meets Ramya");
        }
        else{
            System.out.print("Surya weds Meghna");
        }
    }
}

import java.util.Scanner;
public class mark{
    public static void main (String[]args){
        Scanner sc=new Scanner(System.in);
        String Name=sc.nextLine();
        double Score=sc.nextDouble();
        sc.nextLine();
        String Department=sc.nextLine();
        System.out.println("My name is Salini");
         System.out.println("my score is"+Score/10+"/10");
          System.out.print("my department is ECe");
    }
}


import java.util.Scanner;
public class ProductSum{
    public static void main (String[]args){
        Scanner sc=new Scanner(System.in);
        int a=10;
        int b=20;
        int c=10;
        int d=a*b*c;
        int e=a+b+c;
        System.out.print(d/e);
    }
}

import java.util.Scanner;
public class Sum{
    public static void main (String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.print(a+b);
    }
}

import java.util.Scanner;
public class UserName{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String name=sc.next();
    System.out.print("Name:"+name);
    }
}

import java.util.Scanner;
public class emc{
    public static void main(String[] args){
      
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt(); 
    int[] arr=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    for(int i=1;i<=n;i++){
      for(int j=1;j<=i;j++){
        System.out.print("*");
      }
      System.out.println();
    }
    
    }
}

public class emc{
    int apple=10;
    int apple_count=5;
   
    void total_money(){
        System.out.print(apple*apple_count);
    }

    public static void main(String[] args){
     emc obj=new emc();
     obj.total_money();
    }
}


public class emc{
    void sum(int a,int b){
            System.out.print(a+b);
    }
    public static void main(String[] args){
        emc obj=new emc();
        obj.sum(10,20);
       
    }
}


import java.util.Scanner;
public class emc{
    String passorfail(int mark){
       if(mark>50){
        return "pass";
       }
       else{
        return "fail";
       }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int total_mark=sc.nextInt();
        emc obj=new emc();
       String res= obj.passorfail(total_mark);
       System.out.print(res);
    }
}