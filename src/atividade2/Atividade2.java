/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade2;

/**
 *
 * @author Administrator
 */
public class Atividade2 {

    public static void main(String[] args) {
        int[] a = {4, 7, 2, 9, 5, 1, 8, 3, 6, 10};
        int[] b = {10, 3, 8, 1, 5, 9, 2, 7, 4, 6};
        int[] c = new int[10];

        for (int i = 0; i < a.length; i++) {
            c[i] = a[i] + b[i];
        }

        System.out.println("Vetor A:");
        for (int i = 0; i < a.length; i++) {
            System.out.println("A[" + i + "] = " + a[i]);
        }

        System.out.println("Vetor B:");
        for (int i = 0; i < b.length; i++) {
            System.out.println("B[" + i + "] = " + b[i]);
        }

        System.out.println("Vetor C:");
        for (int i = 0; i < c.length; i++) {
            System.out.println("C[" + i + "] = " + c[i]);
        }
    }
}
