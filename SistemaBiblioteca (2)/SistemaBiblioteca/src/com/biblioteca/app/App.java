
package com.biblioteca.app;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.biblioteca.modelo.Biblioteca;
import com.biblioteca.modelo.Bibliotecario;
import com.biblioteca.modelo.Auxiliar;
import com.biblioteca.modelo.Recurso;
import com.biblioteca.modelo.Libro;
import com.biblioteca.modelo.RecursoDigital;
import com.biblioteca.modelo.Seccion;
import com.biblioteca.modelo.Prestamo;

import com.biblioteca.excepciones.SeccionLlenaException;
import com.biblioteca.excepciones.RecursoNoEncontradoException;
import com.biblioteca.excepciones.PersonalNoEncontradoException;
import com.biblioteca.excepciones.PrestamoInvalidoException;

public class App {

    public static int leerEntero(Scanner sc, String mensaje) {

        int numero;

        while (true) {

            try {
                System.out.print(mensaje);
                numero = sc.nextInt();
                sc.nextLine();
                
                return numero;

            } catch (InputMismatchException e) {

                System.out.println("Debe ingresar un numero entero.");
                sc.nextLine();

            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Recurso> recursosRegistrados = new ArrayList<>();

        Biblioteca biblioteca = new Biblioteca("Biblioteca Central Los Libertadores");

        Bibliotecario b1 = new Bibliotecario("Marta Rojas", "B001", "Circulacion");

        Bibliotecario b2 = new Bibliotecario("Julian Pardo", "B002", "Referencia");

        Auxiliar a1 = new Auxiliar("Diana Cruz", "A001", "Catalogacion", "Tarde");

        biblioteca.agregarPersonal(b1);
        biblioteca.agregarPersonal(b2);
        biblioteca.agregarPersonal(a1);

        int opcion;

        do {

            System.out.println("\n======================================");
            System.out.println(" SISTEMA DE GESTION DE BIBLIOTECA");
            System.out.println("======================================");
            System.out.println("1. Registrar recurso");
            System.out.println("2. Listar recursos registrados");
            System.out.println("3. Ubicar recurso en una seccion");
            System.out.println("4. Registrar prestamo");
            System.out.println("5. Ver recursos de una seccion");
            System.out.println("6. Ver prestamos de un bibliotecario");
            System.out.println("7. Dar de baja un recurso de una seccion");
            System.out.println("8. Buscar recurso por codigo");
            System.out.println("9. Generar reporte general");
            System.out.println("10. Crear nueva seccion");
            System.out.println("0. Salir");
            System.out.println("======================================");

            opcion = leerEntero(sc, "Seleccione una opcion: ");

            switch (opcion) {

                case 1:
                    try {

                        System.out.println("\n--- REGISTRAR RECURSO ---");
                        System.out.println("1. Libro");
                        System.out.println("2. Recurso digital");

                        int tipo = leerEntero(sc, "Seleccione el tipo: ");

                        if (tipo != 1 && tipo != 2) {

                            System.out.println("Tipo invalido.");
                            break;

                        }

                        System.out.print("Titulo: ");
                        String titulo = sc.nextLine();

                        System.out.print("Codigo: ");
                        String codigo = sc.nextLine();

                        int anio = leerEntero(sc, "Anio de publicacion: ");

                        Recurso recurso;

                        if (tipo == 1) {

                            System.out.print("Autor: ");
                            String autor = sc.nextLine();

                            int paginas = leerEntero(sc, "Numero de paginas: ");

                            recurso = new Libro(titulo, codigo, anio, autor, paginas);

                        } else {

                            System.out.print("Formato: ");
                            String formato = sc.nextLine();

                            int tamano = leerEntero(sc, "Tamano en MB: ");

                            recurso = new RecursoDigital(titulo, codigo, anio, formato, tamano);
                        }

                        recursosRegistrados.add(recurso);

                        System.out.println("Recurso registrado correctamente.");

                    } catch (IllegalArgumentException e) {

                        System.out.println("Error: " + e.getMessage());

                    }

                    break;

                case 2:

                    System.out.println("\n--- RECURSOS REGISTRADOS ---");

                    if (recursosRegistrados.isEmpty()) {

                        System.out.println("No hay recursos registrados.");

                    } else {

                        for (int i = 0; i < recursosRegistrados.size(); i++) {

                            System.out.println(recursosRegistrados.get(i).obtenerInfo());
                        }
                    }

                    break;

                case 3:

                    try {

                        System.out.println("\n--- UBICAR RECURSO ---");

                        System.out.print("Nombre de la seccion: ");
                        String nombreSeccion = sc.nextLine();

                        Seccion seccion = biblioteca.buscarSeccion(nombreSeccion);

                        if (seccion == null) {

                            System.out.println("La seccion no existe.");
                            break;

                        }

                        System.out.print("Codigo del recurso: ");
                        String codigo = sc.nextLine();

                        Recurso recursoEncontrado = null;

                        for (int i = 0; i < recursosRegistrados.size(); i++) {

                            if (recursosRegistrados.get(i).getCodigo()
                                    .equalsIgnoreCase(codigo)) {

                                recursoEncontrado = recursosRegistrados.get(i);
                                break;

                            }
                        }

                        if (recursoEncontrado == null) {

                            throw new RecursoNoEncontradoException(codigo);

                        }

                        seccion.agregarRecurso(recursoEncontrado);

                    } catch (RecursoNoEncontradoException e) {

                        System.out.println("Error: " + e.getMessage());

                    } catch (SeccionLlenaException e) {

                        System.out.println("Error: " + e.getMessage());

                    }

                    break;

                case 4:

                    try {

                        System.out.println("\n--- REGISTRAR PRESTAMO ---");

                        biblioteca.listarBibliotecarios();

                        System.out.print("ID del bibliotecario: ");
                        String id = sc.nextLine();

                        Bibliotecario bibliotecario =
                                biblioteca.buscarBibliotecario(id);

                        System.out.print("Codigo del recurso: ");
                        String codigo = sc.nextLine();

                        Recurso recurso = biblioteca.buscarRecurso(codigo);

                        System.out.print("Fecha del prestamo: ");
                        String fecha = sc.nextLine();

                        System.out.print("Nombre del lector: ");
                        String lector = sc.nextLine();

                        System.out.print("Desea agregar una observacion? (s/n): ");
                        String respuesta = sc.nextLine();

                        if (respuesta.equalsIgnoreCase("s")) {

                            System.out.print("Observacion: ");
                            String observacion = sc.nextLine();

                            bibliotecario.registrarPrestamo(
                                    fecha, lector, observacion, recurso);

                        } else {

                            bibliotecario.registrarPrestamo(
                                    fecha, lector, recurso);

                        }

                    } catch (PersonalNoEncontradoException e) {

                        System.out.println("Error: " + e.getMessage());

                    } catch (RecursoNoEncontradoException e) {

                        System.out.println("Error: " + e.getMessage());

                    } catch (PrestamoInvalidoException e) {

                        System.out.println("Error: " + e.getMessage());

                    }

                    break;

                case 5:

                    System.out.println("\n--- RECURSOS DE UNA SECCION ---");

                    System.out.print("Nombre de la seccion: ");
                    String nombre = sc.nextLine();

                    Seccion seccionBuscar = biblioteca.buscarSeccion(nombre);

                    if (seccionBuscar == null) {

                        System.out.println("La seccion no existe.");

                    } else {

                        seccionBuscar.listarRecursos();

                    }

                    break;

                case 6:

                    try {

                        System.out.println("\n--- PRESTAMOS POR BIBLIOTECARIO ---");

                        biblioteca.listarBibliotecarios();

                        System.out.print("Ingrese el ID del bibliotecario: ");
                        String id = sc.nextLine();

                        Bibliotecario bibliotecario =
                                biblioteca.buscarBibliotecario(id);

                        ArrayList<Prestamo> prestamos =
                                bibliotecario.getPrestamos();

                        if (prestamos.isEmpty()) {

                            System.out.println("Este bibliotecario no tiene prestamos.");

                        } else {

                            for (int i = 0; i < prestamos.size(); i++) {

                                System.out.println(prestamos.get(i).getInfo());

                            }
                        }

                    } catch (PersonalNoEncontradoException e) {

                        System.out.println("Error: " + e.getMessage());

                    }

                    break;

                case 7:

                    try {

                        System.out.println("\n--- DAR DE BAJA RECURSO ---");

                        System.out.print("Nombre de la seccion: ");
                        String nombreBaja = sc.nextLine();

                        Seccion seccionBaja =
                                biblioteca.buscarSeccion(nombreBaja);

                        if (seccionBaja == null) {

                            System.out.println("La seccion no existe.");
                            break;

                        }

                        System.out.print("Codigo del recurso: ");
                        String codigoBaja = sc.nextLine();

                        seccionBaja.retirarRecurso(codigoBaja);

                    } catch (RecursoNoEncontradoException e) {

                        System.out.println("Error: " + e.getMessage());

                    }

                    break;

                case 8:

                    try {

                        System.out.println("\n--- BUSCAR RECURSO ---");

                        System.out.print("Ingrese el codigo: ");
                        String codigoBuscar = sc.nextLine();

                        Recurso recurso = biblioteca.buscarRecurso(codigoBuscar);

                        System.out.println(recurso.obtenerInfo());

                    } catch (RecursoNoEncontradoException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case 9:

                    System.out.println("\n--- REPORTE GENERAL ---");

                    biblioteca.generarReporteGeneral();

                    break;

                case 10:

                    try {

                        System.out.println("\n--- CREAR NUEVA SECCION ---");

                        System.out.print("Nombre de la nueva seccion: ");
                        String nombreNueva = sc.nextLine();

                        int capacidad = leerEntero(
                                sc, "Capacidad de la seccion: ");

                        biblioteca.agregarSeccion(nombreNueva, capacidad);

                    } catch (IllegalArgumentException e) {

                        System.out.println("Error: " + e.getMessage());

                    }

                    break;

                case 0:

                    System.out.println("\nGracias por utilizar el sistema.");

                    break;

                default:

                    System.out.println("Opcion no valida.");

                    break;

            }

        } while (opcion != 0);

        sc.close();

    }
}
