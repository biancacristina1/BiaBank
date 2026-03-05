package br.biabank.view;

import br.biabank.exception.*;
import br.biabank.model.Conta;
import br.biabank.service.BancoService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Tela de operações bancárias: depósito, saque e transferência.
 * Demonstra tratamento de exceções customizadas na camada de view.
 */
public class TelaOperacoes extends JPanel {

    private static final long serialVersionUID = 1L;

    private TelaPrincipal telaPrincipal;
    private BancoService bancoService;

    private JTextField campoContaOrigem;
    private JTextField campoContaDestino;
    private JTextField campoValor;
    private JComboBox<String> comboOperacao;
    private JLabel lblSaldoAtual;
    private JTextArea areaResultado;

    public TelaOperacoes(TelaPrincipal telaPrincipal, BancoService bancoService) {
        this.telaPrincipal = telaPrincipal;
        this.bancoService = bancoService;
        inicializar();
    }

    private void inicializar() {
        setLayout(new BorderLayout());
        setBackground(new Color(15, 23, 42));

        add(criarHeader(), BorderLayout.NORTH);
        add(criarFormulario(), BorderLayout.WEST);
        add(criarPainelResultado(), BorderLayout.CENTER);
    }

    private JPanel criarHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 41, 59));
        header.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel titulo = new JLabel("💸  Operações Bancárias");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(new Color(241, 245, 249));

        JButton btnVoltar = estilizarBotaoVoltar();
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
        painel.setPreferredSize(new Dimension(300, 0));

        addLabel(painel, "Tipo de Operação");
        comboOperacao = new JComboBox<>(new String[]{"DEPÓSITO", "SAQUE", "TRANSFERÊNCIA"});
        estilizarCombo(comboOperacao);
        comboOperacao.addActionListener(e -> atualizarFormulario());
        painel.add(comboOperacao);

        painel.add(Box.createVerticalStrut(14));
        addLabel(painel, "Número da Conta");
        campoContaOrigem = criarCampo("");
        painel.add(campoContaOrigem);
        campoContaOrigem.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusLost(java.awt.event.FocusEvent e) { consultarSaldo(); }
        });

        painel.add(Box.createVerticalStrut(6));
        lblSaldoAtual = new JLabel("Saldo: ---");
        lblSaldoAtual.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblSaldoAtual.setForeground(new Color(74, 222, 128));
        painel.add(lblSaldoAtual);

        painel.add(Box.createVerticalStrut(14));
        addLabel(painel, "Conta Destino (somente transferência)");
        campoContaDestino = criarCampo("");
        campoContaDestino.setEnabled(false);
        painel.add(campoContaDestino);

        painel.add(Box.createVerticalStrut(14));
        addLabel(painel, "Valor (R$)");
        campoValor = criarCampo("0.00");
        painel.add(campoValor);

        painel.add(Box.createVerticalStrut(24));
        JButton btnExecutar = criarBotao("Executar Operação", new Color(245, 158, 11));
        btnExecutar.addActionListener(e -> executarOperacao());
        painel.add(btnExecutar);

        painel.add(Box.createVerticalStrut(8));
        JButton btnLimpar = criarBotao("Limpar", new Color(51, 65, 85));
        btnLimpar.addActionListener(e -> limpar());
        painel.add(btnLimpar);

        return painel;
    }

    private JPanel criarPainelResultado() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(new Color(15, 23, 42));
        painel.setBorder(new EmptyBorder(20, 0, 20, 20));

        JLabel lblHistorico = new JLabel("📋  Log de Operações");
        lblHistorico.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblHistorico.setForeground(new Color(148, 163, 184));
        lblHistorico.setBorder(new EmptyBorder(0, 0, 10, 0));

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setBackground(new Color(2, 6, 23));
        areaResultado.setForeground(new Color(74, 222, 128));
        areaResultado.setFont(new Font("JetBrains Mono", Font.PLAIN, 12));
        areaResultado.setBorder(new EmptyBorder(12, 14, 12, 14));
        areaResultado.setText("Aguardando operações...\n");

        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 65, 85)));
        scroll.getViewport().setBackground(new Color(2, 6, 23));

        painel.add(lblHistorico, BorderLayout.NORTH);
        painel.add(scroll, BorderLayout.CENTER);
        return painel;
    }

    private void executarOperacao() {
        String numeroConta = campoContaOrigem.getText().trim();
        String numeroDestino = campoContaDestino.getText().trim();
        String tipo = (String) comboOperacao.getSelectedItem();

        double valor;
        try {
            valor = Double.parseDouble(campoValor.getText().replace(",", ".").trim());
        } catch (NumberFormatException ex) {
            exibirErro("Valor inválido. Digite um número (ex: 150.00)");
            return;
        }

        try {
            switch (tipo) {
                case "DEPÓSITO":
                    bancoService.depositar(numeroConta, valor);
                    log("✅ DEPÓSITO realizado | Conta: " + numeroConta + " | R$ " + String.format("%.2f", valor));
                    break;
                case "SAQUE":
                    bancoService.sacar(numeroConta, valor);
                    log("✅ SAQUE realizado | Conta: " + numeroConta + " | R$ " + String.format("%.2f", valor));
                    break;
                case "TRANSFERÊNCIA":
                    if (numeroDestino.isEmpty()) {
                        exibirErro("Informe a conta destino para transferência.");
                        return;
                    }
                    bancoService.transferir(numeroConta, numeroDestino, valor);
                    log("✅ TRANSFERÊNCIA | De: " + numeroConta + " → Para: " + numeroDestino + " | R$ " + String.format("%.2f", valor));
                    break;
            }
            consultarSaldo();

        } catch (SaldoInsuficienteException ex) {
            log("❌ SALDO INSUFICIENTE: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Saldo Insuficiente", JOptionPane.ERROR_MESSAGE);
        } catch (ContaNaoEncontradaException ex) {
            log("❌ CONTA NÃO ENCONTRADA: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Conta não encontrada", JOptionPane.ERROR_MESSAGE);
        } catch (ContaInativaException ex) {
            log("❌ CONTA INATIVA: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Conta inativa", JOptionPane.ERROR_MESSAGE);
        } catch (BancoException ex) {
            log("❌ ERRO: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro na operação", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void consultarSaldo() {
        String numero = campoContaOrigem.getText().trim();
        if (numero.isEmpty()) return;
        try {
            Conta conta = bancoService.buscarConta(numero);
            lblSaldoAtual.setText(String.format("Saldo: R$ %.2f | %s", conta.getSaldo(), conta.getTipoConta()));
            lblSaldoAtual.setForeground(new Color(74, 222, 128));
        } catch (ContaNaoEncontradaException ex) {
            lblSaldoAtual.setText("Conta não encontrada");
            lblSaldoAtual.setForeground(new Color(248, 113, 113));
        }
    }

    private void atualizarFormulario() {
        String tipo = (String) comboOperacao.getSelectedItem();
        campoContaDestino.setEnabled("TRANSFERÊNCIA".equals(tipo));
    }

    private void limpar() {
        campoContaOrigem.setText("");
        campoContaDestino.setText("");
        campoValor.setText("0.00");
        lblSaldoAtual.setText("Saldo: ---");
    }

    private void log(String msg) {
        areaResultado.append(msg + "\n");
        areaResultado.setCaretPosition(areaResultado.getDocument().getLength());
    }

    private void exibirErro(String msg) {
        log("⚠️ " + msg);
        JOptionPane.showMessageDialog(this, msg, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    // Utilitários de estilo
    private void addLabel(JPanel p, String texto) {
        JLabel l = new JLabel(texto);
        l.setForeground(new Color(148, 163, 184));
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        p.add(l);
        p.add(Box.createVerticalStrut(4));
    }

    private JTextField criarCampo(String text) {
        JTextField c = new JTextField(text);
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

    private JButton estilizarBotaoVoltar() {
        JButton btn = new JButton("← Voltar");
        btn.setBackground(new Color(51, 65, 85));
        btn.setForeground(new Color(226, 232, 240));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btn.setBorder(new EmptyBorder(6, 14, 6, 14));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
