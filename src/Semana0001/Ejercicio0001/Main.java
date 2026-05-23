/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Semana0001.Ejercicio0001;

import java.util.Scanner;

/**
 *
 * @author Xavier
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        String ingrNumero;
        boolean val = false;
        System.out.println("-----------------------------------------------");
        System.out.println(" PORMEDIO DE NUMEROS INGRESADOS ");
        System.out.println("-----------------------------------------------");
        int contador = 0;
        int sumaNumeros = 0;
        //INGREAR NUMERO
        val=false;
        do
        {                                    
            System.out.print("1. INGRESAR UN NUMERO O 0 PARA TERMINAR: ");
            ingrNumero = data.nextLine();
            if(validarNumero(ingrNumero).equals("")) {
                if(ingrNumero.equals("0"))
                {
                    if(contador!=0) {                        
                        double promedio = sumaNumeros/contador;                        
                        System.out.println("-----------------------------------------------");
                        System.out.println(" EL PROMERDIO DE LOS NUMEROS INGRESADOS ES: "+promedio);
                        System.out.println("-----------------------------------------------");                        
                        val = true;                                                                        
                    } else {
                        System.out.println("-----------------------------------------------");
                        System.out.println(" NO SE A INGRESADO NUMEROS Y NOS SE PUEDE DIVIDIR PARA 0 ");
                        System.out.println("-----------------------------------------------");                        
                        val = true;
                    }                                                                                
                } else {
                    contador++;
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
