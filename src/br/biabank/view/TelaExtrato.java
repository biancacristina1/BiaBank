package br.biabank.view;

import br.biabank.exception.ContaNaoEncontradaException;
import br.biabank.model.Conta;
import br.biabank.model.Transacao;
import br.biabank.service.BancoService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Tela de extrato bancário. Exibe histórico de transações de uma conta.
 */
public class TelaExtrato extends JPanel {

    private static final long serialVersionUID = 1L;

    private TelaPrincipal telaPrincipal;
    private BancoService bancoService;
    private JTextField campoNumeroContaExtrato;
    private DefaultTableModel modeloTabela;
    private JLabel lblInfo;

    public TelaExtrato(TelaPrincipal telaPrincipal, BancoService bancoService) {
        this.telaPrincipal = telaPrincipal;
        this.bancoService = bancoService;
        inicializar();
    }

    private void inicializar() {
        setLayout(new BorderLayout());
        setBackground(new Color(15, 23, 42));

        add(criarHeader(), BorderLayout.NORTH);
        add(criarConteudo(), BorderLayout.CENTER);
    }

    private JPanel criarHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 41, 59));
        header.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel titulo = new JLabel("📋  Extrato Bancário");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(new Color(241, 245, 249));

        JButton btnVoltar = new JButton("← Voltar");
        btnVoltar.setBackground(new Color(51, 65, 85));
        btnVoltar.setForeground(new Color(226, 232, 240));
        btnVoltar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnVoltar.setBorder(new EmptyBorder(6, 14, 6, 14));
        btnVoltar.setFocusPainted(false);
        btnVoltar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnVoltar.addActionListener(e -> telaPrincipal.navegarPara(TelaPrincipal.TELA_MENU));

        header.add(titulo, BorderLayout.WEST);
        header.add(btnVoltar, BorderLayout.EAST);
        return header;
    }

    private JPanel criarConteudo() {
        JPanel painel = new JPanel(new BorderLayout(0, 12));
        painel.setBackground(new Color(15, 23, 42));
        painel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Barra de busca
        JPanel barraBusca = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        barraBusca.setBackground(new Color(15, 23, 42));

        JLabel lbl = new JLabel("Número da Conta:");
        lbl.setForeground(new Color(148, 163, 184));
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        campoNumeroContaExtrato = new JTextField(15);
        campoNumeroContaExtrato.setBackground(new Color(30, 41, 59));
        campoNumeroContaExtrato.setForeground(new Color(226, 232, 240));
        campoNumeroContaExtrato.setCaretColor(new Color(226, 232, 240));
        campoNumeroContaExtrato.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campoNumeroContaExtrato.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        JButton btnBuscar = new JButton("Buscar Extrato");
        btnBuscar.setBackground(new Color(139, 92, 246));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnBuscar.setBorder(new EmptyBorder(7, 16, 7, 16));
        btnBuscar.setFocusPainted(false);
        btnBuscar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnBuscar.addActionListener(e -> buscarExtrato());

        barraBusca.add(lbl);
        barraBusca.add(campoNumeroContaExtrato);
        barraBusca.add(btnBuscar);

        // Info da conta
        lblInfo = new JLabel(" ");
        lblInfo.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblInfo.setForeground(new Color(100, 116, 139));

        // Tabela
        String[] colunas = {"Tipo", "Descrição", "Valor (R$)", "Data/Hora"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = new JTable(modeloTabela);
        tabela.setBackground(new Color(15, 23, 42));
        tabela.setForeground(new Color(226, 232, 240));
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabela.setRowHeight(28);
        tabela.setGridColor(new Color(30, 41, 59));
        tabela.setSelectionBackground(new Color(139, 92, 246));
        tabela.getTableHeader().setBackground(new Color(30, 41, 59));
        tabela.getTableHeader().setForeground(new Color(148, 163, 184));
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.getViewport().setBackground(new Color(15, 23, 42));
        scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 65, 85)));

        painel.add(barraBusca, BorderLayout.NORTH);
        painel.add(lblInfo, BorderLayout.BEFORE_FIRST_LINE);

        JPanel centro = new JPanel(new BorderLayout(0, 8));
        centro.setBackground(new Color(15, 23, 42));
        centro.add(lblInfo, BorderLayout.NORTH);
        centro.add(scroll, BorderLayout.CENTER);
        painel.add(centro, BorderLayout.CENTER);

        return painel;
    }

    private void buscarExtrato() {
        String numero = campoNumeroContaExtrato.getText().trim();
        if (numero.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o número da conta.", "Campo obrigatório", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Conta conta = bancoService.buscarConta(numero);
            List<Transacao> extrato = bancoService.gerarExtrato(numero);
            modeloTabela.setRowCount(0);

            lblInfo.setText(String.format("Conta: %s | Titular: %s | Saldo Atual: R$ %.2f | Transações: %d",
                    conta.getNumeroConta(), conta.getTitular().getNome(), conta.getSaldo(), extrato.size()));

            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            for (Transacao t : extrato) {
                modeloTabela.addRow(new Object[]{
                        t.getTipo(),
                        t.getDescricao(),
                        String.format("%.2f", t.getValor()),
                        t.getDataHora().format(fmt)
                });
            }

            if (extrato.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhuma transação encontrada para esta conta.",
                        "Extrato vazio", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (ContaNaoEncontradaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Conta não encontrada", JOptionPane.ERROR_MESSAGE);
        }
    }
}
