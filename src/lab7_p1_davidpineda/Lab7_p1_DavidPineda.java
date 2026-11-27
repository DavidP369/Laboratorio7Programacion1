/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab7_p1_davidpineda;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author daveh
 */
public class Lab7_p1_DavidPineda {
    public static  int[] generarTemperaturas(int minTemp, int maxTemp){
        
        Scanner leer = new Scanner(System.in);
        Random rnd = new Random();
        
        System.out.println("Ingrese la temperatura minima(0 a 45)");
        minTemp = leer.nextInt();
        System.out.println("Ingrese la temperatura maxima (0 a 45)");
        maxTemp = leer.nextInt();
        
        if (minTemp < 0 || maxTemp >45) {
            System.out.println("Numeros invalidos");
            
        }
        if (minTemp > maxTemp) {
            System.out.println("temperaturas invalidas");
        }
        

        
        
        
        
        int [] filaT = new int[rnd.nextInt(minTemp,maxTemp)];
        
        
        
        
        return filaT;
    }
    
    public static Integer[] ContarPicos(){
        generarTemperaturas(0, 0);
        
    }
        
        
        
        
       
        
        
    }
    
     public static Integer[][] GenerarMatriz(int rows, int columns) {
        
        if (rows <= 0 || columns <= 0) {
            return null;
        }
        
        return new Integer[rows][columns];      
    
    
    
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int menuOpc;
        Scanner leer = new Scanner(System.in);

        String menu = """
                      --- Menu de opciones ---
                      0. Salir 
                      1. Estacion Metodorologica
                      2. Combitriz
                      3. Mapa de Tesoro
                      
                      """;
        System.out.println(menu);
        System.out.println("Ingrese opcion :");
        menuOpc = leer.nextInt();
        
        do {
            switch (menuOpc) {
                case 1 -> {
                    do {
                        
                    } while (true);
                    
                }
                
                case 2 -> {
                    
                }
                
                case 3 -> {
                    
                }
                default -> {
                    System.out.println("Numero invalido");
                }
            }
            
        } while (menuOpc !=0);
        System.out.println("Fin de programa");
        
        
        
    }
    
}
