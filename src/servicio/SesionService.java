package servicio;

import modelo.Sesion;
import persistencia.ArchivoSesion;
import java.util.*;


public class SesionService {
    private List<Sesion> sesiones;
    private Set<Long> ids;
    private ArchivoSesion archivoSesion;
    
    public SesionService() {
        this.archivoSesion = new ArchivoSesion();
        this.sesiones = archivoSesion.cargarSesiones();
        this.ids = new HashSet<>();
        
        for (Sesion s : sesiones) {
            ids.add(s.getIdSession());
        }
    }
    
    public void guardarCambios() {
        archivoSesion.guardarSesiones(sesiones);
    }
    
    public List<Sesion> listarSesiones() {
        return new ArrayList<>(sesiones);
    }
    
    public void registrarSesion(Sesion sesion) {
        
        validarSesion(sesion);
        
        sesiones.add(sesion);
        ids.add(sesion.getIdSession());
        guardarCambios();
    }
    
    private void validarSesion(Sesion sesion) {
        // Validar ID duplicado
        if (ids.contains(sesion.getIdSession())) {
            throw new IllegalArgumentException(" El id de la sesion ya existe");
        }
        
        // Validar duración mayor a cero
        if (sesion.getDurMin() <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor a cero");
        }
        
        // Validar datos no negativos
        if (sesion.getDatosMB() < 0) {
            throw new IllegalArgumentException("Los datos consumidos no pueden ser negativos");
        }
        
        // Validar tipo de conexión
        String tipo = sesion.getTipo().toUpperCase();
        if (!tipo.equals("FIBRA") && !tipo.equals("CABLE") && !tipo.equals("INALAMBRICO")) {
            throw new IllegalArgumentException("Ddbe ser FIBRA, CABLE o INALAMBRICO");
        }
 
    }
    public long totalDatosPorUsuario(String usuario) {
        return sesiones.stream()
                .filter(s -> s.getUsuario().equalsIgnoreCase(usuario)).mapToLong(Sesion::getDatosMB).sum();
    }
    
    public int totalMinPorUsuario(String usuario) {
        return sesiones.stream()
                .filter(s -> s.getUsuario().equalsIgnoreCase(usuario)).mapToInt(Sesion::getDurMin).sum();
    }
    
    public Map<String, long[]> resumenPorUsuario() {
        Map<String, long[]> resumen = new HashMap<>();
        
        for (Sesion s : sesiones) {
            String usuario = s.getUsuario().toLowerCase();
            long[] datos = resumen.get(usuario);
            
            if (datos == null) {
                datos = new long[]{0, 0};
                resumen.put(usuario, datos);
            }
            
            datos[0] += s.getDatosMB();
            datos[1] += s.getDurMin();
        }
        
        return resumen;
    }
}