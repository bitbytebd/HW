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
public class ConditionalSumUntil0 {
    public static void main(String[] args) {
        
      Scanner sc = new Scanner(System.in);
        //variables
         int sum = 0;
         
         while(true){
            int n = sc.nextInt();
            if(n == 0) break;
               sum += n;
                }
         System.out.println("Sum : " + sum);
         }
      }
