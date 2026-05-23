/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Semana0001.Ejercicio0005;

import static Semana0001.Ejercicio0004.Main.validarNumero;
import java.util.Scanner;

/**
 *
 * @author Xavier
 */
public class Main {

    /*
    •	Haga un algoritmo que lea un valor positivo y muestre desde 1 hasta el valor ingresado de uno en uno.
    */
    public static void main(String[] args) {
        
        Scanner data = new Scanner(System.in);
        String ingrNumero;
        boolean val = false;
        System.out.println("-----------------------------------------------");
        System.out.println(" LISTAR TODOS LOS NUMEROS INGRESADOS HASTA LLEGAR EL NUMERO ");
        System.out.println("-----------------------------------------------");
        //INGREAR NUMERO
        val=false;
        do
        {                                    
            System.out.print("1. INGRESAR UN NUMERO: ");
            ingrNumero = data.nextLine();
            if(validarNumero(ingrNumero).equals("")) {                
                 System.out.println("-----------------------------------------------");
                 for(int a = 0; a < Integer.parseInt(ingrNumero); a++)
                 {                 
                     System.out.println("NUMERO: "+(a+1));
                 }
                 System.out.println("-----------------------------------------------");
                 val = true;
             } else {
                 System.out.println("-----------------------------------------------");
                 System.out.println(validarNumero(ingrNumero));
                 System.out.println("-----------------------------------------------");
                 val = false;
             }
        } while (!val);
        //INGREAR NUMERO
    }
    public static String validarNumero(String numero)
    {
        if(numero.isEmpty() || numero.equals(null) || numero.length() == 0) return "El numero es requerido";
        if(numero.length()<1 || numero.length() > 4) return "Solo numeros de 0 a 9999";
        if(!numero.matches("^[0-9]+$")) return "Datos incorrectos. Solo se permiten numeros enteros positivos";        
        return "";
    }
}
