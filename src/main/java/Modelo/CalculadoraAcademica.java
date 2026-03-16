/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author felip
 */
public class CalculadoraAcademica {

    public double calcularDefinitiva(double desarrollo, double matematica) {
        return (desarrollo * 0.6) + (matematica * 0.4);
    }

    public String determinarAprobacion(double definitiva) {
        if (definitiva >= 3.5) {
            return "SI APRUEBA";
        } else {
            return "NO APRUEBA";
        }
    }
}
