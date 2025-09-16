package com.deep;

public class fibonacci {
    public static void main(String[] args) {
int prev=0;
int current=1;
int n=0;

        System.out.println(prev+" "+current);
        for(int i=2;i<=7;i++){
n=current+prev;
prev=current;
current=n;
            System.out.println(current);
        }
    }

//        int n=7;
//        int a=0;
//        int b=1;
//        int i=2;
//        while(i<=n){
//            int temp=b;
//            b=b+a;
//            a=temp;
//            i++;
//
//        }
//        System.out.println(b);
    }

