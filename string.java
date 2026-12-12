//cocubes problem

import java.util.*;
public class string{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        sc.nextLine();
        String str1=sc.nextLine();
        String str2=sc.nextLine();
        String res=".java";
        if(str1.contains(res) && str2.contains(res)){
            System.out.print("2");
        }
        else if(str1.contains(res)){
            System.out.print("1");
        }
        else if(str2.contains(res)){
            System.out.print("-1");
        }
        else{
            System.out.print("0");
        }
    }
}

