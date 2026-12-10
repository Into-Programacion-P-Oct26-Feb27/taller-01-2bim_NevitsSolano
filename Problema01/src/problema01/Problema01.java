/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema01;

/**
 *
 * @author steve
 */
public class Problema01 {

    public static void main(String[] args) {
        String cadena = "";
        int total1 = 0;
        int total2 = 0;
        int total3 = 0;
        int total4 = 0;

        for (int i = 30; i >= 10; i--) {
            cadena = String.format("%s%d-%d-%d-%d\n",
                    cadena, i, i * 2, i * 3, i * 4);
            total1 += i;
            total2 += i * 2;
            total3 += i * 3;
            total4 += i * 4;
        }

        cadena = String.format("%sTotales = %d-%d-%d-%d\n",
                cadena, total1, total2, total3, total4);
        System.out.printf("%s", cadena);
    }
}
