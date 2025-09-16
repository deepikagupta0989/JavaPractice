package com.deep;

import java.util.Scanner;

public class isprime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
boolean ans=prime(n);
        System.out.println(ans);


    }
    static boolean prime(int n){
      if(n<=0){
          return false;
      }else{
          int c=2;
          while(c*c<=n){
             if(n%c==0){
                 return false;
             }c++;
          }
          return c*c>n;
      }
    }
}
