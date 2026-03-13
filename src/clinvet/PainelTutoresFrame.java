package clinvet;

import clinvet.model.Tutor;
import clinvet.dao.TutorDAO;
import clinvet.dao.AnimalDAO;
import clinvet.model.Animal;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class PainelTutoresFrame extends JFrame {
    
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JTextField txtBusca;
    private JButton btnBuscar, btnVoltar, btnNovo;
    private JLabel lblTotalTutores, lblTotalAnimais;
    
    public PainelTutoresFrame() {
        initComponents();
        carregarTutores();
        carregarMetricas();
    }
    
    private void initComponents() {
        setTitle("VetClinic - Gestão de Tutores");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UIStyles.CINZA_FUNDO);
        
        // === TOPO ===
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        
        JLabel lblTitulo = new JLabel("Gestão de Tutores");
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
        
        // === CARDS DE MÉTRICAS ===
        JPanel metricsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        metricsPanel.setBackground(UIStyles.CINZA_FUNDO);
        metricsPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));
        
        // Card 1: Total Tutores
        JPanel cardTotal = UIStyles.criarCard();
        cardTotal.setLayout(new BorderLayout());
        
        JLabel lblTotal = new JLabel("Total de Tutores");
        lblTotal.setFont(UIStyles.FONTE_PEQUENA);
        lblTotal.setForeground(UIStyles.TEXTO_SECUNDARIO);
        
        lblTotalTutores = new JLabel("0");
        lblTotalTutores.setFont(new Font("Inter", Font.BOLD, 36));
        lblTotalTutores.setForeground(UIStyles.AZUL_PRINCIPAL);
        
        cardTotal.add(lblTotal, BorderLayout.NORTH);
        cardTotal.add(lblTotalTutores, BorderLayout.CENTER);
        
        // Card 2: Total Animais
        JPanel cardAnimais = UIStyles.criarCard();
        cardAnimais.setLayout(new BorderLayout());
        
        JLabel lblAnimais = new JLabel("Animais Registrados");
        lblAnimais.setFont(UIStyles.FONTE_PEQUENA);
        lblAnimais.setForeground(UIStyles.TEXTO_SECUNDARIO);
        
        lblTotalAnimais = new JLabel("0");
        lblTotalAnimais.setFont(new Font("Inter", Font.BOLD, 36));
        lblTotalAnimais.setForeground(UIStyles.VERDE_STATUS);
        
        cardAnimais.add(lblAnimais, BorderLayout.NORTH);
        cardAnimais.add(lblTotalAnimais, BorderLayout.CENTER);
        
        // Card 3: Botão Novo Tutor
        JPanel cardNovo = UIStyles.criarCard();
        cardNovo.setLayout(new BorderLayout());
        
        btnNovo = new JButton("+ NOVO TUTOR");
        btnNovo.setFont(UIStyles.FONTE_NORMAL);
        btnNovo.setForeground(Color.WHITE);
        btnNovo.setBackground(UIStyles.AZUL_PRINCIPAL);
        btnNovo.setFocusPainted(false);
        btnNovo.setBorderPainted(false);
        btnNovo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnNovo.setPreferredSize(new Dimension(200, 60));
        
        cardNovo.add(btnNovo, BorderLayout.CENTER);
        
        metricsPanel.add(cardTotal);
        metricsPanel.add(cardAnimais);
        metricsPanel.add(cardNovo);
        
        // === BARRA DE BUSCA ===
        JPanel searchPanel = new JPanel(new BorderLayout());
        searchPanel.setBackground(UIStyles.CINZA_FUNDO);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        
        txtBusca = new JTextField();
        txtBusca.setFont(UIStyles.FONTE_NORMAL);
        txtBusca.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIStyles.CINZA_BORDA),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        
        btnBuscar = new JButton("🔍 Buscar");
        btnBuscar.setFont(UIStyles.FONTE_NORMAL);
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setBackground(UIStyles.AZUL_PRINCIPAL);
        btnBuscar.setFocusPainted(false);
        btnBuscar.setBorderPainted(false);
        btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JPanel searchWrapper = new JPanel(new BorderLayout(10, 0));
        searchWrapper.setBackground(UIStyles.CINZA_FUNDO);
        searchWrapper.add(txtBusca, BorderLayout.CENTER);
        searchWrapper.add(btnBuscar, BorderLayout.EAST);
        
        searchPanel.add(searchWrapper, BorderLayout.CENTER);
        
        // === TABELA ===
        String[] colunas = {"ID", "Nome", "CPF", "Telefone", "Email", "Animais", "Ações"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tabela = new JTable(modeloTabela);
        tabela.setFont(UIStyles.FONTE_NORMAL);
        tabela.setRowHeight(40);
        tabela.getTableHeader().setFont(new Font("Inter", Font.BOLD, 12));
        tabela.getTableHeader().setBackground(UIStyles.CINZA_FUNDO);
        tabela.setShowGrid(true);
        tabela.setGridColor(UIStyles.CINZA_BORDA);
        
        // Ajustar larguras
        tabela.getColumnModel().getColumn(0).setPreferredWidth(50);   // ID
        tabela.getColumnModel().getColumn(1).setPreferredWidth(200);  // Nome
        tabela.getColumnModel().getColumn(2).setPreferredWidth(120);  // CPF
        tabela.getColumnModel().getColumn(3).setPreferredWidth(120);  // Telefone
        tabela.getColumnModel().getColumn(4).setPreferredWidth(200);  // Email
        tabela.getColumnModel().getColumn(5).setPreferredWidth(80);   // Animais
        tabela.getColumnModel().getColumn(6).setPreferredWidth(150);  // Ações
        
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 30, 20, 30));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        // Montar
        mainPanel.add(topPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(UIStyles.CINZA_FUNDO);
        centerPanel.add(metricsPanel, BorderLayout.NORTH);
        centerPanel.add(searchPanel, BorderLayout.CENTER);
        centerPanel.add(scrollPane, BorderLayout.SOUTH);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        add(mainPanel);
        
        // === AÇÕES ===
        btnVoltar.addActionListener(e -> {
            new DashboardFrame().setVisible(true);
            dispose();
        });
        
        btnNovo.addActionListener(e -> {
            new TutorCadastroFrame().setVisible(true);
            dispose();
        });
        
        btnBuscar.addActionListener(e -> {
            String termo = txtBusca.getText().trim();
            if (termo.isEmpty()) {
                carregarTutores();
            } else {
                buscarTutores(termo);
            }
        });
        
        // Ação de duplo clique na tabela (para editar)
        tabela.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    int row = tabela.getSelectedRow();
                    int id = (int) tabela.getValueAt(row, 0);
                    editarTutor(id);
                }
            }
        });
    }
    
    private void carregarTutores() {
        try {
            TutorDAO dao = new TutorDAO();
            List<Tutor> tutores = dao.listarTodos();
            
            modeloTabela.setRowCount(0); // Limpar tabela
            
            AnimalDAO animalDAO = new AnimalDAO();
            int totalAnimais = 0;
            
            for (Tutor t : tutores) {
                List<Animal> animais = animalDAO.listarPorTutor(t.getId());
                int qtdAnimais = animais.size();
                totalAnimais += qtdAnimais;
                
                modeloTabela.addRow(new Object[]{
                    t.getId(),
                    t.getNome(),
                    t.getCpf(),
                    t.getTelefone(),
                    t.getEmail(),
                    qtdAnimais,
                    "✏️ Editar | 🗑️ Excluir"
                });
            }
            
            // Atualizar métricas
            lblTotalTutores.setText(String.valueOf(tutores.size()));
            lblTotalAnimais.setText(String.valueOf(totalAnimais));
            
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Erro ao carregar tutores: " + ex.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void buscarTutores(String nome) {
        try {
            TutorDAO dao = new TutorDAO();
            List<Tutor> tutores = dao.buscarPorNome(nome);
            
            modeloTabela.setRowCount(0); // Limpar tabela
            
            AnimalDAO animalDAO = new AnimalDAO();
            
            for (Tutor t : tutores) {
                List<Animal> animais = animalDAO.listarPorTutor(t.getId());
                
                modeloTabela.addRow(new Object[]{
                    t.getId(),
                    t.getNome(),
                    t.getCpf(),
                    t.getTelefone(),
                    t.getEmail(),
                    animais.size(),
                    "✏️ Editar | 🗑️ Excluir"
                });
            }
            
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Erro na busca: " + ex.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void carregarMetricas() {
        try {
            TutorDAO dao = new TutorDAO();
            List<Tutor> tutores = dao.listarTodos();
            lblTotalTutores.setText(String.valueOf(tutores.size()));
            
            AnimalDAO animalDAO = new AnimalDAO();
            List<Animal> todosAnimais = animalDAO.listarTodos();
            lblTotalAnimais.setText(String.valueOf(todosAnimais.size()));
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    
    private void editarTutor(int id) {
        // Por enquanto só mostra mensagem
        JOptionPane.showMessageDialog(this,
            "Editar tutor ID: " + id + "\nFuncionalidade em desenvolvimento",
            "Editar",
            JOptionPane.INFORMATION_MESSAGE);
    }
}