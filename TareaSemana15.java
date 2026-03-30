/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.semana.pkg15;
import java.util.ArrayList;

/**
 *
 * @author Casa
 */
public class TareaSemana15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    ArrayList<String> estudiante=new ArrayList<>();
    estudiante.add("exponer");
    estudiante.add("estudiar");
    estudiante.add("deberes");
    estudiante.add("pruebas");
    System.out.println(estudiante);
    estudiante.add("trabajos");
    System.out.println(estudiante);
    estudiante.remove(3);
    System.out.println(estudiante);
    
    }
    
}
