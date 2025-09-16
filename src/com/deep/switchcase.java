package com.deep;

import java.util.Scanner;

public class switchcase {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String fruit=sc.next();

        switch (fruit) {
            case "apple" -> System.out.println("its a apple");
            case "mango" -> System.out.println("its a mango");
            case "grapes" -> System.out.println("its a grapes");
            case "orange" -> System.out.println("its a orange");
            default -> System.out.println("helicopter");
        }
    }
}
