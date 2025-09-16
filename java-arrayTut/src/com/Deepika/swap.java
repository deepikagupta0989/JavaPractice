package com.Deepika;

import java.util.Arrays;

public class swap {
    public static void main(String[] args) {
        int [] arr={34, 56,3 ,55,78, 67};
//        swap(arr,2,5);
        reverse(arr);
        System.out.println(Arrays.toString(arr));


    }
    static void swap(int[] array,int index1,int index2){
        int temp=array[index1];
        array[index1]=array[index2];
        array[index2]=temp;
    }
    static void reverse(int[]arr){
        int start=0;
        int end=arr.length-1;
        while (start < end) {
            swap(arr,start,end);
            start++;
            end--;
        }
    }
}
