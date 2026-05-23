/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Semana0001.Ejercicio0002;

import static Semana0001.Ejercicio0001.Main.validarNumero;
import java.util.Scanner;

/**
 *
 * @author Xavier
 */
public class Main {

    /*
     •	Haga un algoritmo que permita imprimir el promedio de 10 números enteros leídos por teclado.
     */
    public static void main(String[] args) {
     
        Scanner data = new Scanner(System.in);
        String ingrNumero;
        boolean val = false;
        System.out.println("-----------------------------------------------");
        System.out.println(" PORMEDIO DE 10 NUMEROS INGRESADOS ");
        System.out.println("-----------------------------------------------");
        int contador = 0;
        int sumaNumeros = 0;
        //INGREAR NUMERO
        val=false;
        do
        {                                    
            System.out.print("1. INGRESAR EL "+(contador+1)+" DE 10 NUMEROS: ");
            ingrNumero = data.nextLine();
            if(validarNumero(ingrNumero).equals("")) {
                contador++;
                if(contador>=10)
                {
                    double promedio = sumaNumeros/contador;
                    System.out.println("-----------------------------------------------");
                    System.out.println(" EL PROMERDIO DE LOS 10 NUMEROS INGRESADOS ES: "+promedio);
                    System.out.println("-----------------------------------------------");
                    val = true;                                                                                          
                } else {                    
                    sumaNumeros += Integer.parseInt(ingrNumero);
                    val = false;
                }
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
