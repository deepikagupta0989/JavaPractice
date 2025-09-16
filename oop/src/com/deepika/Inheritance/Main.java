package com.deepika.Inheritance;

public class Main {
    public static void main(String[] args) {
//        Box box=new Box();
//        Box box2=new Box(8 );
//        System.out.println(box.h+ " " +box.w +" " +box.l);
//        System.out.println(box2.h+ " " +box2.w +" " +box2.l);
        BoxWeight weight=new BoxWeight(4,6,7,56);
        System.out.println(weight.h+ " "+ weight.w+" " +weight.weight+ " " +weight.l);
        Boxprice cost=new Boxprice(23,45,668);
        System.out.println(cost.price);



    }
}
