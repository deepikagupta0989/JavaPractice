package com.deep;

public class swap {
    public static void main(String[] args) {
int a=23;
int b=27;
String name="deepika";
    String naam=changename(name);
        System.out.println(naam);
        System.out.println(name);

    }
    static String changename(String input){
       String name="ishita";
       return name;
    }
    static void swap(int a ,int b){

        int temp=a;
        a=b;
        b=temp;
        System.out.println(a+ " " +b);
    }
}
