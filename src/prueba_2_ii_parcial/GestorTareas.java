/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba_2_ii_parcial;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author admin
 */
public class GestorTareas {

    private static final String ARCHIVO_TAREAS = "tareas.txt";
    private static ArrayList<Tarea> listaTareas = new ArrayList<>();

    public static void main(String[] args) {
        cargarTareasDesdeArchivo();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\nGESTOR DE TAREAS");
            System.out.println("=================");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Mostrar tareas");
            System.out.println("3. Completar tarea");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa la nueva tarea: ");
                    String nuevaDescripcion = sc.nextLine();
                    if (!nuevaDescripcion.trim().isEmpty()) {
                        listaTareas.add(new Tarea(nuevaDescripcion, false));
                        guardarTareasEnArchivo();
                        System.out.println("\n✓ Tarea agregada: " + nuevaDescripcion);
                    } else {
                        System.out.println("La descripcion no puede estar vacia");
                    }
                    break;

                case 2:
                    System.out.println("\nLISTA DE TAREAS");
                    System.out.println("===============");
                    if (listaTareas.isEmpty()) {
                        System.out.println("(No hay tareas registradas)");
                    } else {
                        for (int i = 0; i < listaTareas.size(); i++) {
                            Tarea t = listaTareas.get(i);
                            String marca = t.isCompletada() ? "✓" : " ";
                            System.out.println((i + 1) + ". [" + marca + "] " + t.getDescripcion());
                        }
                    }
                    break;

                case 3:
                    if (listaTareas.isEmpty()) {
                        System.out.println("No hay tareas para completar");
                        break;
                    }
                    System.out.print("Numero de tarea a completar: ");
                    try {
                        int numTarea = Integer.parseInt(sc.nextLine());
                        if (numTarea > 0 && numTarea <= listaTareas.size()) {
                            Tarea tareaEliminada = listaTareas.remove(numTarea - 1);

                            guardarTareasEnArchivo();

                            System.out.println("\n✓ Tarea #" + numTarea + " completada: " + tareaEliminada.getDescripcion());
                        } else {
                            System.out.println("Numero de tarea invalido");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Por favor, ingresa un numero valido");
                    }
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Opcion no valida");
                    break;
            }

        } while (opcion != 4);

    }

    private static void cargarTareasDesdeArchivo() {
        File archivo = new File(ARCHIVO_TAREAS);
        if (!archivo.exists()) {
            return;
        }

        try (FileReader fr = new FileReader(archivo); BufferedReader br = new BufferedReader(fr)) {

            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";", 2);
                if (partes.length == 2) {
                    boolean completada = Boolean.parseBoolean(partes[0]);
                    String descripcion = partes[1];
                    listaTareas.add(new Tarea(descripcion, completada));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar las tareas: " + e.getMessage());
        }
    }

    private static void guardarTareasEnArchivo() {
        File archivo = new File(ARCHIVO_TAREAS);

        try (FileWriter fw = new FileWriter(archivo); BufferedWriter bw = new BufferedWriter(fw)) {

            for (Tarea t : listaTareas) {
                bw.write(t.isCompletada() + ";" + t.getDescripcion());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar las tareas: " + e.getMessage());
        }
    }
}
