/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa1_busqueda2d;

/**
 *
 * @author JOEL REINOSO
 */
public class Programa1_Busqueda2D {
    
    // Metodo para buscar el valor 
     static int[] buscarvalor(int[][] mat, int valor) {
           for (int i = 0; i < mat.length; i++) {
               for (int j = 0; j < mat[i].length; j++) {
                   if (mat[i][j] == valor) {return new int[]{i, j};
                   }
               }
           }
         return new int[]{-1,-1};     
    }
    
     public static void main(String[] args) {
     //Declaracion de la matriz de numeros pares
       int[][] mat = {
           {0,2,4},
           {6,8,10},
           {12,14,16}}; 
        //Impresion de la matriz
        for (int[] mat1 : mat) {
            for (int j = 0; j < mat1.length; j++) {
                System.out.print(mat1[j] + (j == mat1.length - 1 ? "" : " "));
            }
            System.out.println();
        }
        //Salto de linea 
          System.out.println();
          
        //Declarando variable de busqueda del valor
        int busqueda = 12;
        
        System.out.println("El valor a buscar es " +busqueda);

        //Llamada al metodo de busqueda
        int[] pos = buscarvalor(mat, busqueda);

        //Impresion busqueda
        if (pos[0] != -1) {
            System.out.println("La posicion del valor es [" + pos[0] + ", " + pos[1] + "]");
            } 
          else { System.out.println("El valor no existe");      
          }    
     }

}

  