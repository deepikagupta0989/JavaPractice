package com.deepika;

public class evenNumberOfDigits {
    public static void main(String[] args) {
        int[]arr={12,345,2,6,7896};
        System.out.println(findNumber(arr));
    }
    static int findNumber(int[]nums){
        int count=0;
        for (int num=0;num<nums.length;num++) {
            if (even(nums[num])) {
                count++;
            }
        }
        return count;
    }
    static boolean even(int number){
        int numofdigits=digits(number);
        if(numofdigits%2==0){
            return true;
        }return false;
    }
    static int digits(int num){
        int count=0;
        while(num>0){
            count++;
            num=num/10;
        }
        return count;
    }
}
