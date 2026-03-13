package clinvet;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    
    public DashboardFrame() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("VetClinic - Visão Geral");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 900);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Painel principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UIStyles.CINZA_FUNDO);
        
        // === TOPO ===
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        
        JLabel lblTitulo = new JLabel("Visão Geral");
        lblTitulo.setFont(UIStyles.FONTE_TITULO);
        lblTitulo.setForeground(UIStyles.TEXTO_PRINCIPAL);
        
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        userPanel.setBackground(Color.WHITE);
        
        JLabel lblUser = new JLabel("Dr. Carlos");
        lblUser.setFont(UIStyles.FONTE_NORMAL);
        lblUser.setForeground(UIStyles.TEXTO_SECUNDARIO);
        
        JButton btnSair = new JButton("Sair");
        btnSair.setFont(UIStyles.FONTE_PEQUENA);
        btnSair.setForeground(Color.WHITE);
        btnSair.setBackground(UIStyles.VERMELHO_STATUS);
        btnSair.setFocusPainted(false);
        btnSair.setBorderPainted(false);
        
        userPanel.add(lblUser);
        userPanel.add(Box.createHorizontalStrut(20));
        userPanel.add(btnSair);
        
        topPanel.add(lblTitulo, BorderLayout.WEST);
        topPanel.add(userPanel, BorderLayout.EAST);
        
        // === PAINEL CENTRAL (SCROLL) ===
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(UIStyles.CINZA_FUNDO);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 30, 30));
        
        // LINHA 1: Cards de métricas
        JPanel metricsRow = new JPanel(new GridLayout(1, 3, 20, 0));
        metricsRow.setBackground(UIStyles.CINZA_FUNDO);
        metricsRow.setMaximumSize(new Dimension(1400, 120));
        
        // Card 1: Total Tutores
        JPanel cardTutores = UIStyles.criarCard();
        cardTutores.setLayout(new BorderLayout());
        
        JPanel tutoresInfo = new JPanel(new GridLayout(2, 1));
        tutoresInfo.setBackground(Color.WHITE);
        
        JLabel lblTotalTutores = new JLabel("Total de Tutores");
        lblTotalTutores.setFont(UIStyles.FONTE_PEQUENA);
        lblTotalTutores.setForeground(UIStyles.TEXTO_SECUNDARIO);
        
        JPanel tutoresValor = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        tutoresValor.setBackground(Color.WHITE);
        
        JLabel lblTutoresNum = UIStyles.criarMetricaLabel("1,248");
        JLabel lblNovosTutores = new JLabel("+42 este mês");
        lblNovosTutores.setFont(UIStyles.FONTE_PEQUENA);
        lblNovosTutores.setForeground(UIStyles.VERDE_STATUS);
        
        tutoresValor.add(lblTutoresNum);
        tutoresValor.add(Box.createHorizontalStrut(10));
        tutoresValor.add(lblNovosTutores);
        
        tutoresInfo.add(lblTotalTutores);
        tutoresInfo.add(tutoresValor);
        cardTutores.add(tutoresInfo, BorderLayout.CENTER);
        
        // Card 2: Animais Registrados
        JPanel cardAnimais = UIStyles.criarCard();
        cardAnimais.setLayout(new BorderLayout());
        
        JLabel lblAnimais = new JLabel("Animais Registrados");
        lblAnimais.setFont(UIStyles.FONTE_PEQUENA);
        lblAnimais.setForeground(UIStyles.TEXTO_SECUNDARIO);
        
        JLabel lblAnimaisNum = UIStyles.criarMetricaLabel("3,105");
        
        cardAnimais.add(lblAnimais, BorderLayout.NORTH);
        cardAnimais.add(lblAnimaisNum, BorderLayout.CENTER);
        
        // Card 3: Atendimentos
        JPanel cardAtendimentos = UIStyles.criarCard();
        cardAtendimentos.setLayout(new BorderLayout());
        
        JLabel lblAtendimentos = new JLabel("Atendimentos (Mês)");
        lblAtendimentos.setFont(UIStyles.FONTE_PEQUENA);
        lblAtendimentos.setForeground(UIStyles.TEXTO_SECUNDARIO);
        
        JLabel lblAtendimentosNum = UIStyles.criarMetricaLabel("432");
        
        cardAtendimentos.add(lblAtendimentos, BorderLayout.NORTH);
        cardAtendimentos.add(lblAtendimentosNum, BorderLayout.CENTER);
        
        metricsRow.add(cardTutores);
        metricsRow.add(cardAnimais);
        metricsRow.add(cardAtendimentos);
        
        contentPanel.add(metricsRow);
        contentPanel.add(Box.createVerticalStrut(20));
        
        // LINHA 2: Próximos Atendimentos e Ações Rápidas
        JPanel row2 = new JPanel(new GridLayout(1, 2, 20, 0));
        row2.setBackground(UIStyles.CINZA_FUNDO);
        row2.setMaximumSize(new Dimension(1400, 400));
        
        // Card Próximos Atendimentos
        JPanel cardAtendimentosLista = UIStyles.criarCard();
        cardAtendimentosLista.setLayout(new BorderLayout());
        
        JLabel lblTituloAtendimentos = new JLabel("Próximos Atendimentos");
        lblTituloAtendimentos.setFont(UIStyles.FONTE_SUBTITULO);
        
        JPanel listaAtendimentos = new JPanel();
        listaAtendimentos.setLayout(new BoxLayout(listaAtendimentos, BoxLayout.Y_AXIS));
        listaAtendimentos.setBackground(Color.WHITE);
        listaAtendimentos.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        // Item 1 - EM ANDAMENTO
        listaAtendimentos.add(criarItemAtendimento(
            "EM ANDAMENTO", 
            "Consulta de Rotina - Luna (Gato)",
            "Tutor: Maria Silva",
            "09:00 - 10:00",
            "Dr. Carlos",
            UIStyles.AMARELO_PRIORIDADE
        ));
        
        listaAtendimentos.add(Box.createVerticalStrut(10));
        
        // Item 2
        listaAtendimentos.add(criarItemAtendimento(
            "Retorno Cirurgia", 
            "Thor (Cachorro)",
            "Tutor: João Mendes",
            "10:30 - 11:00",
            "Dra. Ana",
            UIStyles.AZUL_PRINCIPAL
        ));
        
        listaAtendimentos.add(Box.createVerticalStrut(10));
        
        // Item 3 - AGENDADOS HOJE
        listaAtendimentos.add(criarItemAtendimento(
            "AGENDADOS HOJE", 
            "Vacinação V10 - Max (Cachorro)",
            "Tutor: Roberto Costa",
            "14:00 - 14:30",
            "Dra. Ana",
            UIStyles.VERDE_STATUS
        ));
        
        JScrollPane scrollAtendimentos = new JScrollPane(listaAtendimentos);
        scrollAtendimentos.setBorder(BorderFactory.createEmptyBorder());
        scrollAtendimentos.setBackground(Color.WHITE);
        
        cardAtendimentosLista.add(lblTituloAtendimentos, BorderLayout.NORTH);
        cardAtendimentosLista.add(scrollAtendimentos, BorderLayout.CENTER);
        
        // Card Ações Rápidas
        JPanel cardAcoes = UIStyles.criarCard();
        cardAcoes.setLayout(new BorderLayout());
        
        JLabel lblTituloAcoes = new JLabel("Ações Rápidas");
        lblTituloAcoes.setFont(UIStyles.FONTE_SUBTITULO);
        
        JPanel acoesGrid = new JPanel(new GridLayout(2, 2, 15, 15));
        acoesGrid.setBackground(Color.WHITE);
        acoesGrid.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        
        // Botões de ação
        JButton btnCadastrarTutor = criarBotaoAcao("Cadastrar Tutor", UIStyles.AZUL_PRINCIPAL);
        btnCadastrarTutor.addActionListener(e -> {
            new TutorCadastroFrame().setVisible(true);
            dispose();
        });
        
        JButton btnCadastrarAnimal = criarBotaoAcao("Cadastrar Animal", UIStyles.AZUL_PRINCIPAL);
        btnCadastrarAnimal.addActionListener(e -> {
            new AnimalCadastroFrame().setVisible(true);
            dispose();
        });
        
        JButton btnVerTutores = criarBotaoAcao("Ver Tutores", UIStyles.AZUL_PRINCIPAL);
        btnVerTutores.addActionListener(e -> {
            new PainelTutoresFrame().setVisible(true);
            dispose();
        });
        
        JButton btnNovoAtendimento = criarBotaoAcao("Novo Atendimento", UIStyles.AZUL_PRINCIPAL);
