/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication6;

/**
 *
 * @author Duy Nhat
 */
public class NewClass2 {public static void main (String[] args)
    
{
       int x = 1;
        int y, z;

        y = x + ++x - x-- - x++ + x - x--; 
        System.out.println("The value of y from Exercise 21 is: " + y);

        x = 1;

        z = x - x-- - x++ + --x - x + x-- + x; 
        System.out.println("The value of z from Exercise 22 is: " + z);
    
}
}