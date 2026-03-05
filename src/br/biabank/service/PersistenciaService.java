package br.biabank.service;

import br.biabank.model.Cliente;
import br.biabank.model.Conta;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Serviço responsável por salvar e carregar dados usando serialização Java.
 * Conceito POO: Persistência via Serializable (ObjectOutputStream / ObjectInputStream)
 */
public class PersistenciaService {

    private static final String DIRETORIO = "dados/";
    private static final String ARQUIVO_CLIENTES = DIRETORIO + "clientes.dat";
    private static final String ARQUIVO_CONTAS   = DIRETORIO + "contas.dat";

    // Garante que o diretório de dados existe
    static {
        new File(DIRETORIO).mkdirs();
    }

    // =====================================================================
    // CLIENTES
    // =====================================================================

    public static void salvarClientes(List<Cliente> clientes) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(ARQUIVO_CLIENTES))) {
            oos.writeObject(clientes);
        } catch (IOException e) {
            System.err.println("Erro ao salvar clientes: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Cliente> carregarClientes() {
        File arquivo = new File(ARQUIVO_CLIENTES);
        if (!arquivo.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(arquivo))) {
            return (List<Cliente>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar clientes: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // =====================================================================
    // CONTAS
    // =====================================================================

    public static void salvarContas(List<Conta> contas) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(ARQUIVO_CONTAS))) {
            oos.writeObject(contas);
        } catch (IOException e) {
            System.err.println("Erro ao salvar contas: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Conta> carregarContas() {
        File arquivo = new File(ARQUIVO_CONTAS);
        if (!arquivo.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(arquivo))) {
            return (List<Conta>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar contas: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // =====================================================================
    // UTILITÁRIO: apaga todos os dados (útil para testes)
    // =====================================================================

    public static void limparDados() {
        new File(ARQUIVO_CLIENTES).delete();
        new File(ARQUIVO_CONTAS).delete();
        System.out.println("Dados apagados com sucesso.");
    }
}
