/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenciaespacial;

/**
 *
 * @author User1
 */
public class NaveExploracion extends Nave {
    private TipoMision tipoMision;
    public enum TipoMision {
        CARTOGRAFIA,
        INVESTIGACION,
        CONTACTO
    };

    public NaveExploracion(TipoMision tipoMision, String nombre, int capacidadTripulacion, int anioanzamiento) {
        super(nombre, capacidadTripulacion, anioanzamiento);
        this.tipoMision = tipoMision;
    }
    
    public void iniciarExploracion(){
        System.out.println("Se a iniciado la exploracion en la nave: "+nombre);
    }

    @Override
    public String toString() {
        return super.toString() + "NaveExploracion{" + "tipoMision=" + tipoMision + '}';
    }

    public TipoMision getTipoMision() {
        return tipoMision;
    }
    
 
}
