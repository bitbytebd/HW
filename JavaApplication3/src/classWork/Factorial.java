/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classWork;

import java.util.Scanner;

/**
 *
 * @author Mousumi Akter
 */
public class Factorial {
    public static void main(String[] args) {
       
          Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            
         long fact = 1;
         for(int i = 1; i <= n; i++){
            fact *= i; 
        }
        System.out.println("Factorial of " + n + "  = " + fact);
    }
}
