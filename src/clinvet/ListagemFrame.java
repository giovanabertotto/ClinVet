package clinvet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ListagemFrame extends JFrame {
    
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JTextField txtBusca;
    private JButton btnBuscar, btnVoltar;
    
    public ListagemFrame() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("ClinVet - Consulta de Tutores");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 500);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(236, 240, 241));
        
        // === TOPO ===
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(44, 62, 80));
        topPanel.setPreferredSize(new Dimension(900, 50));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel lblTitulo = new JLabel("TUTORES CADASTRADOS");
        lblTitulo.setFont(new Font("Roboto", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);
        
        btnVoltar = new JButton("← Voltar");
        btnVoltar.setBackground(new Color(52, 152, 219));
        btnVoltar.setForeground(Color.WHITE);
        btnVoltar.setFocusPainted(false);
        btnVoltar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        topPanel.add(lblTitulo, BorderLayout.WEST);
        topPanel.add(btnVoltar, BorderLayout.EAST);
        
        // === BARRA DE BUSCA ===
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        searchPanel.setBackground(new Color(236, 240, 241));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        searchPanel.add(new JLabel("Buscar:"));
        txtBusca = new JTextField(30);
        searchPanel.add(txtBusca);
        
        btnBuscar = new JButton("🔍 Buscar");
        btnBuscar.setBackground(new Color(52, 152, 219));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFocusPainted(false);
        btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchPanel.add(btnBuscar);
        
        // === TABELA ===
        String[] colunas = {"Nome", "CPF", "Telefone", "Animais", "Ações"};
        Object[][] dados = {
            {"João da Silva", "123.456.789-00", "(11) 99999-1234", "Rex, Mimi", "📝 🗑️ 🐕"},
            {"Maria Oliveira", "987.654.321-00", "(11) 98888-5678", "Thor, Luna", "📝 🗑️ 🐕"},
            {"Pedro Santos", "456.789.123-00", "(11) 97777-4321", "Nina", "📝 🗑️ 🐕"},
            {"Ana Souza", "789.123.456-00", "(11) 96666-7890", "Bob, Mel", "📝 🗑️ 🐕"},
            {"Carlos Lima", "321.654.987-00", "(11) 95555-1234", "Fred", "📝 🗑️ 🐕"}
        };
        
        modeloTabela = new DefaultTableModel(dados, colunas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Não permitir edição direta na tabela
            }
        };
        
        tabela = new JTable(modeloTabela);
        tabela.setFont(new Font("Roboto", Font.PLAIN, 14));
        tabela.setRowHeight(30);
        tabela.getColumnModel().getColumn(0).setPreferredWidth(200);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(150);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(150);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(150);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(100);
        
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        
        // === PAINEL DE PAGINAÇÃO ===
        JPanel paginacaoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        paginacaoPanel.setBackground(new Color(236, 240, 241));
        paginacaoPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JButton btnAnterior = new JButton("< Anterior");
        JButton btnProximo = new JButton("Próximo >");
        JLabel lblPagina = new JLabel("Página 1 de 3");
        
        paginacaoPanel.add(btnAnterior);
        paginacaoPanel.add(lblPagina);
        paginacaoPanel.add(btnProximo);
        
        // Montar
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(searchPanel, BorderLayout.CENTER);
        
        JPanel tableWrapper = new JPanel(new BorderLayout());
        tableWrapper.setBackground(new Color(236, 240, 241));
        tableWrapper.add(scrollPane, BorderLayout.CENTER);
        tableWrapper.add(paginacaoPanel, BorderLayout.SOUTH);
        
        mainPanel.add(tableWrapper, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // === AÇÕES ===
        btnVoltar.addActionListener(e -> {
            new DashboardFrame().setVisible(true);
            dispose();
        });
        
        btnBuscar.addActionListener(e -> {
            String busca = txtBusca.getText();
            if (!busca.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Buscando por: " + busca + "\n(Simulação de busca)",
                    "Busca",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        // Clique na tabela (simular ações)
        tabela.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tabela.rowAtPoint(evt.getPoint());
                int col = tabela.columnAtPoint(evt.getPoint());
                
                if (col == 4) { // Coluna de ações
                    String[] opcoes = {"Editar", "Excluir", "Ver animais"};
                    int escolha = JOptionPane.showOptionDialog(ListagemFrame.this,
                        "Escolha uma ação para " + tabela.getValueAt(row, 0),
                        "Ações",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        opcoes,
                        opcoes[0]);
                    
                    if (escolha == 0) {
                        JOptionPane.showMessageDialog(ListagemFrame.this,
                            "Editar tutor (simulação)");
                    } else if (escolha == 1) {
                        int confirma = JOptionPane.showConfirmDialog(ListagemFrame.this,
                            "Deseja realmente excluir?",
                            "Confirmar exclusão",
                            JOptionPane.YES_NO_OPTION);
                        if (confirma == JOptionPane.YES_OPTION) {
                            modeloTabela.removeRow(row);
                        }
                    } else if (escolha == 2) {
                        JOptionPane.showMessageDialog(ListagemFrame.this,
                            "Animais: " + tabela.getValueAt(row, 3));
                    }
                }
            }
        });
    }
}