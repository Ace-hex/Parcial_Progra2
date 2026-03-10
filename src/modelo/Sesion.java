package modelo;

import java.time.LocalDate;
import java.util.Objects;

public class Sesion {
    private Long idSession;
    private String usuario;
    private LocalDate fecha;
    private Integer durMin;
    private Long datosMB;
    private String tipo;
    private String ip;
    
    public Sesion() {}
    
    public Sesion(Long idSession, String usuario, LocalDate fecha, Integer durMin, 
                  Long datosMB, String tipo, String ip) {
        this.idSession = idSession;
        this.usuario = usuario;
        this.fecha = fecha;
        this.durMin = durMin;
        this.datosMB = datosMB;
        this.tipo = tipo;
        this.ip = ip;
    }
    
    // Getters y Setters
    public Long getIdSession() { return idSession; }
    public void setIdSession(Long idSession) { this.idSession = idSession; }
    
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    
    public Integer getDurMin() { return durMin; }
    public void setDurMin(Integer durMin) { this.durMin = durMin; }
    
    public Long getDatosMB() { return datosMB; }
    public void setDatosMB(Long datosMB) { this.datosMB = datosMB; }
    
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    
    public String getIp() { return ip; }
    public void setIp(String ip) { this.ip = ip; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Sesion sesion = (Sesion) o;
        return Objects.equals(idSession, sesion.idSession);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(idSession);
    }
    
    @Override
    public String toString() {
        return idSession + "," + usuario + "," + fecha + "," + 
               durMin + "," + datosMB + "," + tipo + "," + ip;
    }
    
    public static Sesion fromString(String linea) {
        String[] partes = linea.split(",");
        Sesion sesion = new Sesion();
        sesion.setIdSession(Long.parseLong(partes[0]));
        sesion.setUsuario(partes[1]);
        sesion.setFecha(LocalDate.parse(partes[2]));
        sesion.setDurMin(Integer.parseInt(partes[3]));
        sesion.setDatosMB(Long.parseLong(partes[4]));
        sesion.setTipo(partes[5]);
        sesion.setIp(partes[6]);
        return sesion;
    }
}