package com.deepika;

import java.util.Arrays;

public class twoDSearch {
    public static void main(String[] args) {
        int [][]arr={
                {23,45,12},
                {98,44,23},
                {22,76,56}
        };
        int target=76;
        int [] ans=search(arr,target);
        System.out.println(Arrays.toString(ans));

    }
    static int[] search(int arr[][],int target){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]==target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
}
