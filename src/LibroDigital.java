/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author franc
 */
public class LibroDigital extends Libro{
    private double tamañoArchivo;

    public LibroDigital(String titulo, String autor, double tamañoArchivo) {
        super(titulo, autor);
        this.tamañoArchivo = tamañoArchivo;
    }

    @Override
    public String mostrarInfo(){
        return super.mostrarInfo() + "\nTamaño Archivo: " + tamañoArchivo + "MB\n--- Tipo Digital ---";
    }

    public double getTamañoArchivo() {
        return tamañoArchivo;
    }

    public void setTamañoArchivo(double tamañoArchivo) {
        this.tamañoArchivo = tamañoArchivo;
    }  
}
