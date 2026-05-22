/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package agenciaespacial;
import agenciaespacial.AgenciaEspacial2;
import agenciaespacial.Nave;
import agenciaespacial.NaveCrucero;
import agenciaespacial.NaveExploracion;
import agenciaespacial.NaveCarguero;
import static agenciaespacial.NaveExploracion.TipoMision.CARTOGRAFIA;
import static agenciaespacial.NaveExploracion.TipoMision.CONTACTO;
import static agenciaespacial.NaveExploracion.TipoMision.INVESTIGACION;
import java.util.Scanner;

/**
 *
 * @author User1
 */
public class AgenciaEspacial {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
     AgenciaEspacial2 agencia = new AgenciaEspacial2("Agencia Espacial");
        
     
Scanner scanner = new Scanner(System.in);

        int numero;

        do {

            System.out.println("=== MENU DE GESTION DE EXPEDICIONES ESPACIALES ===");
            System.out.println("1)_Agregar nave");
            System.out.println("2)_Mostrar todas las naves");
            System.out.println("3)_Iniciar exploracion");
            System.out.println("4)_Mostrar naves ordenadas por nombre");
            System.out.println("5)_Mostrar naves ordenadas por el año de lanzamiento");
            System.out.println("6)_Mostrar naves ordenadas por tripulacion");
            System.out.println("7)_Salir");

            numero = scanner.nextInt();
            
            switch(numero){
                
                
                case 1:
                    System.out.println("Agregar nave");
                    System.out.println("Que nombre desea ponerle a la nave?");
                    String nombre = scanner.next();
                    System.out.println("Que capacidad de tripulacion?");
                    int capacidadTripulacion = scanner.nextInt();
                    System.out.println("Cuando es el año de lanzamiento?");
                    int anioLanzamiento = scanner.nextInt();
                    
                    System.out.println("Que tipo de nave deseas crear?");
                    System.out.println("1)_Crucero");
                    System.out.println("2)_Exploracion");
                    System.out.println("3)_Carguero");
                    int tipo = scanner.nextInt();
                    Nave nave = null;
                    switch(tipo){
                        case 1:
                            System.out.println("Cuanta capacidad de pasajeros desea tener en su crucero?");
                            int pasajeros = scanner.nextInt();
                            nave = new NaveCrucero(pasajeros, nombre, capacidadTripulacion, anioLanzamiento);
                            break;
                            
                        case 2:
                            System.out.println("Que mision desea realizar?");
                            System.out.println("1)_Cartografia");
                            System.out.println("2)_Investigacion");
                            System.out.println("3)_Contacto");
                            int tipoMision = scanner.nextInt();
                            switch(tipoMision){
                                case 1:
                                    nave = new NaveExploracion(CARTOGRAFIA, nombre, capacidadTripulacion, anioLanzamiento);
                                    break;
                                case 2:
                                    nave = new NaveExploracion(INVESTIGACION, nombre, capacidadTripulacion, anioLanzamiento);
                                    break;
                                case 3:
                                    nave = new NaveExploracion(CONTACTO, nombre, capacidadTripulacion, anioLanzamiento);
                                    break;
                            }
                            break;
                        case 3:
                            System.out.println("Que capacidad de carga de toneladas quiere que tenga?");
                            double toneladas = scanner.nextDouble();
                            nave = new NaveCarguero(toneladas, nombre, capacidadTripulacion, anioLanzamiento);
                            break;
                            
                    }
                    
                    agencia.agregarNave(nave);
                    System.out.println("Nave agregada exitosamente");
                    break;

                case 2:
                    
                    System.out.println("Mostrar naves");
                    agencia.mostrarNaves();
                    break;

                case 3:
                    System.out.println("Mostrar Naves ordenadas por nombre");
                    agencia.ordenarPorNombre();
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while(numero != 7);
    }
}
