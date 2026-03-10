package control;

import modelo.Sesion;
import servicio.SesionService;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class SesionController {
    private SesionService sesionService;
    
    public SesionController() {
        this.sesionService = new SesionService();
    }
    
    public List<Sesion> listarSesiones() {
        return sesionService.listarSesiones();
    }
    
    public String registrarSesion(Long id, String usuario, LocalDate fecha, 
                                   Integer durMin, Long datosMB, String tipo, String ip) {
        try {
            Sesion sesion = new Sesion(id, usuario, fecha, durMin, datosMB, tipo, ip);
            sesionService.registrarSesion(sesion);
            return "sesion registrada ";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }
    
    public long totalDatosUsuario(String usuario) {
        return sesionService.totalDatosPorUsuario(usuario);
    }
    
    public int totalMinUsuario(String usuario) {
        return sesionService.totalMinPorUsuario(usuario);
    }
    
    public Map<String, long[]> resumenUsuarios() {
        return sesionService.resumenPorUsuario();
    }
}