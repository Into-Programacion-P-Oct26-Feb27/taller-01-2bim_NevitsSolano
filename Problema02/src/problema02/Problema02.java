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
        // TODO code application logic here

        double fahrenheit = 20;
        double celsius;
        String cadenaFinal = "";

        for (int i = 0; i <= 20; i++) {

            celsius = (fahrenheit - 32) * 5 / 9;

            cadenaFinal = String.format("%sOperación(%d) Fahrenheit: %.2f ===> Celcius: %.2f\n",
                    cadenaFinal, i, fahrenheit, celsius);

            fahrenheit = fahrenheit + 4;
        }

        System.out.printf("%s", cadenaFinal);

    }

}
