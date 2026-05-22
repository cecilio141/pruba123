/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenciaespacial;

import java.util.ArrayList;

/**
 *
 * @author User1
 */
public class AgenciaEspacial2 {
    protected String nombre;
    protected ArrayList<Nave> naves;

    public AgenciaEspacial2(String nombre) {
        this.nombre = nombre;
        this.naves = new ArrayList<>();
    }
    
    public void agregarNave(Nave nave) throws Exception{
        for(Nave n: naves){
            if (n.getNombre().equals(nave.getNombre()) && n.getAnioLanzamiento() == nave.getAnioLanzamiento()){
                throw new Exception ("La nave ya existe");
            }             
            
        }
        naves.add(nave);
    }

    public String getNombre() {
        return nombre;
    }
    
    
    public void mostrarNaves(){
        System.out.println("Tipo de Nave----------Nombre---------Cap.Tripulacion----------Año lanzamiento----------AtributoEspecifico");
        for (Nave n: naves){
            if(n instanceof NaveCrucero){
                System.out.println("Nave Crucero"+"          "+n.getNombre()+"             "+n.getCapacidadTripulacion()+"          "+n.getAnioLanzamiento()+"          "+"Cantidad Pasajeros: "+((NaveCrucero) n).getCantidadPasajeros());
                
        }if(n instanceof NaveCarguero){
                System.out.println("Nave Carguero"+"          "+n.getNombre()+"             "+n.getCapacidadTripulacion()+"          "+n.getAnioLanzamiento()+"          "+"Capacidad Carga: "+((NaveCarguero) n).getCapacidadDeCarga()+" toneladas");
                
        }if(n instanceof NaveExploracion){
                System.out.println("Nave Exploracion"+"          "+n.getNombre()+"             "+n.getCapacidadTripulacion()+"          "+n.getAnioLanzamiento()+"          "+"Tipo de Mision "+((NaveExploracion) n).getTipoMision());
                
        }
        }
    }
    
    public void ordenarPorNombre(){

    for(int i = 0; i < naves.size() - 1; i++){

        for(int j = 0; j < naves.size() - 1; j++){

            if(naves.get(j).getNombre().compareTo(
               naves.get(j + 1).getNombre()) > 0){

                Nave aux = naves.get(j);

                naves.set(j, naves.get(j + 1));

                naves.set(j + 1, aux);
            }
        }
    }
}
    
}
