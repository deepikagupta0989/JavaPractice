package com.deep;

import java.util.Arrays;

public class changevalue {
    public static void main(String[] args) {
        int [] arr={1,34,52,67,43};
       change(arr);
        System.out.println(Arrays.toString(arr));


    }
    static void change(int[] nums){
        nums[0]=99;

    }
}
