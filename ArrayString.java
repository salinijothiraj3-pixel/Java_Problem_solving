import java.util.Scanner;
public class Array{
    public static void main(String[]args){
        int[] Marks=new int[6];
        Scanner sc=new Scanner(System.in);
        Marks[0]=sc.nextInt();
        Marks[1]=sc.nextInt();
        Marks[2]=sc.nextInt();
        Marks[3]=sc.nextInt();
        Marks[4]=sc.nextInt();
        Marks[5]=sc.nextInt();
        System.out.print(Marks[0]+Marks[1]+Marks[2]+Marks[3]+Marks[4]+Marks[5]);
    }
}


import java.util.Scanner;
public class Array{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] marks=new int[5];
        for(int i=0;i<5;i++){
            marks[i]=sc.nextInt();
        }
        for(int i=0;i<5;i++){
            System.out.println(marks[i]);
        }
    }
}


import java.util.Arrays;
public class AnagramCheck{
    public static void main(String[]args){
        String S1="listen";
        String S2="silent";
        char[]a1=S1.toCharArray();
        char[]a2=S2.toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        if(Arrays.equals(a1,a2))
        System.out.println("Anagram");
        else
        System.out.println("Not Anagram");
    }
}

import java.util.Scanner;
public class ArrayInputOutput {
   public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     int n = sc.nextInt();
     int[] arr = new int[n];
     System.out.print("Enter "+n+ " element");
     for (int i=0; i<n; i++) {
        arr[i] = sc.nextInt();
        }
         for (int i=0; i<n; i++) {
             
        System.out.print(arr[i]+"");

        }
        
     sc.close(); 
}
}

import java.util.Scanner;
import java.util.Arrays;
public class BinarySearch{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int[] arr = new int[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int key=sc.nextInt();
        int low=0,high=arr.length-1;
        int index=-1;
        while(low<=high){
                int mid=(low + high)/2;
                if(arr[mid]==key){
                    index=mid;
                    break;
                }
                else if(key<arr[mid]){
                    high=mid-1;
                }
                else{
                    low=mid++;
                }
            }
            if(index!=-1)
              System.out.println("Elements founds at index:"+index);
              else
                System.out.println("Element not found");
                sc.close();
        }
    }


import java.util.Scanner;
class boundary{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt(),c=sc.nextInt();
        int[][]a=new int[r][c];
        for(int i=0;i<r;i++)
        for(int j=0;j<c;j++)
        a[i][j]=sc.nextInt();
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++)
            System.out.print((i==0 || j==0 || i==r-1 ||j==c-1 )? a[i][j]+"":"");
            System.out.println();
        }
    }
}        


import java.util.Scanner;
class columnwise{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt(),c=sc.nextInt();
        int[][]a=new int[r][c];
        for(int i=0;i<r;i++)
        for(int j=0;j<c;j++)
        a[i][j]=sc.nextInt();
        for(int i=0;i<r;i++){
        for(int j=0;j<c;j++)
        System.out.print(a[j][i]+"");
        System.out.println();

        }
    }
}


public class CountVowelsCharacters{
    public static void main(String[]args){
        String str="education";
        int vowels=0,consonants=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            vowels++;
            else
            consonants++;
        }
        System.out.println("Vowels="+vowels);
        System.out.println("Consonants="+consonants);
    }
}


import java.util.Scanner;
public class Details{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        String Name=sc.nextLine();
        int Age=sc.nextInt();
        sc.nextLine();
        String Address=sc.nextLine();
        System.out.println("Name:"+Name);
        System.out.println("Age:"+Age);
        System.out.println("Address:"+Address);  
    }
}

import java.util.Scanner;
class diagonaltraversal{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt(),c=sc.nextInt();
        int[][]a=new int[r][c];
        for(int i=0;i<r;i++)
        for(int j=0;j<c;j++)
        a[i][j]=sc.nextInt();
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(i==j)
        System.out.print(a[i][j]+"");
    }
}
    }}


   public class DuplicateCharacters{
    public static void main(String[]args){
        String str="programming";
        int dcount=0;
        for(int i=0;i<str.length();i++){
            int count=1;
            for(int j=i+1;j<str.length();j++){
              if(str.charAt(i)==str.charAt(j)){
                count++;
                if(count>1 && str.indexOf(str.charAt(i))==i)
                  {
                    dcount++;
                     System.out.println(str.charAt(i));
                     System.out.println(dcount);
                  }
               }
             }
          }
    }
}

