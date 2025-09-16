package com.deep;

public class coutnnum {
    public static void main(String[] args) {
        int num=234333;
        int count=0;
        while(num>0){
        int rem=num%10;
        if(rem==3){
           count++;
        }
        num=num/10;
        }
        System.out.println(count);
    }
}
