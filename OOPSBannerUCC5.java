package com.bridgelabz.oopsbannerapp;

public class BannerUC5 {

    public static void main(String[] args) {

        // Creating banner using array initialization + String.join()
        String[] banner = {
                String.join("", "*", "*", "*", "*", "*", "*", "*"),
                String.join("", "*", " ", " ", " ", " ", " ", "*"),
                String.join("", "*", " ", "W", "E", "L", " ", "*"),
                String.join("", "*", " ", "C", "O", "M", " ", "*"),
                String.join("", "*", " ", "E", " ", " ", " ", "*"),
                String.join("", "*", " ", " ", " ", " ", " ", "*"),
                String.join("", "*", "*", "*", "*", "*", "*", "*")
        };

        // Enhanced for loop to print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}