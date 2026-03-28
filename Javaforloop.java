/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaforloop;

/**
 *
 * @author HP
 */
public class Javaforloop {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       for (int i = 1; i <= 2; i++) {
  System.out.println("Outer: " + i); 
       }
      for (int j = 1; j <= 3; j++) {
    System.out.println(" Inner: " + j);
    }
  }
}
