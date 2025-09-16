package com.deepika.staticclass;

public class staticBlock {
   static int a=4;
    static int b;
    //will only run once,when the first object is create i.e when the classs is loaded for the first time
    static{
        System.out.println("this is a static block");
        b=a*5;
    }

    public static void main(String[] args) {
        staticBlock obj=new staticBlock();

        System.out.println(staticBlock.a + " " +staticBlock.b);
        b+=3;
        staticBlock obj2=new staticBlock();
        System.out.println(staticBlock.a + " " +staticBlock.b);


    }
}
