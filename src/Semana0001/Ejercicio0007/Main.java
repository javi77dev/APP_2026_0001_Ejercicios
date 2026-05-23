/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Semana0001.Ejercicio0007;

import static Semana0001.Ejercicio0006.Main.validarNumero;
import java.util.Scanner;

/**
 *
 * @author Xavier
 */
public class Main {

    /**
     
    */
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        String ingrNumero, edadEstudiante, sexoEstudiante, carreEstudiante;
        boolean val = false;
        System.out.println("-----------------------------------------------");
        System.out.println(" INGRESAR NUMERO DE VEHICULOS ");
        System.out.println("-----------------------------------------------");                
        int edadTecnologia = 0;
        int cantiTecnologia = 0;
        int totalHombresUniversidad = 0;
        int totalMujeresTecnologia = 0;
        //INGREAR NUMERO                
        val=false;
        do
        {
            System.out.print("1. INGRESAR UN NUMERO DE ESTUDIANTES: ");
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
            System.out.println("INGRESAR ESTUDUANTE: "+(a+1));
            System.out.println("-----------------------------------------------");
            //INGREAR EDAD
            val=false;
            do
            {
                System.out.print("1. INGRESAR EDAD: ");
                edadEstudiante = data.nextLine();
                if(validarNumero(edadEstudiante).equals("")) {
                    System.out.println("-----------------------------------------------");
                    System.out.println("CORRECTO");
                    System.out.println("-----------------------------------------------");
                    val = true;
                } else {
                    System.out.println("-----------------------------------------------");
                    System.out.println(validarNumero(edadEstudiante));
                    System.out.println("-----------------------------------------------");
                    val = false;
                }
            } while (!val);
            //INGREAR NUMERO            
            //INGRESAR SEXO
            val=false;
            do{
                System.out.println("-----------------------------------------------");
                System.out.println("¿CUAL ES EL SEXO DEL ESTUDIANTE?");
                System.out.println("1. FEMENINO");
                System.out.println("2. MASCULINO");
                System.out.println("-----------------------------------------------");
                System.out.print("ELEGIR UNA OPCION: ");
                sexoEstudiante = data.nextLine();
                switch (sexoEstudiante)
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
            //INGRESAR SEXO
            //INGRESAR CARRERA
            val=false;
            do{
                System.out.println("-----------------------------------------------");
                System.out.println("¿SELECCCIONA EL TIPO DE CARRERA QUE TIENE?");
                System.out.println("1. TECNOLOGICA");
                System.out.println("2. OTRA CARRERA");
                System.out.println("-----------------------------------------------");
                System.out.print("ELEGIR UNA OPCION: ");
                carreEstudiante = data.nextLine();
                switch (carreEstudiante)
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
            if(carreEstudiante.equals("1")) 
            {
                edadTecnologia += Integer.parseInt(edadEstudiante);
                cantiTecnologia++;
                
            }
                
            if(sexoEstudiante.equals("2") && carreEstudiante.equals("2")) totalHombresUniversidad++;
            if(sexoEstudiante.equals("1") && carreEstudiante.equals("1")) totalMujeresTecnologia++;                                    
        }        
        double porcenHombresUniversidad = (totalHombresUniversidad*100)/Integer.parseInt(ingrNumero);
        double porcenMujeresTecnologia = (totalMujeresTecnologia*100)/Integer.parseInt(ingrNumero);                
        int promedio = edadTecnologia/cantiTecnologia;                                
        System.out.println("-----------------------------------------------");
        System.out.println("RESULTADOS DE ESTUDIANTES");
        System.out.println("-----------------------------------------------");
        System.out.println("-----------------------------------------------");
        System.out.println("a.	Promedio de edad de los estudiantes de Tecnología: "+promedio);                        
        System.out.println("b.	Porcentaje de hombres en la universidad: "+porcenHombresUniversidad+"%");
        System.out.println("b.	iii.	Porcentaje de mujeres que estudian tecnología: "+porcenMujeresTecnologia+"%");        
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
