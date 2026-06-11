/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio.pkg1.tp6;

/**
 *
 * @author Alumno
 */
public class Auto {
    // ATRIBUTOS
    private String marca ;
    String modelo ;
    int Num_serie ;
    char color ;
    boolean reservado;
    // METODOS
    void SetMarca(String input){
       this.marca = input ; 
    }
       
    void MostrarInfo(){
        System.out.println(this.marca);
        System.out.println(this.modelo);
        System.out.println(this.Num_serie);
        System.out.println(this.color);
        System.out.println(this.reservado);
                      
    }
    
    
}
