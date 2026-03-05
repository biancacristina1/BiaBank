package br.biabank.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Menu principal do sistema. Botões de navegação para cada funcionalidade.
 */
public class TelaMenu extends JPanel {

    private static final long serialVersionUID = 1L;
    private TelaPrincipal telaPrincipal;

    public TelaMenu(TelaPrincipal telaPrincipal) {
        this.telaPrincipal = telaPrincipal;
        inicializar();
    }

    private void inicializar() {
        setLayout(new BorderLayout());
        setBackground(new Color(15, 23, 42));

        // ---- Header ----
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 41, 59));
        header.setBorder(new EmptyBorder(16, 24, 16, 24));

        JLabel lblTitulo = new JLabel("🏦  Banco Digital Biabank");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(241, 245, 249));

        JButton btnSair = new JButton("Sair");
        btnSair.setBackground(new Color(239, 68, 68));
        btnSair.setForeground(Color.WHITE);
        btnSair.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSair.setBorder(new EmptyBorder(6, 16, 6, 16));
        btnSair.setFocusPainted(false);
        btnSair.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSair.addActionListener(e -> telaPrincipal.navegarPara(TelaPrincipal.TELA_LOGIN));

        header.add(lblTitulo, BorderLayout.WEST);
        header.add(btnSair, BorderLayout.EAST);

        // ---- Área central com os botões do menu ----
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBackground(new Color(15, 23, 42));
        centro.setBorder(new EmptyBorder(40, 0, 40, 0));

        JPanel grade = new JPanel(new GridLayout(2, 3, 20, 20));
        grade.setBackground(new Color(15, 23, 42));
        grade.setPreferredSize(new Dimension(700, 320));

        grade.add(criarCartaoMenu("👤", "Gerenciar Clientes",
                "Cadastrar e consultar clientes", TelaPrincipal.TELA_CLIENTES,
                new Color(59, 130, 246)));

        grade.add(criarCartaoMenu("🏦", "Gerenciar Contas",
                "Abrir e encerrar contas", TelaPrincipal.TELA_CONTAS,
                new Color(16, 185, 129)));

        grade.add(criarCartaoMenu("💸", "Operações",
                "Depósito, saque e transferência", TelaPrincipal.TELA_OPERACOES,
                new Color(245, 158, 11)));

        grade.add(criarCartaoMenu("📋", "Extrato",
                "Histórico de transações", TelaPrincipal.TELA_EXTRATO,
                new Color(139, 92, 246)));

        grade.add(criarCartaoMenu("📊", "Relatórios",
                "Resumo do sistema", null,
                new Color(236, 72, 153)));

        grade.add(criarCartaoMenu("⚙️", "Configurações",
                "Ajustes do sistema", null,
                new Color(100, 116, 139)));

        centro.add(grade);

        add(header, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
    }

    private JPanel criarCartaoMenu(String icone, String titulo, String descricao,
                                    String tela, Color cor) {
        JPanel cartao = new JPanel();
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));
        cartao.setBackground(new Color(30, 41, 59));
        cartao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85), 1),
                new EmptyBorder(24, 20, 24, 20)
        ));
        cartao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel lblIcone = new JLabel(icone, SwingConstants.CENTER);
        lblIcone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        lblIcone.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTitulo.setForeground(cor);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblDesc = new JLabel(descricao, SwingConstants.CENTER);
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblDesc.setForeground(new Color(100, 116, 139));
        lblDesc.setAlignmentX(Component.CENTER_ALIGNMENT);

        cartao.add(lblIcone);
        cartao.add(Box.createVerticalStrut(10));
        cartao.add(lblTitulo);
        cartao.add(Box.createVerticalStrut(6));
        cartao.add(lblDesc);

        if (tela != null) {
            cartao.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    telaPrincipal.navegarPara(tela);
                }

                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    cartao.setBackground(new Color(51, 65, 85));
                    cartao.repaint();
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    cartao.setBackground(new Color(30, 41, 59));
                    cartao.repaint();
                }
            });
        } else {
            // Funcionalidade não implementada
            cartao.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    JOptionPane.showMessageDialog(cartao, "Funcionalidade em desenvolvimento.",
                            "Em breve", JOptionPane.INFORMATION_MESSAGE);
                }
            });
        }

        return cartao;
    }
}
