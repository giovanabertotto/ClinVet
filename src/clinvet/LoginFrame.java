package clinvet;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    
    private JTextField txtEmail;
    private JPasswordField txtSenha;
    
    public LoginFrame() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("VetClinic - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setResizable(false);
        setResizable(true); 
        
        // Painel principal com gradiente
        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        mainPanel.setBackground(UIStyles.CINZA_FUNDO);
        
        // === LADO ESQUERDO (FORMULÁRIO) ===
        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBackground(Color.WHITE);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 50, 10, 50);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        
        // Logo
        JLabel lblLogo = new JLabel("VetClinic");
        lblLogo.setFont(UIStyles.FONTE_TITULO);
        lblLogo.setForeground(UIStyles.AZUL_PRINCIPAL);
        gbc.gridy = 0;
        gbc.insets = new Insets(50, 50, 5, 50);
        leftPanel.add(lblLogo, gbc);
        
        // Bem-vindo
        JLabel lblWelcome = new JLabel("Bem-vindo de volta");
        lblWelcome.setFont(new Font("Inter", Font.PLAIN, 20));
        lblWelcome.setForeground(UIStyles.TEXTO_PRINCIPAL);
        gbc.gridy = 1;
        gbc.insets = new Insets(5, 50, 5, 50);
        leftPanel.add(lblWelcome, gbc);
        
        JLabel lblInstruction = new JLabel("Por favor, insira seus dados para continuar");
        lblInstruction.setFont(UIStyles.FONTE_PEQUENA);
        lblInstruction.setForeground(UIStyles.TEXTO_SECUNDARIO);
        gbc.gridy = 2;
        leftPanel.add(lblInstruction, gbc);
        
        // Tabs
        JPanel tabPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        tabPanel.setBackground(Color.WHITE);
        
        JLabel lblEntrar = new JLabel("Entrar");
        lblEntrar.setFont(UIStyles.FONTE_SUBTITULO);
        lblEntrar.setForeground(UIStyles.AZUL_PRINCIPAL);
        
        JLabel lblCadastrar = new JLabel("Cadastrar");
        lblCadastrar.setFont(UIStyles.FONTE_NORMAL);
        lblCadastrar.setForeground(UIStyles.TEXTO_SECUNDARIO);
        
        tabPanel.add(lblEntrar);
        tabPanel.add(lblCadastrar);
        
        gbc.gridy = 3;
        gbc.insets = new Insets(30, 50, 20, 50);
        leftPanel.add(tabPanel, gbc);
        
        // Email
        JLabel lblEmail = new JLabel("Endereço de E-mail");
        lblEmail.setFont(UIStyles.FONTE_NORMAL);
        lblEmail.setForeground(UIStyles.TEXTO_PRINCIPAL);
        gbc.gridy = 4;
        gbc.insets = new Insets(10, 50, 5, 50);
        leftPanel.add(lblEmail, gbc);
        
        txtEmail = new JTextField("seu@email.com");
        txtEmail.setFont(UIStyles.FONTE_NORMAL);
        txtEmail.setPreferredSize(new Dimension(400, 45));
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        gbc.gridy = 5;
        gbc.insets = new Insets(5, 50, 10, 50);
        leftPanel.add(txtEmail, gbc);
        
        // Senha
        JLabel lblSenha = new JLabel("Senha");
        lblSenha.setFont(UIStyles.FONTE_NORMAL);
        lblSenha.setForeground(UIStyles.TEXTO_PRINCIPAL);
        gbc.gridy = 6;
        gbc.insets = new Insets(10, 50, 5, 50);
        leftPanel.add(lblSenha, gbc);
        
        txtSenha = new JPasswordField();
        txtSenha.setFont(UIStyles.FONTE_NORMAL);
        txtSenha.setPreferredSize(new Dimension(400, 45));
        txtSenha.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        gbc.gridy = 7;
        gbc.insets = new Insets(5, 50, 5, 50);
        leftPanel.add(txtSenha, gbc);
        
        // Esqueci senha
        JLabel lblEsqueci = new JLabel("Esqueci minha senha");
        lblEsqueci.setFont(UIStyles.FONTE_PEQUENA);
        lblEsqueci.setForeground(UIStyles.AZUL_PRINCIPAL);
        lblEsqueci.setHorizontalAlignment(SwingConstants.RIGHT);
        lblEsqueci.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridy = 8;
        gbc.insets = new Insets(5, 50, 20, 50);
        leftPanel.add(lblEsqueci, gbc);
        
        // Botão Entrar
        JButton btnEntrar = UIStyles.criarBotaoPadrao("Entrar");
        btnEntrar.setPreferredSize(new Dimension(400, 50));
        btnEntrar.setFont(new Font("Inter", Font.BOLD, 18));
        
        btnEntrar.addActionListener(e -> {
            new DashboardFrame().setVisible(true);
            dispose();
        });
        
        gbc.gridy = 9;
        gbc.insets = new Insets(10, 50, 20, 50);
        leftPanel.add(btnEntrar, gbc);
        
        // Ou continue com
        JLabel lblOu = new JLabel("Ou continue com");
        lblOu.setFont(UIStyles.FONTE_PEQUENA);
        lblOu.setForeground(UIStyles.TEXTO_SECUNDARIO);
        lblOu.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 10;
        gbc.insets = new Insets(10, 50, 20, 50);
        leftPanel.add(lblOu, gbc);
        
        // === LADO DIREITO (ILUSTRAÇÃO) ===
        JPanel rightPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Fundo gradiente
                GradientPaint gp = new GradientPaint(
                    0, 0, UIStyles.AZUL_PRINCIPAL,
                    getWidth(), getHeight(), new Color(100, 181, 246)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Elementos decorativos
                g2d.setColor(new Color(255, 255, 255, 50));
                g2d.setStroke(new BasicStroke(2));
                
                // Desenho do cachorro
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(3));
                
                // Cabeça
                g2d.drawOval(250, 200, 150, 150);
                // Orelhas
                g2d.drawLine(280, 220, 260, 160);
                g2d.drawLine(370, 220, 390, 160);
                // Olhos
                g2d.fillOval(290, 270, 15, 15);
                g2d.fillOval(345, 270, 15, 15);
                // Focinho
                g2d.drawOval(315, 320, 25, 15);
                
                // Texto VetClinic
                g2d.setFont(new Font("Inter", Font.BOLD, 60));
                g2d.setColor(new Color(255, 255, 255, 100));
                g2d.drawString("VetClinic", 150, 550);
            }
        };
        
        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);
        
        add(mainPanel);
        
        // Ações
        lblCadastrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JOptionPane.showMessageDialog(LoginFrame.this,
                    "Tela de cadastro (em desenvolvimento)",
                    "Cadastrar",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        lblEsqueci.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JOptionPane.showMessageDialog(LoginFrame.this,
                    "Enviaremos um link de recuperação para seu e-mail.",
                    "Recuperar senha",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
}