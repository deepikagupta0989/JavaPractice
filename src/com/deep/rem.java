package com.deep;

public class rem {
    public static void main(String[] args) {
        int n=2345631;
       int ans=0;
       while(n>0){
         int  r=n%10;
           n=n/10;
           ans=ans*10+r;
       }
        System.out.println(ans);

    }
}
