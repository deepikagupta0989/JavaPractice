package com.deep;

import java.util.Arrays;

public class Varargs {
    public static void main(String[] args) {
fun(2,3,4,5,6,73,24,5,6,46,43,6436,464,7);
fun("hri","dbhsd","hdsiuhdw");
    }
    static void fun(int...arr){
        System.out.println(Arrays.toString(arr));
    }
    static void fun(String...arr){
        System.out.println(Arrays.toString(arr));
    }
}
