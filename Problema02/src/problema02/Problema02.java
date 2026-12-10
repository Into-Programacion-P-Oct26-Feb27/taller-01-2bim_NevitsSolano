/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema02;

/**
 *
 * @author steve
 */
public class Problema02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        double fahrenheit = 20;
        double celsius;
        String cadena = "";

        for (int i = 0; i <= 20; i++) {

            celsius = (fahrenheit - 32) * 5 / 9;

            cadena = String.format("%sOperación(%d) "
                    + "Fahrenheit: %.2f ===> Celcius: %.2f\n",
                    cadena, i, fahrenheit, celsius);

            fahrenheit = fahrenheit + 4;
        }

        System.out.printf("%s", cadena);
    }

}
