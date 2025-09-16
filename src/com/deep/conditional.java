package com.deep;

import java.util.Scanner;

import static java.lang.Math.max;

public class conditional {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

//        if(a>b && a>c){
//            System.out.println("a is gretest");
//        }
//        else if(b>a&&b>c){
//            System.out.println("b is greatest");
//        }
//        else{
//            System.out.println("c is largest");
//        }
        int max= Math.max(c, max(a,b));
        System.out.println(max);
//        if (c > max) {
//            max=c;
//            System.out.println("mac is "+max);
//        }

    }
}
