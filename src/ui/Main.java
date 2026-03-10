package ui;

import control.SesionController;
import modelo.Sesion;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private SesionController controller;
    private Scanner sc;
    
    public Main() {
        this.controller = new SesionController();
        this.sc = new Scanner(System.in);
    }
    
    public void iniciar() {
        while (true) {
            mostrarMenu();
            String op = sc.nextLine();
            
            switch (op) {
                case "1":
                    listarSesiones();
                    break;
                case "2":
                    registrarSesion();
                    break;
                case "3":
                    totalMBUsuario();
                    break;
                case "4":
                    totalMinUsuario();
                    break;
                case "5":
                    resumenUsuarios();
                    break;
                case "6":
                    System.out.println("chao");
                    return;
                default:
                    System.out.println("opcion no valida");
            }
        }
    }
    
    private void mostrarMenu() {
        System.out.println("\nUso de internet");
        System.out.println("1) lista de sesiones");
        System.out.println("2) registrar sesion");
        System.out.println("3) total mb por usuario");
        System.out.println("4) total min por usuario");
        System.out.println("5) resumen por usuario");
        System.out.println("6) salir");
        System.out.print("Opción: ");
    }
    
    private void listarSesiones() {
        List<Sesion> sesiones = controller.listarSesiones();
        if (sesiones.isEmpty()) {
            System.out.println("no hay sesiones registradas");
            return;
        }
        
        System.out.println("\nlista de sesiones");
        for (Sesion s : sesiones) {
            System.out.printf("id: %d | usuario: %s | fecha: %s | duracion: %d min | " +
                             "datos: %d MB | tipo: %s | IP: %s%n",
                             s.getIdSession(), s.getUsuario(), s.getFecha(),
                             s.getDurMin(), s.getDatosMB(), s.getTipo(), s.getIp());
        }
    }
    
    private void registrarSesion() {
        try {
            System.out.print("idSession: ");
            long id = Long.parseLong(sc.nextLine());
            
            System.out.print("usuario: ");
            String usuario = sc.nextLine();
            
            System.out.print("fecha (YYYY-MM-DD): ");
            LocalDate fecha = LocalDate.parse(sc.nextLine());
            
            System.out.print("durMin: ");
            int durMin = Integer.parseInt(sc.nextLine());
            
            System.out.print("datosMB: ");
            long datosMB = Long.parseLong(sc.nextLine());
            
            System.out.print("tipo FIBRA/CABLE/INALAMBRICO: ");
            String tipo = sc.nextLine().toUpperCase();
            
            System.out.print("ip: ");
            String ip = sc.nextLine();
            
            String resultado = controller.registrarSesion(id, usuario, fecha, durMin, datosMB, tipo, ip);
            System.out.println(resultado);
            
        } catch (NumberFormatException e) {
            System.out.println("el formato de numero incorrecto");
        } catch (DateTimeParseException e) {
            System.out.println("el formato de fecha es incorrecto usa YYYY-MM-DD");
        }
    }
    
    private void totalMBUsuario() {
        System.out.print("usuario: ");
        String usuario = sc.nextLine();
        long total = controller.totalDatosUsuario(usuario);
        System.out.println("total mb: " + total);
    }
    
    private void totalMinUsuario() {
        System.out.print("usuario: ");
        String usuario = sc.nextLine();
        int total = controller.totalMinUsuario(usuario);
        System.out.println("total min: " + total);
    }
    
    private void resumenUsuarios() {
        Map<String, long[]> resumen = controller.resumenUsuarios();
        if (resumen.isEmpty()) {
            System.out.println("no hay datos de usuarios");
            return;
        }
        
        System.out.println("\nresumen de usuario");
        for (Map.Entry<String, long[]> entry : resumen.entrySet()) {
            System.out.printf("%s -> %d MB | %d min%n", 
                            entry.getKey(), entry.getValue()[0], entry.getValue()[1]);
        }
    }
    
    public static void main(String[] args) {
        
        Main ui = new Main();
        ui.iniciar();
    }


}
