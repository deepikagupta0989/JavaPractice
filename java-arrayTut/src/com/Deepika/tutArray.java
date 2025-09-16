package com.Deepika;

import java.util.Arrays;
import java.util.Scanner;

public class tutArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
//        int[] marks = new int[8];
//      for (int i=0;i<marks.length;i++){
//          marks[i]=sc.nextInt();
//      }
//        System.out.println(Arrays.toString(marks));

//for(int num:marks){
//    System.out.print(num+" ");
//}


//arrays of objects

        String[] str=new String[5];
for(int i=0;i<=str.length;i++){
    str[i]=sc.next();
}
        System.out.println(Arrays.toString(str));
    }
}
