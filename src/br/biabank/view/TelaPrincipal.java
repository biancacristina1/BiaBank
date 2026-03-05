package br.biabank.view;

import br.biabank.service.BancoService;

import javax.swing.*;
import java.awt.*;

/**
 * Janela principal do sistema. Gerencia a navegação entre telas via CardLayout.
 * Conceito POO: Herança (estende JFrame), Composição (contém todas as telas como painéis)
 */
public class TelaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private CardLayout cardLayout;
    private JPanel painelPrincipal;
    private BancoService bancoService;

    // Nomes das telas para o CardLayout
    public static final String TELA_LOGIN       = "LOGIN";
    public static final String TELA_MENU        = "MENU";
    public static final String TELA_CLIENTES    = "CLIENTES";
    public static final String TELA_CONTAS      = "CONTAS";
    public static final String TELA_OPERACOES   = "OPERACOES";
    public static final String TELA_EXTRATO     = "EXTRATO";
    public static final String TELA_FUNCIONARIO = "FUNCIONARIO";

    public TelaPrincipal() {
        this.bancoService = new BancoService();
        inicializar();
    }

    private void inicializar() {
        setTitle("🏦 BiaBank — Sistema Bancário");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centraliza na tela
        setResizable(false);

        // Layout principal com CardLayout para troca de telas
        cardLayout = new CardLayout();
        painelPrincipal = new JPanel(cardLayout);
        painelPrincipal.setBackground(new Color(30, 41, 59));

        // Adiciona todas as telas ao painel principal
        painelPrincipal.add(new TelaLogin(this),                    TELA_LOGIN);
        painelPrincipal.add(new TelaMenu(this),                     TELA_MENU);
        painelPrincipal.add(new TelaGerenciarClientes(this, bancoService), TELA_CLIENTES);
        painelPrincipal.add(new TelaGerenciarContas(this, bancoService),   TELA_CONTAS);
        painelPrincipal.add(new TelaOperacoes(this, bancoService),   TELA_OPERACOES);
        painelPrincipal.add(new TelaExtrato(this, bancoService),    TELA_EXTRATO);

        add(painelPrincipal);

        // Começa pela tela de login
        navegarPara(TELA_LOGIN);
        setVisible(true);
    }

    /**
     * Navega para a tela especificada pelo nome.
     * Usa o CardLayout para exibir o painel correto.
     */
    public void navegarPara(String nomeTela) {
        cardLayout.show(painelPrincipal, nomeTela);
    }

    public BancoService getBancoService() {
        return bancoService;
    }

    // Ponto de entrada da aplicação
    public static void main(String[] args) {
        // Boa prática: inicializar Swing na Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new TelaPrincipal());
    }
}