btnNovoAtendimento.addActionListener(e -> {
    new AtendimentoFrame().setVisible(true);
    dispose();
});
        
        acoesGrid.add(btnCadastrarTutor);
        acoesGrid.add(btnCadastrarAnimal);
        acoesGrid.add(btnVerTutores);
        acoesGrid.add(btnNovoAtendimento);
        
        cardAcoes.add(lblTituloAcoes, BorderLayout.NORTH);
        cardAcoes.add(acoesGrid, BorderLayout.CENTER);
        
        row2.add(cardAtendimentosLista);
        row2.add(cardAcoes);
        
        contentPanel.add(row2);
        contentPanel.add(Box.createVerticalStrut(20));
        
        // LINHA 3: Resumo e Estatísticas
        JPanel row3 = new JPanel(new GridLayout(1, 2, 20, 0));
        row3.setBackground(UIStyles.CINZA_FUNDO);
        row3.setMaximumSize(new Dimension(1400, 200));
        
        // Card Resumo do Dia
        JPanel cardResumo = UIStyles.criarCard();
        cardResumo.setLayout(new BorderLayout());
        
        JLabel lblResumoDia = new JLabel("Resumo do Dia");
        lblResumoDia.setFont(UIStyles.FONTE_SUBTITULO);
        
        JPanel resumoInfo = new JPanel(new GridLayout(2, 2, 20, 10));
        resumoInfo.setBackground(Color.WHITE);
        resumoInfo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        resumoInfo.add(criarInfoDia("Agendados Hoje", "24", UIStyles.AZUL_PRINCIPAL));
        resumoInfo.add(criarInfoDia("Em Consulta", "3", UIStyles.AMARELO_PRIORIDADE));
        resumoInfo.add(criarInfoDia("Concluídos", "18", UIStyles.VERDE_STATUS));
        resumoInfo.add(criarInfoDia("Cancelados", "2", UIStyles.VERMELHO_STATUS));
        
        cardResumo.add(lblResumoDia, BorderLayout.NORTH);
        cardResumo.add(resumoInfo, BorderLayout.CENTER);
        
        // Card Tempo Médio
        JPanel cardTempo = UIStyles.criarCard();
        cardTempo.setLayout(new BorderLayout());
        
        JLabel lblTempo = new JLabel("Tempo em Consulta");
        lblTempo.setFont(UIStyles.FONTE_SUBTITULO);
        
        JPanel tempoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        tempoPanel.setBackground(Color.WHITE);
        
        JLabel lblTempoValor = new JLabel("00:45:00");
        lblTempoValor.setFont(new Font("Inter", Font.BOLD, 48));
        lblTempoValor.setForeground(UIStyles.AZUL_PRINCIPAL);
        
        tempoPanel.add(lblTempoValor);
        
        cardTempo.add(lblTempo, BorderLayout.NORTH);
        cardTempo.add(tempoPanel, BorderLayout.CENTER);
        
        row3.add(cardResumo);
        row3.add(cardTempo);
        
        contentPanel.add(row3);
        
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(mainPanel);
        
        // Ação do botão sair
        btnSair.addActionListener(e -> {
            int resposta = JOptionPane.showConfirmDialog(this,
                "Deseja realmente sair?",
                "Confirmar saída",
                JOptionPane.YES_NO_OPTION);
            
            if (resposta == JOptionPane.YES_OPTION) {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });
    }
    
    private JPanel criarItemAtendimento(String status, String titulo, String tutor, 
                                        String horario, String veterinario, Color corStatus) {
        JPanel item = new JPanel(new BorderLayout());
        item.setBackground(Color.WHITE);
        item.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 3, 0, 0, corStatus),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        JPanel infoPanel = new JPanel(new GridLayout(3, 1));
        infoPanel.setBackground(Color.WHITE);
        
        JLabel lblStatus = new JLabel(status);
        lblStatus.setFont(new Font("Inter", Font.BOLD, 12));
        lblStatus.setForeground(corStatus);
        
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(UIStyles.FONTE_NORMAL);
        
        JLabel lblDetalhes = new JLabel(tutor + " • " + horario + " • " + veterinario);
        lblDetalhes.setFont(UIStyles.FONTE_PEQUENA);
        lblDetalhes.setForeground(UIStyles.TEXTO_SECUNDARIO);
        
        infoPanel.add(lblStatus);
        infoPanel.add(lblTitulo);
        infoPanel.add(lblDetalhes);
        
        item.add(infoPanel, BorderLayout.CENTER);
        
        return item;
    }
    
    private JButton criarBotaoAcao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setFont(UIStyles.FONTE_NORMAL);
        btn.setForeground(Color.WHITE);
        btn.setBackground(cor);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
    
    private JPanel criarInfoDia(String label, String valor, Color cor) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JLabel lblLabel = new JLabel(label);
        lblLabel.setFont(UIStyles.FONTE_PEQUENA);
        lblLabel.setForeground(UIStyles.TEXTO_SECUNDARIO);
        
        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Inter", Font.BOLD, 24));
        lblValor.setForeground(cor);
        
        panel.add(lblLabel, BorderLayout.NORTH);
        panel.add(lblValor, BorderLayout.CENTER);
        
        return panel;
    }
}