/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classWork;
import java.util.Arrays;
/**
 *
 * @author Mousumi Akter
 */
public class ReverseArraySort {
       public static void main(String[] args) {

        int[] arr = {12, 5, 30, 7, 67, 55, 48, 18};

        Arrays.sort(arr); 
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}
