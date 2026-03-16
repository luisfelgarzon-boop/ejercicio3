/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author felip
 */
import java.util.Scanner;

public class VistaEstudiante {

    private final Scanner sc = new Scanner(System.in);

    public int pedirCantidadEstudiantes() {
        System.out.print("Ingrese la cantidad de estudiantes: ");
        return sc.nextInt();
    }

    public int pedirCodigo() {
        int codigo;

        do {
            System.out.print("Ingrese código del estudiante (mayor a 21000): ");
            codigo = sc.nextInt();

            if (codigo <= 21000) {
                System.out.println("Código inválido.");
            }

        } while (codigo <= 21000);

        return codigo;
    }

    public String pedirNombre() {
        sc.nextLine();
        System.out.print("Ingrese nombre del estudiante: ");
        return sc.nextLine();
    }

    public double pedirNota(String materia) {
        double nota;

        do {
            System.out.print("Ingrese nota de " + materia + " (0.0 - 5.0): ");
            nota = sc.nextDouble();

            if (nota < 0 || nota > 5) {
                System.out.println("Nota inválida.");
            }

        } while (nota < 0 || nota > 5);

        return nota;
    }

    public void mostrarResultado(int codigo, String nombre, double definitiva, String estado) {
        System.out.println("----------------------------------------");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Definitiva: " + definitiva);
        System.out.println("Estado: " + estado);
        System.out.println("este es mi cuarto cambio");
    }
}
