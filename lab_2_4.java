package TP02;

import java.util.Scanner;

public class lab_2_4 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Input number of seconds: ");
        double seconds = input.nextInt();
        
        double h = seconds / 3600;
        double m = (h - (int)h) * 60;
        double s = (m - (int)m) * 60; 

        System.out.println("Time corresponding to " + (int)seconds + " seconds is: " + (int)h + ":" + (int)m + ":" + (int)s);

        input.close();
    }
}
