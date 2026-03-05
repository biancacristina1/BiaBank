package br.biabank.service;

import br.biabank.exception.*;
import br.biabank.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Serviço principal do banco. Orquestra todas as operações do sistema.
 * Conceito POO: Composição (possui listas de clientes, contas e transações)
 *              Single Responsibility: delega persistência ao PersistenciaService
 */
public class BancoService {

    private List<Cliente> clientes;
    private List<Conta> contas;
    private List<Transacao> historicoGeral;
    private int contadorContas;

    public BancoService() {
        this.clientes = new ArrayList<>();
        this.contas = new ArrayList<>();
        this.historicoGeral = new ArrayList<>();
        this.contadorContas = 1000;
        carregarDados();
    }

    // =====================================================================
    // GESTÃO DE CLIENTES
    // =====================================================================

    /**
     * Cadastra um novo cliente, validando duplicidade de CPF.
     * @throws ClienteJaCadastradoException se CPF já existir
     */
    public Cliente cadastrarCliente(String nome, String cpf, String email,
                                    String telefone, String endereco)
            throws ClienteJaCadastradoException {

        // Verifica se CPF já está cadastrado
        if (buscarClientePorCpf(cpf).isPresent()) {
            throw new ClienteJaCadastradoException(cpf);
        }

        Cliente novoCliente = new Cliente(nome, cpf, email, telefone, endereco);
        clientes.add(novoCliente);
        salvarDados();
        return novoCliente;
    }

    public Optional<Cliente> buscarClientePorCpf(String cpf) {
        return clientes.stream()
                .filter(c -> c.getCpf().equals(cpf))
                .findFirst();
    }

    public List<Cliente> listarClientes() {
        return new ArrayList<>(clientes);
    }

    // =====================================================================
    // GESTÃO DE CONTAS
    // =====================================================================

    /**
     * Abre uma nova conta para o cliente informado.
     * @param tipoConta "CORRENTE" ou "POUPANCA"
     * @throws ContaNaoEncontradaException se cliente não encontrado
     */
    public Conta abrirConta(Cliente cliente, String tipoConta) {
        String numeroConta = gerarNumeroConta();
        Conta novaConta;

        if (tipoConta.equalsIgnoreCase("CORRENTE")) {
            novaConta = new ContaCorrente(numeroConta, cliente);
        } else {
            novaConta = new ContaPoupanca(numeroConta, cliente);
        }

        contas.add(novaConta);
        cliente.adicionarConta(novaConta);
        salvarDados();
        return novaConta;
    }

    public Conta buscarConta(String numeroConta) throws ContaNaoEncontradaException {
        return contas.stream()
                .filter(c -> c.getNumeroConta().equals(numeroConta))
                .findFirst()
                .orElseThrow(() -> new ContaNaoEncontradaException(numeroConta));
    }

    public List<Conta> listarContas() {
        return new ArrayList<>(contas);
    }

    public List<Conta> listarContasPorCliente(Cliente cliente) {
        return contas.stream()
                .filter(c -> c.getTitular().getCpf().equals(cliente.getCpf()))
                .collect(Collectors.toList());
    }

    // =====================================================================
    // OPERAÇÕES BANCÁRIAS (usa Polimorfismo de Transacao)
    // =====================================================================

    /**
     * Executa qualquer transação do sistema (depósito, saque ou transferência).
     * Polimorfismo: t.executar() chama a implementação correta da subclasse.
     */
    public void realizarTransacao(Transacao transacao) throws BancoException {
        transacao.executar(); // POLIMORFISMO em ação!
        historicoGeral.add(transacao);
        salvarDados();
    }

    public void depositar(String numeroConta, double valor) throws BancoException {
        Conta conta = buscarConta(numeroConta);
        verificarContaAtiva(conta);
        Deposito deposito = new Deposito(conta, valor);
        realizarTransacao(deposito);
    }

    public void sacar(String numeroConta, double valor) throws BancoException {
        Conta conta = buscarConta(numeroConta);
        verificarContaAtiva(conta);
        Saque saque = new Saque(conta, valor);
        realizarTransacao(saque);
    }

    public void transferir(String numeroOrigem, String numeroDestino, double valor) throws BancoException {
        Conta origem = buscarConta(numeroOrigem);
        Conta destino = buscarConta(numeroDestino);
        verificarContaAtiva(origem);
        verificarContaAtiva(destino);
        Transferencia transferencia = new Transferencia(origem, destino, valor);
        realizarTransacao(transferencia);
    }

    public void encerrarConta(String numeroConta) throws ContaNaoEncontradaException {
        Conta conta = buscarConta(numeroConta);
        conta.encerrar();
        salvarDados();
    }

    // =====================================================================
    // EXTRATO
    // =====================================================================

    public List<Transacao> gerarExtrato(String numeroConta) throws ContaNaoEncontradaException {
        Conta conta = buscarConta(numeroConta);
        return new ArrayList<>(conta.getHistorico());
    }

    public List<Transacao> getHistoricoGeral() {
        return new ArrayList<>(historicoGeral);
    }

    // =====================================================================
    // UTILITÁRIOS PRIVADOS
    // =====================================================================

    private void verificarContaAtiva(Conta conta) throws ContaInativaException {
        if (!conta.isAtiva()) {
            throw new ContaInativaException(conta.getNumeroConta());
        }
    }

    private String gerarNumeroConta() {
        return String.format("%05d-%d", ++contadorContas, (int)(Math.random() * 9));
    }

    private void salvarDados() {
        PersistenciaService.salvarClientes(clientes);
        PersistenciaService.salvarContas(contas);
    }

    private void carregarDados() {
        List<Cliente> clientesCarregados = PersistenciaService.carregarClientes();
        List<Conta> contasCarregadas = PersistenciaService.carregarContas();

        if (clientesCarregados != null) this.clientes = clientesCarregados;
        if (contasCarregadas != null) {
            this.contas = contasCarregadas;
            // ajusta o contador para evitar colisão de números
            this.contadorContas = contas.size() + 1000;
        }
    }
}
