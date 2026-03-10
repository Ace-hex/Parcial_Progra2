package persistencia;

import modelo.Sesion;
import java.io.*;
import java.util.*;

public class ArchivoSesion {
    private static final String ARCHIVO = "sesiones.txt";
    
    public List<Sesion> cargarSesiones() {
        List<Sesion> sesiones = new ArrayList<>();
        File archivo = new File(ARCHIVO);
        
        if (!archivo.exists()) {
            return sesiones;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    sesiones.add(Sesion.fromString(linea));
                }
            }
        } catch (IOException e) {
            System.err.println("error cuando carga el archivo: " + e.getMessage());
        }
        
        return sesiones;
    }
    
    public void guardarSesiones(List<Sesion> sesiones) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Sesion sesion : sesiones) {
                writer.write(sesion.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("error cuando guardar el archivo: " + e.getMessage());
        }
    }
}