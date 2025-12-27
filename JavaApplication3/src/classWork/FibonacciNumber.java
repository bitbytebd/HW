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
public class FibonacciNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        System.out.println(a + " " + b + " ");
        for(int i = 2; i < n; i ++){
        int c = a + b;
            System.out.println(c + " ");
            a = b;
            b = c;
        }
        
    }
}
