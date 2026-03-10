/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculararearectangulo;

/**
 *
 * @author user
 */
public class CalcularAreaRectangulo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double base = 15.5;
        double altura = 10.5;
        double areaFinal = calcularAreaRectangulo(base,altura);
        System.out.println("--- Calculo de Area ---");
        System.out.println("La base es: " + base);
        System.out.println("La altura es: " + altura);
        System.out.println("El area calculada es: " + areaFinal); }
    public static double
    calcularAreaRectangulo(double b, double h) {
        double area = b * h;
        return area;
    }
    
}