import java.util.Scanner;
public class EvenIndex {
    public ststic void main(String[] args){
       Scanner sc=new Sanner(System.in);
       int n=sc.nextInt();
       int[] arr=new int [n];
       for(int i=0;i<n;i++)
       {
        arr[i]=sc.nextInt();
       }
       for(int i=0;i<n;i++){
        if(i%2==0){
            System.out.print(arr[i]+"");
        }
       }
       sc.close();
    }
}


import java.util.Scanner;
public class EvenOddCount {
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int[] arr=new int[n];
       for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
       } 
       int evenCount=0,oddCount=0;
       for(int i=1;i<n;i++){
        if(arr[i]%2==0){
          evenCount++;
        }
        else{
            oddCount++;
        }
       }
       System.out.println("Number of even element="+evenCount);
       System.out.println("Number of odd element="+oddCount);
       sc.close();
    }
}

import java.util.Scanner;
public class LinearSearch{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[5];
        System.out.println("Enter 5 elements:");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter element to search:");
        int key=sc.nextInt();
        int index=-1;
        for(int i=0; i<arr.length;i++){
            if(arr[i]==key){
                index=i;
                break;
            }
        }
        if(index!=-1)
           System.out.println("Elements found at index:"+index);
        else
           System.out.println("Element not found");
    sc.close();
    }
}


import java.util.Scanner;
class lowertriangle{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][]a=new int[n][n];
        for(int i=0;i<n;i++)
        for(int j=0;j<n;j++)
        a[i][j]=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++)
            System.out.print(j<=i?a[i][j]+"":"0");
            System.out.println();
        }
    }
}        

import java.util.Scanner;
public class MinMaxArray {
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int[] arr=new int[n];
       for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
       } 
       int min=arr[0],max=arr[0];
       for(int i=1;i<n;i++){
        if(arr[i]<min){
           min=arr[i];
        }
        if(arr[i]<max){
           max=arr[i];
        }
       }
       System.out.println("Minimum element="+min);
       System.out.println("Maximum element="+max);
       sc.close();
    }

}

public class MinMaxSecondMinSecondMax{
    public static void main(String[]args){
        int[] arr={12,5,8,20,3,15};
        int min=Integer.MAX_VALUE;
        int secondMin=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        int secondMax=Integer.MIN_VALUE;
        for(int value:arr){
            if(value<min){
                secondMin=min;
                min=value;
            }
            else if(value<secondMin && value!=min){
                secondMin=value;
            }
            if(value > max){
                secondMax = max;
                max = value;
            }
            else if(value>secondMax && value!= max){
                secondMax=value;
                System.out.println("Min="+min);
                System.out.println("Second Min="+secondMin);
                System.out.println("Max="+max);
                System.out.println("Second Max="+secondMax);
            }
        }
    }
}

import java.util.Scanner;

public class OddEvenCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();

       
        if (number % 2 == 0) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }

        scanner.close();
    }
}



class PalindromeRearrange {
    public static void main(String[] args){
        String s="aabb";
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
            int oddCount=0;
            for(int f:freq){
                if(f%2!=0)
                oddCount++;
            }
            System.out.println(oddCount<=1? "Yes":"No");
        }

    }
}

public class PalindromeString{
    public static void main(String[]args){
        String str="madam";
        String rev="";
        for(int i=str.length()-1;i>=0;i--){
            rev+=str.charAt(i);
        }
        if(str.equals(rev))
        System.out.println("Palindrome");
        else
        System.out.println("Not Palindrome");
    }
}

public class RemoveDuplicateCharsSample{
    public static void main(String[]args){
        String str="programming";
        String result="";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            boolean duplicate=false;
            for(int j=0;j<result.length();j++){
                if(ch==result.charAt(j)){
                    duplicate=true;
                    break;
                }}
                if(!duplicate)
                result+=ch;
                System.out.println(result);
            }
        }
    
}

import java.util.Arrays;
public class RemoveDuplicateSorted{
    public static void main(String[]args){
        int[] arr={4,2,4,1,2,3,3};
        Arrays.sort(arr);
        int j=0;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]!=arr[i+1]){
                arr[j++]=arr[i];
            }
        }
        arr[j++]=arr[arr.length-1];
        for(int i=0;i<j;i++){
            System.out.print(arr[i]+" ");
        }
    }
}

public class ReverseArray{
    public static void main(String[]args){
        int[] arr={10,20,30,40,50};
        int start=0;
        int end=arr.length-1;
        while(start<end){
            int temp = arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
            for(int value:arr){
                System.out.println(value+"");
            }
    }
}

public class ReverseString{
    public static void main(String[]args){
        String str="hello";
        String rev="";
        for(int i=str.length()-1;i>=0;i--){
            rev+=str.charAt(i);
        }
        System.out.println(rev);
    }
}

import java.util.Scanner;
class reversetraversal{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt(),c=sc.nextInt();
        int[][]a=new int[r][c];
        for(int i=0;i<r;i++)
        for(int j=0;j<c;j++)
        a[i][j]=sc.nextInt();
        for(int i=r-1;i>=0;i--){
        for(int j=c-1;j>=0;j--)
        System.out.print(a[i][j]+"");
        System.out.println();

        }
    }
}


