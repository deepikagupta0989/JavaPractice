package com.Deepika;

import java.util.ArrayList;
import java.util.Scanner;


public class ArrayListExample {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> list=new ArrayList<Integer>(10);
//        list.add(23);
//        list.add(223);
//        list.add(2332);
//        list.add(2332);
//        list.add(2653);
//        list.add(2763);
//        list.add(2863);
//        list.set(2,455);
//        System.out.println(list.contains(23));
//        System.out.println(list);

        //input
        for(int i=0;i<5;i++){
            list.add(sc.nextInt());
        }
        //output
        for(int i=0;i<5;i++){
        System.out.print(list.get(i)+ " ");}





    }
}
