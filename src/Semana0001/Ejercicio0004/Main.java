/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Semana0001.Ejercicio0004;

import static Semana0001.Ejercicio0003.Main.validarNumero;
import java.util.Scanner;

/**
 *
 * @author Xavier
 */
public class Main {

    /*
    •	Haga un algoritmo que permita encontrar la factorial de un número.
    */
    public static void main(String[] args) {
     
        
        Scanner data = new Scanner(System.in);
        String ingrNumero;
        boolean val = false;
        System.out.println("-----------------------------------------------");
        System.out.println(" FACTORIAL DE UN NUMERO ");
        System.out.println("-----------------------------------------------");        
        
        //INGREAR NUMERO
        val=false;
        do
        {                                    
            System.out.print("1. INGRESAR UN NUMERO: ");
            ingrNumero = data.nextLine();
            if(validarNumero(ingrNumero).equals("")) {
                int factorial = Integer.parseInt(ingrNumero);
                for(int a = Integer.parseInt(ingrNumero)-1; a > 0; a--)
                {
                    factorial *= a;
                }                                
                System.out.println("-----------------------------------------------");
                System.out.println(" EL FACTORIAL DE "+ingrNumero+" ES: "+factorial);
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