public class RotateArrayLeft{
     static void reverse(int[]arr,int start,int end){
        while(start<end){
            int temp = arr[end];
            arr[end] = temp;
            start++;
            end--;
        } }
        public static void main(String[]args){
            int[] arr ={1,2,3,4,5};
            int k=2;
            k=k%arr.length;
            reverse(arr,0,k-1);
             reverse(arr,k,arr.length-1);
              reverse(arr,0,arr.length-1);
              for(int value:arr){
                System.out.print(value+"");
              }
        }
     }


public class RotateArrayRight{
     static void reverse(int[]arr,int start,int end){
        while(start<end){
            int temp = arr[end];
            arr[end] = temp;
            start++;
            end--;
        } }
        public static void main(String[]args){
            int[] arr ={1,2,3,4,5};
            int k=2;
            k=k%arr.length;
            reverse(arr,0,arr.length-1);
             reverse(arr,0,k-1);
              reverse(arr,k,arr.length-1);
              for(int value:arr){
                System.out.print(value+"");
              }
        }
     }



import java.util.Scanner;
class rowwise{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt(),c=sc.nextInt();
        int[][]a=new int[r][c];
        for(int i=0;i<r;i++)
        for(int j=0;j<c;j++)
        a[i][j]=sc.nextInt();
        for(int i=0;i<r;i++){
        for(int j=0;j<c;j++)
        System.out.print(a[i][j]+"");
        System.out.println();

        }
    }
}


import java.util.Scanner;
class spiral{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt(),c=sc.nextInt();
        int[][]a=new int[r][c];
        for(int i=0;i<r;i++)
        for(int j=0;j<c;j++)
        a[i][j]=sc.nextInt();
        int top=0,bottom=r-1,left=0,right=c-1;
        while(top<=bottom && left<=right){
            for(int j=left;j<=right;j++)
            System.out.print(a[top][j]+"");
            top++;
             for(int i=top;i<=bottom;i++)
            System.out.print(a[i][top]+"");
            right--;
            if(top<=bottom)
             for(int j=right;j>=left;j--)
            System.out.print(a[bottom][j]+"");
            bottom--;
            if(left<=right)
             for(int i=bottom;i>=top;i--)
            System.out.print(a[i][left]+"");
            left++;
        }
        
    }
}        

import java.util.Scanner;
public class SumAndAverage{
   public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     int n = sc.nextInt();
     int[] arr = new int[n];
     int sum=0;
     for (int i=0; i<n; i++) {
        arr[i] = sc.nextInt();
        sum+=arr[i];}
     double average=(double) sum/n;
        System.out.println("Sum="+sum);
        System.out.println("Average="+average);
     sc.close(); 
}
}

import java.util.*;
public class UpperCase{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Word:");
        String a=sc.next();
        String b=a.next();
        System.out.print("Upercase at the word:"+b);

    }
}

import java.util.Scanner;
class uppertriangle{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][]a=new int[n][n];
        for(int i=0;i<n;i++)
        for(int j=0;j<n;j++)
        a[i][j]=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++)
            System.out.print(j>=i?a[i][j]+"":"0");
            System.out.println();
        }
    }
}      

import java.util.Scanner;
class zigzag{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt(),c=sc.nextInt();
        int[][] a=new int[r][c];
        for(int i=0;i<r;i++)
        for(int j=0;j<c;j++)
        a[i][j]=sc.nextInt();
        for(int i=0;i<r;i++){
            if(i%2==0)
        for(int j=0;j<c;j++)
        System.out.print(a[i][j]+"");
        else
        for(int j=c-1;j>=0;j--)
        System.out.print(a[i][j]+"");

        }
    }
}
//second largest distinct element
import java.util.*;
public class Array{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
       Arrays.sort(arr);
       System.out.print(arr[n-2]);
    }
}

//second smallest distinct element
import java.util.*;
public class Array{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
       Arrays.sort(arr);
       System.out.print(arr[1]);
    }
}

import java.util.Scanner;
public class Array{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            boolean dup=false;
            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    dup=true;
                    break;
                }
            }
            if(dup){
                int count=0;
                for(int k=0;k<arr.length;k++){
                    if(arr[i]==arr[k]){
                        count++;
                    }
                }
                if(count>2){
                    System.out.print(arr[i]);
                    break;
                }
            }
        }
    }
}


