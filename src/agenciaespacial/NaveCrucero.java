/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenciaespacial;

/**
 *
 * @author User1
 */
public class NaveCrucero extends Nave {
    private int cantidadPasajeros;

    public NaveCrucero(int cantidadPasajeros, String nombre, int capacidadTripulacion, int anioanzamiento) {
        super(nombre, capacidadTripulacion, anioanzamiento);
        this.cantidadPasajeros = cantidadPasajeros;
    }

    @Override
    public void iniciarExploracion() {
        System.out.println("No se puede iniciar la exploracion en las naves de tipo crucero");
    }

    @Override
    public String toString() {
        return super.toString()+ "NaveCrucero{" + "cantidadPasajeros=" + cantidadPasajeros + '}';
    }

    public int getCantidadPasajeros() {
        return cantidadPasajeros;
    }
    
    
    
    
    
}
