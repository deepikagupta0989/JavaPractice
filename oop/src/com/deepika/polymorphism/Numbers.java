package com.deepika.polymorphism;

public class Numbers {
    double num;

    public Numbers(double num) {
        this.num = num;
    }
    public String toString() {
        return "Numbers{" +
                "num=" + num+
               '}';
    }
    public static void main(String[] args) {
     Numbers num=new Numbers(43);
        System.out.println(num);
    }
}
