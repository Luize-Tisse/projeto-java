package service;

import model.Pessoa;
import model.TipoPessoa;
import util.Arquivo;
import util.Log;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PessoaService {
    private static final String ARQUIVO = "dados/pessoas.csv";
    private final List<Pessoa> pessoas = new ArrayList<>();

    public PessoaService() {
        carregar();
    }

    private void carregar() {
        pessoas.clear();
        for (String linha : Arquivo.lerLinhas(ARQUIVO)) {
            Pessoa p = Pessoa.deCsv(linha);
            if (p != null) pessoas.add(p);
        }
    }

    private void salvar() {
        List<String> linhas = new ArrayList<>();
        for (Pessoa p : pessoas) linhas.add(p.paraCsv());
        Arquivo.escreverLinhas(ARQUIVO, linhas);
    }

    private int proximoCodigo() {
        int max = 0;
        for (Pessoa p : pessoas) if (p.getCodigo() > max) max = p.getCodigo();
        return max + 1;
    }

    public Pessoa cadastrar(String nome, TipoPessoa tipo) {
        Pessoa p = new Pessoa(proximoCodigo(), nome, tipo);
        pessoas.add(p);
        salvar();
        Log.registrar("CADASTRO_PESSOA", p.paraCsv());
        return p;
    }

    public List<Pessoa> listarOrdenadoPorNome() {
        List<Pessoa> copia = new ArrayList<>(pessoas);
        copia.sort(Comparator.comparing(Pessoa::getNome, String.CASE_INSENSITIVE_ORDER));
        return copia;
    }

    public Pessoa buscarPorCodigo(int codigo) {
        for (Pessoa p : pessoas) if (p.getCodigo() == codigo) return p;
        return null;
    }

    public boolean atualizar(int codigo, String novoNome, TipoPessoa novoTipo) {
        Pessoa p = buscarPorCodigo(codigo);
        if (p == null) return false;
        p.setNome(novoNome);
        p.setTipo(novoTipo);
        salvar();
        Log.registrar("ATUALIZACAO_PESSOA", p.paraCsv());
        return true;
    }

    public boolean excluir(int codigo) {
        Pessoa p = buscarPorCodigo(codigo);
        if (p == null) return false;
        pessoas.remove(p);
        salvar();
        Log.registrar("EXCLUSAO_PESSOA", p.paraCsv());
        return true;
    }
}
