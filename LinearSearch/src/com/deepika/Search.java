package com.deepika;

public class Search {
    public static void main(String[] args) {
        int[] arr={12,34,23,56,75,24};

int ans=linearSearch(arr,4);
        System.out.println(ans);

    }
    static int linearSearch(int[] nums,int target) {
        if (nums.length == 0) {
            return -1;
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
