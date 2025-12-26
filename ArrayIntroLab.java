/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.trigonometrylab6_trisa;

/**
 *
 * @author hp
 */
public class ArrayIntroLab {

    public static void main(String[] args) {
        
        int[] numbers = {12, 45, 7, 23, 9};

        System.out.println("--- output using for loop ---");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("element at index " + i + ": " + numbers[i]);
        }

        System.out.println("\n--- output using while loop ---");
        int j = 0;
        while (j < numbers.length) {
            System.out.println("element at index " + j + ": " + numbers[j]);
            j++;
        }

        System.out.println("\n--- output using do-while loop ---");
        int k = 0;
        do {
            System.out.println("element at index " + k + ": " + numbers[k]);
            k++;
        } while (k < numbers.length);

        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        System.out.println("\nsum of all elements: " + sum);

        int max = numbers[0]; // assume first is largest initially
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("largest element: " + max);

        
        System.out.println("\narray in reverse order:");
        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }
}
    
    
