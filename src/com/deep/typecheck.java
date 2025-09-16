package com.deep;

import java.util.Scanner;

public class typecheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(2);
        if (ch >= 'a' && ch <= 'z') {
            System.out.println("Lowercase");

        } else {
            System.out.println("uppercase");

        }
    }
}
