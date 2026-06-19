/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerecicio.pkg4.tp.pkg6;

/**
 *
 * @author Alumno
 */
public class Cuenta {
    //------ATRIBUTOS-------//
    String nombre ;
    String num_cuenta ;
    double interes ;
    double saldo ;
    //-----CONSTRUCTORES-----//
    public Cuenta(String nombre, String num_cuenta, double interes, double saldo){
      this.nombre = nombre;
      this.num_cuenta = num_cuenta ;
      this.interes = interes ;
      this.saldo = saldo ;
    }
  public Cuenta(Cuenta count){
      this.nombre = count.nombre ;
      this.num_cuenta = count.num_cuenta ;
      this.interes = count.interes ;
      this.saldo = count.saldo ;
  }     
    public Cuenta(){
 }
   //-----METODOS-----//
   String getnombre(){
        return this.nombre ;
    }
    void setnombre(String fiumba){
        this.nombre = fiumba ;
    }
    String getnum_cuenta(){
        return this.num_cuenta;
    } 
    void setnum_cuenta(String fiumba){
        this.num_cuenta = fiumba ;
    }
    double getinteres(){
        return this.interes;
    }
    void setinteres(double inter){
        this.interes = inter;
    }
    double getsaldo(){
        return this.saldo ;
    }
    void setsaldo(double saldaso){
        this.saldo = saldaso ;
    }

    public boolean transferencia(Cuenta destino, double cantidad) {
        if (cantidad < 0 || cantidad > saldo) {
            return false;
        }

        saldo = saldo + cantidad;
        destino.saldo += cantidad;
        return true;
    }
    public boolean reintegro(double cantidad) {
        if (cantidad < 0 || cantidad > saldo) {
            return false;
        }
        saldo = saldo - cantidad;
        return true;
    }
    }   
   
  
  

