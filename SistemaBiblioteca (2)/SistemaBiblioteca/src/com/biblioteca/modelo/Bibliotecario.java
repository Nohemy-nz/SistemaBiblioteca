package com.biblioteca.modelo;
import java.util.ArrayList;
import com.biblioteca.excepciones.PrestamoInvalidoException;

public class Bibliotecario extends Personal{

    private ArrayList <Prestamo> prestamos;

    public Bibliotecario (String nombre, String id, String area){
        super(nombre, id, area);
        prestamos = new ArrayList<Prestamo>();
    }

    public void registrarPrestamo(String fecha, String lector, Recurso recurso)throws PrestamoInvalidoException{

        if(fecha == null || fecha.isEmpty()){
            throw new PrestamoInvalidoException("La fecha no puede estar vacia");
        }

        if(lector == null){
            throw new PrestamoInvalidoException("Debe indicarse un recurso invalido");
        }

        Prestamo p = new Prestamo(fecha, " Prestamo estandar ", lector, recurso, this);
        
        prestamos.add(p);

        System.out.println("Prestamo registrado: " + recurso.getTitulo() + " a " + lector);

    }

    public void registrarPrestamo(String fecha, String lector, String observacion, Recurso recurso) throws PrestamoInvalidoException{

        if(fecha == null || fecha.isEmpty()){
            throw new PrestamoInvalidoException("La fecha no puede estar vacia");
        }

        if(lector == null || lector.isEmpty()){
            throw new PrestamoInvalidoException("Debe indicarse el nombre del lector");
        }

        if(recurso == null){
            throw new PrestamoInvalidoException("Debe indicarse un recurso valido");
        }

        if(observacion == null || observacion.isEmpty()){
            throw new PrestamoInvalidoException("La observacion no puede estar vacia.");
        }

        Prestamo p = new Prestamo(fecha, observacion, lector, recurso, this);
        prestamos.add(p);

        System.out.println("Prestamo registrado: " + recurso.getTitulo() + " a " + lector + " (" + observacion + ")");
    }

    @Override

    public String generarReporte(){
        return "=== B       IBLIOTECARIO ===\n"
                + "Nombre: " + getNombre() + "\n"
                + "ID: " + getId() + "\n"
                + "Area: " + getArea() + "\n"
                + "Prestamo registrados: " + prestamos.size();
    }

    public ArrayList<Prestamo> getPrestamos(){
        return  prestamos;
    }
}
