package com.deepika.staticclass;

public class Main {
    public static void main(String[] args) {
//        Human kunal=new Human(21,"kunal",90000,false);
//        Human deepika=new Human(21,"deepika",90000,false);
//        System.out.println(kunal.population);
//        System.out.println(deepika.population);
//        greeting();
        fun();
    }
    static void fun(){
        Main obj = new Main();
        obj.greeting();;
    }

    void greeting(){
        System.out.println("hello");
    }
}
