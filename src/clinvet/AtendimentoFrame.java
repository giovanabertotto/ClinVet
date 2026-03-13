package clinvet;

import clinvet.model.Atendimento;
import clinvet.model.Animal;
import clinvet.model.Tutor;
import clinvet.dao.AtendimentoDAO;
import clinvet.dao.AnimalDAO;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AtendimentoFrame extends JFrame {
    
    private JComboBox<Animal> comboAnimal;
    private DefaultComboBoxModel<Animal> comboModel;
    private JTextField txtData, txtHora;
    private JTextArea txtSintomas, txtDiagnostico, txtProcedimentos;
    private JLabel lblTutor, lblEspecie, lblIdade;
    
    public AtendimentoFrame() {
        initComponents();
        carregarAnimais();
    }
    
    private void initComponents() {
        setTitle("VetClinic - Novo Atendimento");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UIStyles.CINZA_FUNDO);
        
        // === TOPO ===
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        
        JLabel lblTitulo = new JLabel("Novo Atendimento");
        lblTitulo.setFont(UIStyles.FONTE_TITULO);
        lblTitulo.setForeground(UIStyles.TEXTO_PRINCIPAL);
        
        JButton btnVoltar = new JButton("← Voltar");
        btnVoltar.setFont(UIStyles.FONTE_NORMAL);
        btnVoltar.setForeground(Color.WHITE);
        btnVoltar.setBackground(UIStyles.AZUL_PRINCIPAL);
        btnVoltar.setFocusPainted(false);
        btnVoltar.setBorderPainted(false);
        btnVoltar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        topPanel.add(lblTitulo, BorderLayout.WEST);
        topPanel.add(btnVoltar, BorderLayout.EAST);
        
        // === CENTRO (FORMULÁRIO) ===
        JPanel formPanel = new JPanel(new BorderLayout());
        formPanel.setBackground(UIStyles.CINZA_FUNDO);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        // Card de seleção do animal
        JPanel cardSelecao = UIStyles.criarCard();
        cardSelecao.setLayout(new GridBagLayout());
        cardSelecao.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            "Selecionar Animal",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            UIStyles.FONTE_NORMAL,
            UIStyles.TEXTO_PRINCIPAL
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Combo de animais
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        cardSelecao.add(new JLabel("Animal:"), gbc);
        
        comboModel = new DefaultComboBoxModel<>();
        comboAnimal = new JComboBox<>(comboModel);
        comboAnimal.setFont(UIStyles.FONTE_NORMAL);
        comboAnimal.setBackground(Color.WHITE);
        comboAnimal.setBorder(BorderFactory.createLineBorder(UIStyles.CINZA_BORDA));
        comboAnimal.setPreferredSize(new Dimension(300, 40));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        cardSelecao.add(comboAnimal, gbc);
        
        // Info do tutor
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        cardSelecao.add(new JLabel("Tutor:"), gbc);
        
        lblTutor = new JLabel("Selecione um animal");
        lblTutor.setFont(UIStyles.FONTE_NORMAL);
        lblTutor.setForeground(UIStyles.TEXTO_SECUNDARIO);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        cardSelecao.add(lblTutor, gbc);
        
        // Espécie e idade
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        cardSelecao.add(new JLabel("Espécie:"), gbc);
        
        lblEspecie = new JLabel("-");
        lblEspecie.setFont(UIStyles.FONTE_NORMAL);
        gbc.gridx = 1;
        cardSelecao.add(lblEspecie, gbc);
        
        gbc.gridx = 2;
        cardSelecao.add(new JLabel("Idade:"), gbc);
        
        lblIdade = new JLabel("-");
        lblIdade.setFont(UIStyles.FONTE_NORMAL);
        gbc.gridx = 3;
        cardSelecao.add(lblIdade, gbc);
        
        // Data e Hora
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        cardSelecao.add(new JLabel("Data:"), gbc);
        
        LocalDateTime agora = LocalDateTime.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter htf = DateTimeFormatter.ofPattern("HH:mm");
        
        txtData = new JTextField(agora.format(dtf));
        txtData.setFont(UIStyles.FONTE_NORMAL);
        txtData.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 1;
        cardSelecao.add(txtData, gbc);
        
        gbc.gridx = 2;
        cardSelecao.add(new JLabel("Hora:"), gbc);
        
        txtHora = new JTextField(agora.format(htf));
        txtHora.setFont(UIStyles.FONTE_NORMAL);
        txtHora.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 3;
        cardSelecao.add(txtHora, gbc);
        
        // Card de Sintomas
        JPanel cardSintomas = UIStyles.criarCard();
        cardSintomas.setLayout(new BorderLayout());
        cardSintomas.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            "Sintomas",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            UIStyles.FONTE_NORMAL,
            UIStyles.TEXTO_PRINCIPAL
        ));
        
        txtSintomas = new JTextArea(5, 40);
        txtSintomas.setFont(UIStyles.FONTE_NORMAL);
        txtSintomas.setLineWrap(true);
        txtSintomas.setWrapStyleWord(true);
        txtSintomas.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        JScrollPane scrollSintomas = new JScrollPane(txtSintomas);
        scrollSintomas.setBorder(BorderFactory.createEmptyBorder());
        cardSintomas.add(scrollSintomas, BorderLayout.CENTER);
        
        // Card de Diagnóstico
        JPanel cardDiagnostico = UIStyles.criarCard();
        cardDiagnostico.setLayout(new BorderLayout());
        cardDiagnostico.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            "Diagnóstico",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            UIStyles.FONTE_NORMAL,
            UIStyles.TEXTO_PRINCIPAL
        ));
        
        txtDiagnostico = new JTextArea(3, 40);
        txtDiagnostico.setFont(UIStyles.FONTE_NORMAL);
        txtDiagnostico.setLineWrap(true);
        txtDiagnostico.setWrapStyleWord(true);
        txtDiagnostico.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        JScrollPane scrollDiagnostico = new JScrollPane(txtDiagnostico);
        scrollDiagnostico.setBorder(BorderFactory.createEmptyBorder());
        cardDiagnostico.add(scrollDiagnostico, BorderLayout.CENTER);
        
        // Card de Procedimentos
        JPanel cardProcedimentos = UIStyles.criarCard();
        cardProcedimentos.setLayout(new BorderLayout());
        cardProcedimentos.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            "Procedimentos / Prescrições",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            UIStyles.FONTE_NORMAL,
            UIStyles.TEXTO_PRINCIPAL
        ));
        
        txtProcedimentos = new JTextArea(4, 40);
        txtProcedimentos.setFont(UIStyles.FONTE_NORMAL);
        txtProcedimentos.setLineWrap(true);
        txtProcedimentos.setWrapStyleWord(true);
        txtProcedimentos.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        JScrollPane scrollProcedimentos = new JScrollPane(txtProcedimentos);
        scrollProcedimentos.setBorder(BorderFactory.createEmptyBorder());
        cardProcedimentos.add(scrollProcedimentos, BorderLayout.CENTER);
        
        // Painel para empilhar os cards
        JPanel cardsPanel = new JPanel();
        cardsPanel.setLayout(new BoxLayout(cardsPanel, BoxLayout.Y_AXIS));
        cardsPanel.setBackground(UIStyles.CINZA_FUNDO);
        
        cardsPanel.add(cardSelecao);
        cardsPanel.add(Box.createVerticalStrut(15));
        cardsPanel.add(cardSintomas);
        cardsPanel.add(Box.createVerticalStrut(15));
        cardsPanel.add(cardDiagnostico);
        cardsPanel.add(Box.createVerticalStrut(15));
        cardsPanel.add(cardProcedimentos);
        
        formPanel.add(cardsPanel, BorderLayout.CENTER);
        
        // === RODAPÉ COM BOTÕES ===
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 15));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UIStyles.CINZA_BORDA));
        
        JButton btnCancelar = UIStyles.criarBotaoSecundario("Cancelar");
        JButton btnSalvar = UIStyles.criarBotaoPadrao("Registrar Atendimento");
        
        bottomPanel.add(btnCancelar);
        bottomPanel.add(btnSalvar);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // === AÇÕES ===
        btnVoltar.addActionListener(e -> {
            new DashboardFrame().setVisible(true);
            dispose();
        });
        
        btnCancelar.addActionListener(e -> {
            new DashboardFrame().setVisible(true);
            dispose();
        });
        
        btnSalvar.addActionListener(e -> {
            if (comboAnimal.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this,
                    "Selecione um animal para o atendimento!",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Validar data e hora
            String dataStr = txtData.getText().trim();
            String horaStr = txtHora.getText().trim();
            
            if (dataStr.isEmpty() || horaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Data e hora são obrigatórios!",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                // Converter data e hora para LocalDateTime
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                LocalDateTime dataHora = LocalDateTime.parse(dataStr + " " + horaStr, formatter);
                
                Atendimento atendimento = new Atendimento();
                atendimento.setDataHora(dataHora);
                atendimento.setSintomas(txtSintomas.getText());
                atendimento.setDiagnostico(txtDiagnostico.getText());
                atendimento.setProcedimentos(txtProcedimentos.getText());
                atendimento.setAnimal((Animal) comboAnimal.getSelectedItem());
                
                AtendimentoDAO dao = new AtendimentoDAO();
                dao.inserir(atendimento);
                
                JOptionPane.showMessageDialog(this,
                    "Atendimento registrado com sucesso!\nID: " + atendimento.getId(),
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);
                
                new DashboardFrame().setVisible(true);
                dispose();
                
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                    "Erro ao registrar atendimento:\n" + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
        
        comboAnimal.addActionListener(e -> {
            Animal animal = (Animal) comboAnimal.getSelectedItem();
            if (animal != null && animal.getTutor() != null) {
                lblTutor.setText(animal.getTutor().getNome());
                lblEspecie.setText(animal.getEspecie());
                lblIdade.setText(animal.getIdade() + " anos");
            }
        });
    }
    
    private void carregarAnimais() {
        try {
            AnimalDAO dao = new AnimalDAO();
            List<Animal> animais = dao.listarTodos();
            
            comboModel.removeAllElements();
            for (Animal a : animais) {
                comboModel.addElement(a);
            }
            
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Erro ao carregar animais: " + ex.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Para mostrar o nome do animal no ComboBox
    static {
        UIManager.put("ComboBox.renderer", new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                if (value instanceof Animal) {
                    Animal a = (Animal) value;
                    value = a.getNome() + " (" + a.getEspecie() + " - Tutor: " + a.getTutor().getNome() + ")";
                }
                return super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            }
        });
    }
}