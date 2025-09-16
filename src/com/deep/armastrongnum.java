package com.deep;

import java.util.Arrays;
import java.util.Scanner;

public class armastrongnum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        for(int i=0;i<=1000;i++){
            if(fun(i)){
                System.out.println(i+ " "+fun(i));
            }
        }

    }
    static boolean fun(int n) {
        int original = n;
        int sum = 0;
        while (n>0){
            int rem=n%10;
            n=n/10;
            sum=sum+rem*rem*rem;

        }
        return sum==original;
    }
}
