package TP02;
import java.util.Scanner;
public class _1_2{
    public void main (String []args){
        Scanner input = new Scanner(System.in);

        //ex1
        System.out.print("Input your name: ");

        String name = input.nextLine();
        System.out.println("Hello "+ name);

        //ex2
        System.out.println("Program for converting money in Riels to Dollars.");
        System.out.print("lease input conversion rate of 1 dollar in Riels: ");   
        double con_rate = input.nextDouble();
        System.out.print("Please input money to exchange in Riels: ");
        double reil = input.nextDouble();
        System.out.println(reil+" Reils = "+ (reil/con_rate)+ " USD");   
        input.close();
    }
}
