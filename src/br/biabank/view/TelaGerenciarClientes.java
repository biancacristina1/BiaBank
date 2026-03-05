package br.biabank.view;

import br.biabank.exception.ClienteJaCadastradoException;
import br.biabank.model.Cliente;
import br.biabank.service.BancoService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Tela para cadastrar e listar clientes do banco.
 */
public class TelaGerenciarClientes extends JPanel {

    private static final long serialVersionUID = 1L;

    private TelaPrincipal telaPrincipal;
    private BancoService bancoService;

    private JTextField campoNome, campoCpf, campoEmail, campoTelefone, campoEndereco;
    private DefaultTableModel modeloTabela;
    private JTable tabelaClientes;

    public TelaGerenciarClientes(TelaPrincipal telaPrincipal, BancoService bancoService) {
        this.telaPrincipal = telaPrincipal;
        this.bancoService = bancoService;
        inicializar();
    }

    private void inicializar() {
        setLayout(new BorderLayout());
        setBackground(new Color(15, 23, 42));

        add(criarHeader(), BorderLayout.NORTH);
        add(criarPainelFormulario(), BorderLayout.WEST);
        add(criarPainelTabela(), BorderLayout.CENTER);
    }

    private JPanel criarHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 41, 59));
        header.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel lblTitulo = new JLabel("👤  Gerenciar Clientes");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(241, 245, 249));

        JButton btnVoltar = criarBotaoSecundario("← Voltar");
        btnVoltar.addActionListener(e -> telaPrincipal.navegarPara(TelaPrincipal.TELA_MENU));

        header.add(lblTitulo, BorderLayout.WEST);
        header.add(btnVoltar, BorderLayout.EAST);
        return header;
    }

    private JPanel criarPainelFormulario() {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBackground(new Color(30, 41, 59));
        painel.setBorder(new EmptyBorder(20, 20, 20, 20));
        painel.setPreferredSize(new Dimension(280, 0));

        painel.add(criarLabel("Nome completo"));
        painel.add(Box.createVerticalStrut(4));
        campoNome = criarCampo();
        painel.add(campoNome);

        painel.add(Box.createVerticalStrut(12));
        painel.add(criarLabel("CPF"));
        painel.add(Box.createVerticalStrut(4));
        campoCpf = criarCampo();
        painel.add(campoCpf);

        painel.add(Box.createVerticalStrut(12));
        painel.add(criarLabel("Email"));
        painel.add(Box.createVerticalStrut(4));
        campoEmail = criarCampo();
        painel.add(campoEmail);

        painel.add(Box.createVerticalStrut(12));
        painel.add(criarLabel("Telefone"));
        painel.add(Box.createVerticalStrut(4));
        campoTelefone = criarCampo();
        painel.add(campoTelefone);

        painel.add(Box.createVerticalStrut(12));
        painel.add(criarLabel("Endereço"));
        painel.add(Box.createVerticalStrut(4));
        campoEndereco = criarCampo();
        painel.add(campoEndereco);

        painel.add(Box.createVerticalStrut(20));

        JButton btnCadastrar = criarBotaoPrimario("Cadastrar Cliente");
        btnCadastrar.addActionListener(e -> cadastrarCliente());
        painel.add(btnCadastrar);

        painel.add(Box.createVerticalStrut(8));
        JButton btnLimpar = criarBotaoSecundario("Limpar Campos");
        btnLimpar.addActionListener(e -> limparCampos());
        painel.add(btnLimpar);

        return painel;
    }

    private JPanel criarPainelTabela() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(new Color(15, 23, 42));
        painel.setBorder(new EmptyBorder(20, 0, 20, 20));

        String[] colunas = {"Nome", "CPF", "Email", "Telefone", "Nº Contas"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabelaClientes = new JTable(modeloTabela);
        estilizarTabela(tabelaClientes);

        JScrollPane scroll = new JScrollPane(tabelaClientes);
        scroll.setBackground(new Color(15, 23, 42));
        scroll.getViewport().setBackground(new Color(15, 23, 42));
        scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 65, 85)));

        JButton btnAtualizar = criarBotaoSecundario("🔄 Atualizar Lista");
        btnAtualizar.addActionListener(e -> atualizarTabela());

        painel.add(scroll, BorderLayout.CENTER);
        painel.add(btnAtualizar, BorderLayout.SOUTH);

        atualizarTabela();
        return painel;
    }

    private void cadastrarCliente() {
        String nome     = campoNome.getText().trim();
        String cpf      = campoCpf.getText().trim();
        String email    = campoEmail.getText().trim();
        String telefone = campoTelefone.getText().trim();
        String endereco = campoEndereco.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome, CPF e Email são obrigatórios.",
                    "Campos obrigatórios", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Cliente cliente = bancoService.cadastrarCliente(nome, cpf, email, telefone, endereco);
            JOptionPane.showMessageDialog(this,
                    "Cliente cadastrado com sucesso!\n" + cliente,
                    "Sucesso ✅", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();
            atualizarTabela();
        } catch (ClienteJaCadastradoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "CPF já cadastrado ⚠️", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        List<Cliente> clientes = bancoService.listarClientes();
        for (Cliente c : clientes) {
            modeloTabela.addRow(new Object[]{
                    c.getNome(), c.getCpf(), c.getEmail(),
                    c.getTelefone(), c.getContas().size()
            });
        }
    }

    private void limparCampos() {
        campoNome.setText("");
        campoCpf.setText("");
        campoEmail.setText("");
        campoTelefone.setText("");
        campoEndereco.setText("");
    }

    // =====================================================================
    // Utilitários de estilo
    // =====================================================================

    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setForeground(new Color(148, 163, 184));
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return label;
    }

    private JTextField criarCampo() {
        JTextField campo = new JTextField();
        campo.setBackground(new Color(15, 23, 42));
        campo.setForeground(new Color(226, 232, 240));
        campo.setCaretColor(new Color(226, 232, 240));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85), 1),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        return campo;
    }

    private JButton criarBotaoPrimario(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(59, 130, 246));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBorder(new EmptyBorder(8, 16, 8, 16));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        return btn;
    }

    private JButton criarBotaoSecundario(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(51, 65, 85));
        btn.setForeground(new Color(226, 232, 240));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setBorder(new EmptyBorder(8, 16, 8, 16));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        return btn;
    }

    private void estilizarTabela(JTable tabela) {
        tabela.setBackground(new Color(15, 23, 42));
        tabela.setForeground(new Color(226, 232, 240));
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabela.setRowHeight(28);
        tabela.setGridColor(new Color(30, 41, 59));
        tabela.setSelectionBackground(new Color(59, 130, 246));
        tabela.setSelectionForeground(Color.WHITE);
        tabela.getTableHeader().setBackground(new Color(30, 41, 59));
        tabela.getTableHeader().setForeground(new Color(148, 163, 184));
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
    }
}
