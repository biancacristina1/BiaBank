package br.biabank.view;

import br.biabank.exception.ContaNaoEncontradaException;
import br.biabank.model.Cliente;
import br.biabank.model.Conta;
import br.biabank.service.BancoService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Optional;

/**
 * Tela para abrir, encerrar e listar contas bancárias.
 */
public class TelaGerenciarContas extends JPanel {

    private static final long serialVersionUID = 1L;

    private TelaPrincipal telaPrincipal;
    private BancoService bancoService;

    private JTextField campoCpfTitular;
    private JComboBox<String> comboTipoConta;
    private DefaultTableModel modeloTabela;

    public TelaGerenciarContas(TelaPrincipal telaPrincipal, BancoService bancoService) {
        this.telaPrincipal = telaPrincipal;
        this.bancoService = bancoService;
        inicializar();
    }

    private void inicializar() {
        setLayout(new BorderLayout());
        setBackground(new Color(15, 23, 42));

        add(criarHeader(), BorderLayout.NORTH);
        add(criarFormulario(), BorderLayout.WEST);
        add(criarTabela(), BorderLayout.CENTER);
    }

    private JPanel criarHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 41, 59));
        header.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel titulo = new JLabel("🏦  Gerenciar Contas");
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

    private JPanel criarFormulario() {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBackground(new Color(30, 41, 59));
        painel.setBorder(new EmptyBorder(20, 20, 20, 20));
        painel.setPreferredSize(new Dimension(260, 0));

        adicionarLabel(painel, "CPF do Titular");
        campoCpfTitular = criarCampo();
        painel.add(campoCpfTitular);

        painel.add(Box.createVerticalStrut(14));
        adicionarLabel(painel, "Tipo de Conta");
        comboTipoConta = new JComboBox<>(new String[]{"CORRENTE", "POUPANCA"});
        estilizarCombo(comboTipoConta);
        painel.add(comboTipoConta);

        painel.add(Box.createVerticalStrut(20));
        JButton btnAbrir = criarBotao("Abrir Conta", new Color(16, 185, 129));
        btnAbrir.addActionListener(e -> abrirConta());
        painel.add(btnAbrir);

        painel.add(Box.createVerticalStrut(40));
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(51, 65, 85));
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        painel.add(sep);
        painel.add(Box.createVerticalStrut(20));

        adicionarLabel(painel, "Número da Conta");
        JTextField campoNumeroEncerrar = criarCampo();
        painel.add(campoNumeroEncerrar);

        painel.add(Box.createVerticalStrut(12));
        JButton btnEncerrar = criarBotao("Encerrar Conta", new Color(239, 68, 68));
        btnEncerrar.addActionListener(e -> {
            String numero = campoNumeroEncerrar.getText().trim();
            encerrarConta(numero);
        });
        painel.add(btnEncerrar);

        return painel;
    }

    private JPanel criarTabela() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(new Color(15, 23, 42));
        painel.setBorder(new EmptyBorder(20, 0, 20, 20));

        String[] colunas = {"Número", "Tipo", "Titular", "Saldo (R$)", "Status"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = new JTable(modeloTabela);
        estilizarTabela(tabela);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.getViewport().setBackground(new Color(15, 23, 42));
        scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 65, 85)));

        JButton btnAtualizar = criarBotao("🔄 Atualizar", new Color(51, 65, 85));
        btnAtualizar.addActionListener(e -> atualizarTabela());

        painel.add(scroll, BorderLayout.CENTER);
        painel.add(btnAtualizar, BorderLayout.SOUTH);

        atualizarTabela();
        return painel;
    }

    private void abrirConta() {
        String cpf = campoCpfTitular.getText().trim();
        String tipo = (String) comboTipoConta.getSelectedItem();

        Optional<Cliente> opt = bancoService.buscarClientePorCpf(cpf);
        if (!opt.isPresent()) {
            JOptionPane.showMessageDialog(this, "Cliente não encontrado com CPF: " + cpf,
                    "Cliente não encontrado", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Conta conta = bancoService.abrirConta(opt.get(), tipo);
        JOptionPane.showMessageDialog(this,
                "Conta aberta com sucesso!\nNúmero: " + conta.getNumeroConta(),
                "Conta criada ✅", JOptionPane.INFORMATION_MESSAGE);
        atualizarTabela();
    }

    private void encerrarConta(String numero) {
        if (numero.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o número da conta.");
            return;
        }
        try {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Deseja realmente encerrar a conta " + numero + "?",
                    "Confirmar encerramento", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                bancoService.encerrarConta(numero);
                JOptionPane.showMessageDialog(this, "Conta encerrada com sucesso.");
                atualizarTabela();
            }
        } catch (ContaNaoEncontradaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        List<Conta> contas = bancoService.listarContas();
        for (Conta c : contas) {
            modeloTabela.addRow(new Object[]{
                    c.getNumeroConta(),
                    c.getTipoConta(),
                    c.getTitular().getNome(),
                    String.format("%.2f", c.getSaldo()),
                    c.isAtiva() ? "✅ Ativa" : "❌ Encerrada"
            });
        }
    }

    // Utilitários de estilo
    private void adicionarLabel(JPanel p, String texto) {
        JLabel l = new JLabel(texto);
        l.setForeground(new Color(148, 163, 184));
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        p.add(l);
        p.add(Box.createVerticalStrut(4));
    }

    private JTextField criarCampo() {
        JTextField c = new JTextField();
        c.setBackground(new Color(15, 23, 42));
        c.setForeground(new Color(226, 232, 240));
        c.setCaretColor(new Color(226, 232, 240));
        c.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        c.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        c.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        return c;
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBorder(new EmptyBorder(8, 16, 8, 16));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        return btn;
    }

    private void estilizarCombo(JComboBox<?> combo) {
        combo.setBackground(new Color(15, 23, 42));
        combo.setForeground(new Color(226, 232, 240));
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
    }

    private void estilizarTabela(JTable t) {
        t.setBackground(new Color(15, 23, 42));
        t.setForeground(new Color(226, 232, 240));
        t.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        t.setRowHeight(28);
        t.setGridColor(new Color(30, 41, 59));
        t.setSelectionBackground(new Color(16, 185, 129));
        t.getTableHeader().setBackground(new Color(30, 41, 59));
        t.getTableHeader().setForeground(new Color(148, 163, 184));
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
    }
}
