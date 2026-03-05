package br.biabank.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Tela de login do sistema.
 * Usuário: admin | Senha: 1234 (simplificado para fins didáticos)
 */
public class TelaLogin extends JPanel {

    private static final long serialVersionUID = 1L;

    private TelaPrincipal telaPrincipal;
    private JTextField campoUsuario;
    private JPasswordField campoSenha;
    private JButton btnEntrar;
    private JLabel lblErro;

    // Credenciais fixas (em um sistema real, viria do banco de dados)
    private static final String USUARIO_ADMIN = "admin";
    private static final String SENHA_ADMIN   = "1234";

    public TelaLogin(TelaPrincipal telaPrincipal) {
        this.telaPrincipal = telaPrincipal;
        inicializar();
    }

    private void inicializar() {
        setLayout(new GridBagLayout());
        setBackground(new Color(15, 23, 42));

        JPanel cartao = new JPanel();
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));
        cartao.setBackground(new Color(30, 41, 59));
        cartao.setBorder(new EmptyBorder(40, 50, 40, 50));
        cartao.setPreferredSize(new Dimension(380, 420));

        // ---- Painel centralizado para ícone e títulos ----
        JPanel painelTopo = new JPanel();
        painelTopo.setLayout(new BoxLayout(painelTopo, BoxLayout.Y_AXIS));
        painelTopo.setBackground(new Color(30, 41, 59));
        painelTopo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblIcone = new JLabel("🏦", SwingConstants.CENTER);
        lblIcone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));
        lblIcone.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTitulo = new JLabel("BiaBank", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(241, 245, 249));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSubtitulo = new JLabel("Acesse sua conta", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setForeground(new Color(100, 116, 139));
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        painelTopo.add(lblIcone);
        painelTopo.add(Box.createVerticalStrut(8));
        painelTopo.add(lblTitulo);
        painelTopo.add(Box.createVerticalStrut(4));
        painelTopo.add(lblSubtitulo);

        // ---- Painel de formulário (alinhado à esquerda internamente) ----
        JPanel painelForm = new JPanel();
        painelForm.setLayout(new BoxLayout(painelForm, BoxLayout.Y_AXIS));
        painelForm.setBackground(new Color(30, 41, 59));
        painelForm.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblUsuario = criarLabel("Usuário");
        campoUsuario = criarCampoTexto("admin");

        JLabel lblSenha = criarLabel("Senha");
        campoSenha = new JPasswordField();
        campoSenha.setText("1234");
        estilizarCampo(campoSenha);

        painelForm.add(lblUsuario);
        painelForm.add(Box.createVerticalStrut(6));
        painelForm.add(campoUsuario);
        painelForm.add(Box.createVerticalStrut(14));
        painelForm.add(lblSenha);
        painelForm.add(Box.createVerticalStrut(6));
        painelForm.add(campoSenha);

        // Mensagem de erro
        lblErro = new JLabel(" ", SwingConstants.CENTER);
        lblErro.setForeground(new Color(248, 113, 113));
        lblErro.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblErro.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Botão Entrar
        btnEntrar = new JButton("Entrar");
        estilizarBotaoPrimario(btnEntrar);
        btnEntrar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnEntrar.addActionListener(this::fazerLogin);

        // Ação ao pressionar Enter
        campoSenha.addActionListener(this::fazerLogin);

        // Monta o cartão
        cartao.add(painelTopo);
        cartao.add(Box.createVerticalStrut(28));
        cartao.add(painelForm);
        cartao.add(Box.createVerticalStrut(8));
        cartao.add(lblErro);
        cartao.add(Box.createVerticalStrut(8));
        cartao.add(btnEntrar);

        add(cartao);
    }

    private void fazerLogin(ActionEvent e) {
        String usuario = campoUsuario.getText().trim();
        String senha = new String(campoSenha.getPassword());

        if (usuario.equals(USUARIO_ADMIN) && senha.equals(SENHA_ADMIN)) {
            lblErro.setText(" ");
            telaPrincipal.navegarPara(TelaPrincipal.TELA_MENU);
        } else {
            lblErro.setText("Usuário ou senha incorretos.");
            campoSenha.setText("");
        }
    }

    // =====================================================================
    // Métodos utilitários de estilo
    // =====================================================================

    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setForeground(new Color(148, 163, 184));
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JTextField criarCampoTexto(String placeholder) {
        JTextField campo = new JTextField(placeholder);
        estilizarCampo(campo);
        return campo;
    }

    private void estilizarCampo(JTextField campo) {
        campo.setBackground(new Color(15, 23, 42));
        campo.setForeground(new Color(226, 232, 240));
        campo.setCaretColor(new Color(226, 232, 240));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85), 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void estilizarBotaoPrimario(JButton botao) {
        botao.setBackground(new Color(59, 130, 246));
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Segoe UI", Font.BOLD, 14));
        botao.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        botao.setFocusPainted(false);
        botao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        botao.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
    }
}