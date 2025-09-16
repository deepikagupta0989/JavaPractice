package com.deepika.introduction;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
Student[] students=new Student[5];

A obj=new A("Random");
        System.out.println(obj);

//Student kunal=new Student(12,"kunu",84.4f);
//Student deepika=new Student();
//        System.out.println(kunal.marks);
//        System.out.println(deepika.marks);


//kunal.rno=12;
//kunal.name="kunal";
//kunal.marks=44.5f;

//       kunal.changename("deepika");
//       kunal.greeting();

    }
}
class Student{
    int rno;
    String name;
    float marks;

    void greeting(){
        System.out.println("my name is " +this.name);
    }
    void changename(String newName){
        name=newName;
    }


    Student(){
        this.rno=13;
        this.name="deepi;" ;
        this.marks=34.44f;
    }
    Student(int roll,String name,float marks){
        this.rno=roll;
        this.name=name;
        this.marks=marks;

    }

}
class A{
    final int num=10;
    String name;
    public A(String name){
     this.name=name;
    }
    @Override
    protected void finalize() throws Throwable{
        System.out.println("object is destroyed");
    }

}



