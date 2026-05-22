/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenciaespacial;

import java.util.Scanner;

/**
 *
 * @author User1
 */
public class NaveCarguero extends Nave {
    private double capacidadDeCarga;
    private final int CAPACIDAD_MINIMA = 100;
    private final int CAPACIDAD_MAXIMA = 500;

    public NaveCarguero(double capacidadDeCarga, String nombre, int capacidadTripulacion, int anioanzamiento) {
        super(nombre, capacidadTripulacion, anioanzamiento);
        this.capacidadDeCarga = validarCapacidadCarga(capacidadDeCarga);
    }
    
    public double validarCapacidadCarga(double carga){
        Scanner sc = new Scanner(System.in);
        while(carga < CAPACIDAD_MINIMA || carga > CAPACIDAD_MAXIMA){
            System.out.println("Ingrese una carga entre " + CAPACIDAD_MINIMA +" y "+ CAPACIDAD_MAXIMA);
            carga = sc.nextDouble();
        
        }
        
        return carga;    
    }


    
    public void iniciarExploracion(){
        System.out.println("Se a iniciado la exploracion en la nave: "+nombre);
        
    }

    public double getCapacidadDeCarga() {
        return capacidadDeCarga;
    }

    public int getCAPACIDAD_MINIMA() {
        return CAPACIDAD_MINIMA;
    }

    public int getCAPACIDAD_MAXIMA() {
        return CAPACIDAD_MAXIMA;
    }
    
}
