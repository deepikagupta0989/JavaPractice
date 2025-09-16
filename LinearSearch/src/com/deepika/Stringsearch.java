package com.deepika;

public class Stringsearch {
    public static void main(String[] args) {
        String str="deepika";
        char target='u';
Boolean ans=stringsearching(str,target);
        System.out.println(ans);

    }
    static boolean stringsearching(String name,int target){
       if(name.length()==0){
           return false;
       }
       for(int i=0;i<name.length();i++){
           if(name.charAt(i)==target){
               return true;
           }

       }
       return false;
    }
}
