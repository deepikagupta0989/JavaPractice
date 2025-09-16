package com.deepika.staticclass;

public class Innerclasses {
    static class Test{
        String name;

        public Test(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {
        Test obj=new Test("kunal");

        System.out.println(obj);
    }
}
