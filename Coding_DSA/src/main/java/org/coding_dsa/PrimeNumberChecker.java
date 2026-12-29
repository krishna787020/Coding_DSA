package org.coding_dsa;

import java.util.Scanner;

public class PrimeNumberChecker {

    public static void primeNumberChecker(int num ){

        if(num == 1) {
            System.out.println(num + " is nor prime nor composite");
        }


            int count = 2;
            while(count*count < num){
                if(num%count == 0){
                    System.out.println(num + " is not prime");
                    return;
                }
                count = count+1;
            }

            System.out.println(num + " is prime");

    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        primeNumberChecker(num);

    }
}
