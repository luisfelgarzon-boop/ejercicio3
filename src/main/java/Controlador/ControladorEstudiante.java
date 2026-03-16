/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Controlador;

/**
 *
 * @author felip
 */
import Modelo.Estudiante;
import Modelo.CalculadoraAcademica;
import Vista.VistaEstudiante;

public class ControladorEstudiante {

    public static void main(String[] args) {

        VistaEstudiante vista = new VistaEstudiante();
        CalculadoraAcademica calculadora = new CalculadoraAcademica();

        int cantidad = vista.pedirCantidadEstudiantes();

        Estudiante[] estudiantes = new Estudiante[cantidad];

        for (int i = 0; i < cantidad; i++) {

            int codigo = vista.pedirCodigo();
            String nombre = vista.pedirNombre();
            double notaDesarrollo = vista.pedirNota("Desarrollo");
            double notaMatematica = vista.pedirNota("Matemática");

            estudiantes[i] = new Estudiante(codigo, nombre, notaDesarrollo, notaMatematica);
        }

        for (Estudiante e : estudiantes) {

            double definitiva = calculadora.calcularDefinitiva(
                    e.getNotaDesarrollo(),
                    e.getNotaMatematica()
            );

            String estado = calculadora.determinarAprobacion(definitiva);

            vista.mostrarResultado(
                    e.getCodigo(),
                    e.getNombre(),
                    definitiva,
                    estado
            );
        }
    }
}