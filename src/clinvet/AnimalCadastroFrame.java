package clinvet;

import clinvet.model.Animal;
import clinvet.model.Tutor;
import clinvet.dao.AnimalDAO;
import clinvet.dao.TutorDAO;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class AnimalCadastroFrame extends JFrame {
    
    private JTextField txtNome, txtEspecie, txtRaca, txtIdade, txtCor;
    private JComboBox<Tutor> comboTutor;
    private DefaultComboBoxModel<Tutor> comboModel;
    
    public AnimalCadastroFrame() {
        initComponents();
        carregarTutores();
    }
    
    private void initComponents() {
        setTitle("VetClinic - Cadastro de Animal");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setResizable(true);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UIStyles.CINZA_FUNDO);
        
        // === TOPO ===
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        
        JLabel lblTitulo = new JLabel("Cadastro de Animal");
        lblTitulo.setFont(UIStyles.FONTE_TITULO);
        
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
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        int linha = 0;
        
        // Nome
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Nome do Animal *"), gbc);
        
        txtNome = new JTextField(20);
        txtNome.setFont(UIStyles.FONTE_NORMAL);
        txtNome.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        formPanel.add(txtNome, gbc);
        
        linha++;
        
        // Espécie
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Espécie *"), gbc);
        
        txtEspecie = new JTextField(15);
        txtEspecie.setFont(UIStyles.FONTE_NORMAL);
        txtEspecie.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        gbc.gridx = 1;
        gbc.gridwidth = 1;
        formPanel.add(txtEspecie, gbc);
        
        // Raça
        gbc.gridx = 2;
        formPanel.add(new JLabel("Raça"), gbc);
        
        txtRaca = new JTextField(15);
        txtRaca.setFont(UIStyles.FONTE_NORMAL);
        txtRaca.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        gbc.gridx = 3;
        formPanel.add(txtRaca, gbc);
        
        linha++;
        
        // Idade
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Idade"), gbc);
        
        txtIdade = new JTextField(5);
        txtIdade.setFont(UIStyles.FONTE_NORMAL);
        txtIdade.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        gbc.gridx = 1;
        formPanel.add(txtIdade, gbc);
        
        // Cor
        gbc.gridx = 2;
        formPanel.add(new JLabel("Cor"), gbc);
        
        txtCor = new JTextField(15);
        txtCor.setFont(UIStyles.FONTE_NORMAL);
        txtCor.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        gbc.gridx = 3;
        formPanel.add(txtCor, gbc);
        
        linha++;
        
        // Tutor
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Tutor *"), gbc);
        
        comboModel = new DefaultComboBoxModel<>();
        comboTutor = new JComboBox<>(comboModel);
        comboTutor.setFont(UIStyles.FONTE_NORMAL);
        comboTutor.setBackground(Color.WHITE);
        comboTutor.setBorder(BorderFactory.createLineBorder(UIStyles.CINZA_BORDA));
        comboTutor.setPreferredSize(new Dimension(300, 40));
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        formPanel.add(comboTutor, gbc);
        
        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setBackground(UIStyles.CINZA_FUNDO);
        centerWrapper.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        centerWrapper.add(formPanel, BorderLayout.CENTER);
        
        // === RODAPÉ ===
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 15));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UIStyles.CINZA_BORDA));
        
        JButton btnCancelar = UIStyles.criarBotaoSecundario("Cancelar");
        JButton btnCadastrar = UIStyles.criarBotaoPadrao("Cadastrar");
        
        bottomPanel.add(btnCancelar);
        bottomPanel.add(btnCadastrar);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerWrapper, BorderLayout.CENTER);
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
        
        btnCadastrar.addActionListener(e -> {
            // Validações
            if (txtNome.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome do animal é obrigatório!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (txtEspecie.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Espécie é obrigatória!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (comboTutor.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Selecione um tutor!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Criar objeto Animal
            Animal animal = new Animal();
            animal.setNome(txtNome.getText().trim());
            animal.setEspecie(txtEspecie.getText().trim());
            animal.setRaca(txtRaca.getText().trim());
            
            // Idade
            try {
                animal.setIdade(Integer.parseInt(txtIdade.getText().trim()));
            } catch (NumberFormatException ex) {
                animal.setIdade(0);
            }
            
            animal.setCor(txtCor.getText().trim());
            animal.setTutor((Tutor) comboTutor.getSelectedItem());
            
            try {
                AnimalDAO dao = new AnimalDAO();
                dao.inserir(animal);
                
                JOptionPane.showMessageDialog(this,
                    "Animal cadastrado com sucesso!\nID: " + animal.getId(),
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);
                
                new DashboardFrame().setVisible(true);
                dispose();
                
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                    "Erro ao salvar: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }
    
    private void carregarTutores() {
        try {
            TutorDAO dao = new TutorDAO();
            List<Tutor> tutores = dao.listarTodos();
            
            comboModel.removeAllElements();
            for (Tutor t : tutores) {
                comboModel.addElement(t);
            }
            
            // Se quiser um item em branco no início
            // comboModel.insertElementAt(null, 0);
            
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Erro ao carregar tutores: " + ex.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}