/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mis_notas;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author User
 */
public class Mis_notas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
     
        String nombreArchivo = "mis_notas.txt";

     
        try {
                    FileWriter fw = new FileWriter(nombreArchivo);
            PrintWriter pw = new PrintWriter(fw);

            pw.println("Hoy aprendí a manejar archivos en Java.");
            pw.println("Es importante cerrar siempre los recursos.");
            pw.println("El uso de BufferedReader facilita la lectura línea por línea.");

            pw.close();
            fw.close();

            System.out.println("Archivo escrito correctamente.\n");

        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));

            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}

    
    
