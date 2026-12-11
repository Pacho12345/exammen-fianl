package com.example.ProyectFinal;

import Diseños.MenuPrincipal;
import database.database;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class App {
    public String getGreeting() {
        return "Sistema de Gestión - Fábrica de Calzado";
    }

    public static void main(String[] args) {
        database.inicializarDatos();
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // Usa el LookAndFeel por defecto del sistema
        }
        SwingUtilities.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }
}
