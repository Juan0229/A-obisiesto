/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package año.bisiesto;
import java.util.Scanner;
/**
 *
 * @author Aprendiz
 */
public class AñoBisiesto {
    /**
     * @param args the command line arguments
     */
public static void main (String[] args){
    Scanner input = new Scanner(System.in);
    System.out.println("ingresa un anio");
    int anio = input.nextInt();
    for (int  i = anio + 1 , count = 0; count < 30; i++ ){
        if (bisiesto(i)){
            System.out.println(i);
            count++;
        }
    }
}  
public static boolean bisiesto(int año){
        return (año % 4 == 0 && año % 100 != 0) || año % 400 == 0;
    }
}
