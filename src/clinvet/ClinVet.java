package clinvet;

import javax.swing.*;

public class ClinVet {
    
    public static void main(String[] args) {
        // Configurar a aparência para o sistema (opcional)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Iniciar pela tela de login
        java.awt.EventQueue.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}