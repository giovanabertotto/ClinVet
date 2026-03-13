package clinvet;

import clinvet.model.Tutor;
import clinvet.model.Animal;
import clinvet.dao.TutorDAO;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TutorCadastroFrame extends JFrame {
    
    private JTabbedPane tabbedPane;
    private JTextField txtNome, txtCpf, txtTelefone, txtEmail, txtEndereco;
    private JTextField txtCep, txtLogradouro, txtNumero, txtComplemento, txtBairro, txtCidade, txtUf;
    private DefaultListModel<String> listaAnimaisModel;
    private JList<String> listaAnimais;
    private List<Animal> animaisTemp;
    
    public TutorCadastroFrame() {
        this.animaisTemp = new ArrayList<>();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("VetClinic - Tútores > Cadastro de Tutor");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UIStyles.CINZA_FUNDO);
        
        // === TOPO ===
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        
        JLabel lblBreadcrumb = new JLabel("Tútores > Cadastro de Tutor");
        lblBreadcrumb.setFont(UIStyles.FONTE_PEQUENA);
        lblBreadcrumb.setForeground(UIStyles.TEXTO_SECUNDARIO);
        
        JLabel lblTitulo = new JLabel("Cadastro de Tutor");
        lblTitulo.setFont(UIStyles.FONTE_TITULO);
        lblTitulo.setForeground(UIStyles.TEXTO_PRINCIPAL);
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(Color.WHITE);
        titlePanel.add(lblBreadcrumb, BorderLayout.NORTH);
        titlePanel.add(lblTitulo, BorderLayout.CENTER);
        
        JButton btnVoltar = new JButton("← Voltar");
        btnVoltar.setFont(UIStyles.FONTE_NORMAL);
        btnVoltar.setForeground(Color.WHITE);
        btnVoltar.setBackground(UIStyles.AZUL_PRINCIPAL);
        btnVoltar.setFocusPainted(false);
        btnVoltar.setBorderPainted(false);
        btnVoltar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        topPanel.add(titlePanel, BorderLayout.WEST);
        topPanel.add(btnVoltar, BorderLayout.EAST);
        
        // === CENTRO (COM ABAS) ===
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(UIStyles.CINZA_FUNDO);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(UIStyles.FONTE_NORMAL);
        tabbedPane.setBackground(Color.WHITE);
        
        // Aba 1: Dados Pessoais
        JPanel panelDadosPessoais = criarPanelDadosPessoais();
        tabbedPane.addTab("Dados Pessoais", panelDadosPessoais);
        
        // Aba 2: Endereço
        JPanel panelEndereco = criarPanelEndereco();
        tabbedPane.addTab("Endereço", panelEndereco);
        
        // Aba 3: Animais
        JPanel panelAnimais = criarPanelAnimais();
        tabbedPane.addTab("Animais", panelAnimais);
        
        contentPanel.add(tabbedPane, BorderLayout.CENTER);
        
        // === RODAPÉ COM BOTÕES ===
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 15));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UIStyles.CINZA_BORDA));
        
        JButton btnCancelar = UIStyles.criarBotaoSecundario("Cancelar");
        JButton btnSalvar = UIStyles.criarBotaoPadrao("Salvar Cadastro");
        
        bottomPanel.add(btnCancelar);
        bottomPanel.add(btnSalvar);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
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
        
        // === AÇÃO DO BOTÃO SALVAR (AGORA FUNCIONAL COM BANCO DE DADOS) ===
        btnSalvar.addActionListener(e -> {
            // Validar campos obrigatórios
            if (txtNome.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Nome do tutor é obrigatório!",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Criar objeto Tutor com os dados da tela
            Tutor tutor = new Tutor();
            tutor.setNome(txtNome.getText());
            tutor.setCpf(txtCpf.getText());
            tutor.setTelefone(txtTelefone.getText());
            tutor.setEmail(txtEmail.getText());
            
            // Montar endereço completo (se tiver dados)
            String enderecoCompleto = "";
            if (!txtLogradouro.getText().trim().isEmpty()) {
                enderecoCompleto = txtLogradouro.getText();
                if (!txtNumero.getText().trim().isEmpty()) {
                    enderecoCompleto += ", " + txtNumero;
                }
                if (!txtComplemento.getText().trim().isEmpty() && !txtComplemento.getText().equals("Apto, Sala, etc.")) {
                    enderecoCompleto += " - " + txtComplemento;
                }
                if (!txtBairro.getText().trim().isEmpty() && !txtBairro.getText().equals("Bairro")) {
                    enderecoCompleto += ", " + txtBairro;
                }
                if (!txtCidade.getText().trim().isEmpty() && !txtCidade.getText().equals("Cidade")) {
                    enderecoCompleto += ", " + txtCidade;
                }
                if (!txtUf.getText().trim().isEmpty()) {
                    enderecoCompleto += "/" + txtUf;
                }
            }
            tutor.setEndereco(enderecoCompleto);

            try {
                // Salvar no banco de dados usando o DAO
                TutorDAO dao = new TutorDAO();
                dao.inserir(tutor);

                // Mostrar mensagem de sucesso com o ID gerado
                JOptionPane.showMessageDialog(this,
                    "Tutor cadastrado com sucesso!\nID: " + tutor.getId() + "\nNome: " + tutor.getNome(),
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);

                // Voltar para o dashboard
                new DashboardFrame().setVisible(true);
                dispose();

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                    "Erro ao salvar no banco de dados:\n" + ex.getMessage(),
                    "Erro de Banco",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
        
        // Ação do botão adicionar animal
        JButton btnAdicionarAnimal = new JButton("+ Adicionar Animal");
        btnAdicionarAnimal.setFont(UIStyles.FONTE_NORMAL);
        btnAdicionarAnimal.setForeground(UIStyles.AZUL_PRINCIPAL);
        btnAdicionarAnimal.setBackground(Color.WHITE);
        btnAdicionarAnimal.setBorder(BorderFactory.createLineBorder(UIStyles.AZUL_PRINCIPAL));
        btnAdicionarAnimal.setFocusPainted(false);
        btnAdicionarAnimal.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnAdicionarAnimal.addActionListener(e -> {
            new AnimalCadastroFrame().setVisible(true);
            dispose();
        });
    }
    
    private JPanel criarPanelDadosPessoais() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Título da seção
        JLabel lblSecao = new JLabel("Dados Pessoais");
        lblSecao.setFont(UIStyles.FONTE_SUBTITULO);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblSecao, gbc);
        
        // Linha 1: Nome Completo
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panel.add(new JLabel("Nome Completo"), gbc);
        
        txtNome = new JTextField();
        txtNome.setFont(UIStyles.FONTE_NORMAL);
        txtNome.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(txtNome, gbc);
        
        // Placeholder
        JLabel placeholderNome = new JLabel("Ex: João da Silva");
        placeholderNome.setFont(UIStyles.FONTE_PEQUENA);
        placeholderNome.setForeground(UIStyles.TEXTO_SECUNDARIO);
        gbc.gridy = 2;
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(placeholderNome, gbc);
        
        // Linha 2: CPF
        gbc.gridwidth = 1;
        gbc.gridy = 3;
        gbc.gridx = 0;
        panel.add(new JLabel("CPF"), gbc);
        
        txtCpf = new JTextField();
        txtCpf.setFont(UIStyles.FONTE_NORMAL);
        txtCpf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(txtCpf, gbc);
        
        JLabel placeholderCpf = new JLabel("000.000.000-00");
        placeholderCpf.setFont(UIStyles.FONTE_PEQUENA);
        placeholderCpf.setForeground(UIStyles.TEXTO_SECUNDARIO);
        gbc.gridy = 4;
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(placeholderCpf, gbc);
        
        // Linha 3: Telefone
        gbc.gridwidth = 1;
        gbc.gridy = 5;
        gbc.gridx = 0;
        panel.add(new JLabel("Telefone"), gbc);
        
        txtTelefone = new JTextField();
        txtTelefone.setFont(UIStyles.FONTE_NORMAL);
        txtTelefone.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(txtTelefone, gbc);
        
        JLabel placeholderTel = new JLabel("(00) 00000-0000");
        placeholderTel.setFont(UIStyles.FONTE_PEQUENA);
        placeholderTel.setForeground(UIStyles.TEXTO_SECUNDARIO);
        gbc.gridy = 6;
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(placeholderTel, gbc);
        
        // Linha 4: E-mail
        gbc.gridwidth = 1;
        gbc.gridy = 7;
        gbc.gridx = 0;
        panel.add(new JLabel("E-mail"), gbc);
        
        txtEmail = new JTextField();
        txtEmail.setFont(UIStyles.FONTE_NORMAL);
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(txtEmail, gbc);
        
        JLabel placeholderEmail = new JLabel("joao@exemplo.com");
        placeholderEmail.setFont(UIStyles.FONTE_PEQUENA);
        placeholderEmail.setForeground(UIStyles.TEXTO_SECUNDARIO);
        gbc.gridy = 8;
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(placeholderEmail, gbc);
        
        return panel;
    }
    
    private JPanel criarPanelEndereco() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Título
        JLabel lblSecao = new JLabel("Endereço");
        lblSecao.setFont(UIStyles.FONTE_SUBTITULO);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        panel.add(lblSecao, gbc);
        
        // Linha CEP
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panel.add(new JLabel("CEP"), gbc);
        
        txtCep = new JTextField();
        txtCep.setFont(UIStyles.FONTE_NORMAL);
        txtCep.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 1;
        panel.add(txtCep, gbc);
        
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setFont(UIStyles.FONTE_PEQUENA);
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setBackground(UIStyles.AZUL_PRINCIPAL);
        btnBuscar.setFocusPainted(false);
        btnBuscar.setBorderPainted(false);
        gbc.gridx = 2;
        panel.add(btnBuscar, gbc);
        
        // Logradouro
        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(new JLabel("Logradouro"), gbc);
        
        txtLogradouro = new JTextField();
        txtLogradouro.setFont(UIStyles.FONTE_NORMAL);
        txtLogradouro.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(txtLogradouro, gbc);
        
        // Número e Complemento (mesma linha)
        gbc.gridwidth = 1;
        gbc.gridy = 3;
        gbc.gridx = 0;
        panel.add(new JLabel("Número"), gbc);
        
        txtNumero = new JTextField("123");
        txtNumero.setFont(UIStyles.FONTE_NORMAL);
        txtNumero.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 1;
        panel.add(txtNumero, gbc);
        
        gbc.gridx = 2;
        panel.add(new JLabel("Complemento"), gbc);
        
        txtComplemento = new JTextField("Apto, Sala, etc.");
        txtComplemento.setFont(UIStyles.FONTE_NORMAL);
        txtComplemento.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 3;
        panel.add(txtComplemento, gbc);
        
        // Bairro
        gbc.gridy = 4;
        gbc.gridx = 0;
        panel.add(new JLabel("Bairro"), gbc);
        
        txtBairro = new JTextField("Bairro");
        txtBairro.setFont(UIStyles.FONTE_NORMAL);
        txtBairro.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        panel.add(txtBairro, gbc);
        
        // Cidade/UF
        gbc.gridwidth = 1;
        gbc.gridy = 5;
        gbc.gridx = 0;
        panel.add(new JLabel("Cidade/UF"), gbc);
        
        txtCidade = new JTextField("Cidade");
        txtCidade.setFont(UIStyles.FONTE_NORMAL);
        txtCidade.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 1;
        panel.add(txtCidade, gbc);
        
        txtUf = new JTextField("SP");
        txtUf.setFont(UIStyles.FONTE_NORMAL);
        txtUf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        gbc.gridx = 2;
        gbc.gridwidth = 1;
        panel.add(txtUf, gbc);
        
        btnBuscar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Buscando CEP: " + txtCep.getText() + "\n(Simulação de busca)",
                "Buscar CEP",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Simular preenchimento
            txtLogradouro.setText("Rua das Flores");
            txtBairro.setText("Centro");
            txtCidade.setText("São Paulo");
            txtUf.setText("SP");
        });
        
        return panel;
    }
    
    private JPanel criarPanelAnimais() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        JLabel lblSecao = new JLabel("Animais do Tutor");
        lblSecao.setFont(UIStyles.FONTE_SUBTITULO);
        
        // Lista de animais
        listaAnimaisModel = new DefaultListModel<>();
        listaAnimaisModel.addElement("Rex • Cachorro • Vira-lata • 3 anos");
        listaAnimaisModel.addElement("Mini • Gato • Siamês • 1 ano");
        
        listaAnimais = new JList<>(listaAnimaisModel);
        listaAnimais.setFont(UIStyles.FONTE_NORMAL);
        listaAnimais.setBorder(BorderFactory.createLineBorder(UIStyles.CINZA_BORDA));
        
        JScrollPane scroll = new JScrollPane(listaAnimais);
        scroll.setPreferredSize(new Dimension(400, 200));
        
        // Botão adicionar
        JButton btnAdicionar = new JButton("+ Adicionar Animal");
        btnAdicionar.setFont(UIStyles.FONTE_NORMAL);
        btnAdicionar.setForeground(UIStyles.AZUL_PRINCIPAL);
        btnAdicionar.setBackground(Color.WHITE);
        btnAdicionar.setBorder(BorderFactory.createLineBorder(UIStyles.AZUL_PRINCIPAL));
        btnAdicionar.setFocusPainted(false);
        btnAdicionar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnAdicionar.addActionListener(e -> {
            new AnimalCadastroFrame().setVisible(true);
            dispose();
        });
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.add(lblSecao, BorderLayout.WEST);
        topPanel.add(btnAdicionar, BorderLayout.EAST);
        
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        
        return panel;
    }
}