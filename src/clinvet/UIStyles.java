package clinvet;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class UIStyles {
    
    // Cores
    public static final Color AZUL_PRINCIPAL = new Color(25, 118, 210); // #1976D2
    public static final Color AZUL_ESCURO = new Color(13, 71, 161); // #0D47A1
    public static final Color CINZA_FUNDO = new Color(245, 247, 250); // #F5F7FA
    public static final Color CINZA_BORDA = new Color(224, 224, 224); // #E0E0E0
    public static final Color TEXTO_PRINCIPAL = new Color(51, 51, 51); // #333333
    public static final Color TEXTO_SECUNDARIO = new Color(117, 117, 117); // #757575
    public static final Color VERDE_STATUS = new Color(76, 175, 80); // #4CAF50
    public static final Color VERMELHO_STATUS = new Color(244, 67, 54); // #F44336
    public static final Color AMARELO_PRIORIDADE = new Color(255, 193, 7); // #FFC107
    
    // Fontes
    public static final Font FONTE_TITULO = new Font("Inter", Font.BOLD, 32);
    public static final Font FONTE_SUBTITULO = new Font("Inter", Font.BOLD, 20);
    public static final Font FONTE_NORMAL = new Font("Inter", Font.PLAIN, 14);
    public static final Font FONTE_PEQUENA = new Font("Inter", Font.PLAIN, 12);
    public static final Font FONTE_METRICA = new Font("Inter", Font.BOLD, 36);
    
    // Métodos utilitários
    public static JButton criarBotaoPadrao(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(FONTE_NORMAL);
        btn.setForeground(Color.WHITE);
        btn.setBackground(AZUL_PRINCIPAL);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(150, 40));
        return btn;
    }
    
    public static JButton criarBotaoSecundario(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(FONTE_NORMAL);
        btn.setForeground(TEXTO_PRINCIPAL);
        btn.setBackground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(CINZA_BORDA));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(150, 40));
        return btn;
    }
    
    public static JPanel criarCard() {
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(CINZA_BORDA, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        return card;
    }
    
    public static JLabel criarMetricaLabel(String valor) {
        JLabel label = new JLabel(valor);
        label.setFont(FONTE_METRICA);
        label.setForeground(AZUL_PRINCIPAL);
        return label;
    }
}