/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Semana0001.Ejercicio0006;

import static Semana0001.Ejercicio0005.Main.validarNumero;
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
        String ingrNumero, tipoVehi, anoVehi, capaVehi;        
        int ant2000 = 0;
        int des2000Menor40 = 0;
        int busDes2000May40 = 0;
        int busAnt2000May40 = 0;
        int busetasMenor40 = 0;
        int totalVehiculos = 0;        
        boolean val = false;
        System.out.println("-----------------------------------------------");
        System.out.println(" INGRESAR NUMERO DE VEHICULOS ");
        System.out.println("-----------------------------------------------");
        //INGREAR NUMERO
        val=false;
        do
        {
            System.out.print("1. INGRESAR UN NUMERO DE VEHICULOS: ");
            ingrNumero = data.nextLine();
            if(validarNumero(ingrNumero).equals("")) {
                System.out.println("-----------------------------------------------");
                System.out.println("CORRECTO");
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
        for(int a=0; a< Integer.parseInt(ingrNumero); a++)
        {
            System.out.println("-----------------------------------------------");
            System.out.println("INGRESAR VEHICULO: "+(a+1));
            System.out.println("-----------------------------------------------");
            //SALIR
            val=false;
            do{
                System.out.println("-----------------------------------------------");
                System.out.println("¿CUAL ES EL TIPO DE VEHICULO?");
                System.out.println("1. BUSETA");
                System.out.println("2. BUS");
                System.out.println("-----------------------------------------------");
                System.out.print("ELEGIR UNA OPCION: ");
                tipoVehi = data.nextLine();
                switch (tipoVehi)
                {
                    case "1":                                                
                        val=true;
                        break;
                    case "2":                                                
                        val=true;
                    break;
                    default:
                        System.out.println("-----------------------------------------------");
                        System.out.println("OPCION NO VALIDA. VUELVA A INTENTARLO");
                        System.out.println("-----------------------------------------------");
                        break;                            
                }                                                                        
            } while (!val);
            //SALIR
            //INGREAR NUMERO
            val=false;
            do
            {
                System.out.print("1. INGRESAR AÑO DEL VEHICULO: ");
                anoVehi = data.nextLine();
                if(validarNumero(anoVehi).equals("")) {
                    System.out.println("-----------------------------------------------");
                    System.out.println("CORRECTO");
                    System.out.println("-----------------------------------------------");
                    val = true;
                } else {
                    System.out.println("-----------------------------------------------");
                    System.out.println(validarNumero(anoVehi));
                    System.out.println("-----------------------------------------------");
                    val = false;
                }
            } while (!val);
            //INGREAR NUMERO
            //INGREAR NUMERO
            val=false;
            do
            {
                System.out.print("1. INGRESAR CAPACIDAD DEL VEHICULO: ");
                capaVehi = data.nextLine();
                if(validarNumero(capaVehi).equals("")) {
                    System.out.println("-----------------------------------------------");
                    System.out.println("CORRECTO");
                    System.out.println("-----------------------------------------------");
                    val = true;
                } else {
                    System.out.println("-----------------------------------------------");
                    System.out.println(validarNumero(capaVehi));
                    System.out.println("-----------------------------------------------");
                    val = false;
                }
            } while (!val);
            //INGREAR NUMERO
                        
            totalVehiculos++;
            
            if(Integer.parseInt(anoVehi)<2000) ant2000++;
            if(Integer.parseInt(anoVehi) >= 2000 && Integer.parseInt(capaVehi) <=40) des2000Menor40++;
            if(Integer.parseInt(tipoVehi) == 2 && Integer.parseInt(anoVehi) >= 2000 && Integer.parseInt(capaVehi) > 40) busDes2000May40++;
            if(Integer.parseInt(tipoVehi) == 2 && Integer.parseInt(anoVehi) < 2000 && Integer.parseInt(capaVehi) > 40) busAnt2000May40++;
            if(Integer.parseInt(tipoVehi) == 1 && Integer.parseInt(capaVehi) <= 40) busetasMenor40++;            
        }
        System.out.println("-----------------------------------------------");
        System.out.println("RESULTADOS DEL CESO");
        System.out.println("-----------------------------------------------");
        System.out.println("-----------------------------------------------");
        System.out.println("a.	Número de vehículos cuyo modelo sea anterior al año 2000: "+ant2000);
        System.out.println("b.	Número de vehículos cuyo modelo sea a partir del año 2000 y cuya capacidad sea menor de 40 pasajeros: "+des2000Menor40);
        System.out.println("c.	Número de buses cuyo modelo sea posterior al año 2000 con capacidad mayor a 40 pasajeros: "+busDes2000May40);
        System.out.println("d.	Número de buses cuyo modelo sea anterior al año 2000 con capacidad mayor de 40 pasajeros: "+busAnt2000May40);
        System.out.println("e.	Número de busetas con capacidad menor de 40 pasajeros: "+busetasMenor40);
        System.out.println("f.	El total de vehículos de la empresa: "+totalVehiculos);
        System.out.println("-----------------------------------------------");        
    }
    public static String validarNumero(String numero)
    {
        if(numero.isEmpty() || numero.equals(null) || numero.length() == 0) return "El numero es requerido";
        if(numero.length()<1 || numero.length() > 4) return "Solo numeros de 0 a 9999";
        if(!numero.matches("^[0-9]+$")) return "Datos incorrectos. Solo se permiten numeros enteros positivos";        
        return "";
    }
}
