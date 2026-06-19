/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerecicio.pkg4.tp.pkg6;

import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class Ejerecicio4Tp6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

 Scanner sc = new Scanner(System.in);
 String nombre, numero;
 double tipo, importe;

 //se crea objeto cuenta1 sin parámetros
 //se ejecuta el constructor por defecto
 Cuenta cuenta1 = new Cuenta();

 System.out.print("nombre : ");
 nombre = sc.nextLine();
 System.out.print("Número de cuenta : ");
 numero = sc.nextLine();
 System.out.print("Tipo de interes : ");
 tipo = sc.nextDouble();
 System.out.print("Saldo: ");
 importe = sc.nextDouble();

 cuenta1.setnombre(nombre);
 cuenta1.setnum_cuenta(numero);
 cuenta1.setinteres(tipo);
 cuenta1.setsaldo(importe);

 //se crea el objeto cuenta2 con los valores leidos por teclado
 //se ejecuta el constructor con parámetros
 Cuenta cuenta2 = new Cuenta("Juan Fernández Rubio", "501558", 1.75, 300);                       

 //se crea cuenta3 como copia de cuenta1
 //se ejecuta el constructor copia
 Cuenta cuenta3 = new Cuenta(cuenta1);

 //mostrar los datos de cuenta1
 System.out.println("Datos de la cuenta 1");
 System.out.println("Nombre del titular: " + cuenta1.getnombre());
 System.out.println("Número de cuenta: " + cuenta1.getnum_cuenta());
 System.out.println("Tipo de interés: " + cuenta1.getinteres());
 System.out.println("Saldo: " + cuenta1.getsaldo());
 System.out.println();
  //se realiza un ingreso en cuenta1
 cuenta1.reintegro(4000);
     
 //mostrar el saldo de cuenta1 después del ingreso
 System.out.println("Saldo: " + cuenta1.getsaldo());
     
 //mostrar los datos de cuenta2
 System.out.println("Datos de la cuenta 2");
 System.out.println("Nombre del titular: " + cuenta2.getnombre());
 System.out.println("Número de cuenta: " + cuenta2.getnum_cuenta());
 System.out.println("Tipo de interés: " + cuenta2.getinteres());
 System.out.println("Saldo: " + cuenta2.getsaldo());
 System.out.println();
     
 //mostrar los datos de cuenta3
 System.out.println("Datos de la cuenta 3");
 System.out.println("Nombre del titular: " + cuenta3.getnombre());
 System.out.println("Número de cuenta: " + cuenta3.getnum_cuenta());                                         
 System.out.println("Tipo de interés: " + cuenta3.getinteres());
 System.out.println("Saldo: " + cuenta3.getsaldo());
 System.out.println();
     
 //realizar una transferencia de 10€ desde cuenta3 a cuenta2
 if(cuenta3.transferencia(cuenta2, 10)){
    System.out.println("Transferencia realizada");
 } else {
    System.out.println("No se ha podido realizar la transferencia");
 }
     
 //mostrar el saldo de cuenta2
 System.out.println("Saldo de la cuenta 2");
 System.out.println("Saldo: " + cuenta2.getsaldo());
 System.out.println();
     
 //mostrar el saldo de cuenta3
 System.out.println("Saldo de la cuenta 3");
 System.out.println("Saldo: " + cuenta3.getsaldo());
 System.out.println();
}






    }
    

