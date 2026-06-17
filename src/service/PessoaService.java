package service;

import model.Pessoa;
import model.TipoPessoa;
import util.Arquivo;
import util.Log;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PessoaService {

    private static final String ARQUIVO_PESSOAS = "dados/pessoas.csv";
    private final List<Pessoa> listaPessoas = new ArrayList<>();

    public PessoaService() {
        carregarDoArquivo();
    }

    private void carregarDoArquivo() {
        listaPessoas.clear();

        for (String linha : Arquivo.lerLinhas(ARQUIVO_PESSOAS)) {
            Pessoa pessoa = Pessoa.deCsv(linha);
            if (pessoa != null) {
                listaPessoas.add(pessoa);
            }
        }
    }

    private void salvarNoArquivo() {
        List<String> linhas = new ArrayList<>();

        for (Pessoa pessoa : listaPessoas) {
            linhas.add(pessoa.paraCsv());
        }

        Arquivo.escreverLinhas(ARQUIVO_PESSOAS, linhas);
    }

    private int gerarProximoCodigo() {
        int maiorCodigo = 0;

        for (Pessoa pessoa : listaPessoas) {
            if (pessoa.getCodigo() > maiorCodigo) {
                maiorCodigo = pessoa.getCodigo();
            }
        }

        return maiorCodigo + 1;
    }

    public Pessoa cadastrar(String nome, TipoPessoa tipo) {
        Pessoa pessoa = new Pessoa(gerarProximoCodigo(), nome, tipo);
        listaPessoas.add(pessoa);
        salvarNoArquivo();
        Log.registrar("CADASTRO_PESSOA", pessoa.paraCsv());
        return pessoa;
    }

    public List<Pessoa> listar(String filtroNome, String campoOrdenacao) {
        List<Pessoa> resultado = new ArrayList<>();

        for (Pessoa pessoa : listaPessoas) {
            boolean semFiltro = filtroNome == null;
            boolean nomeContemFiltro = pessoa.getNome().toLowerCase().contains(filtroNome.toLowerCase());

            if (semFiltro || nomeContemFiltro) {
                resultado.add(pessoa);
            }
        }

        if ("nome".equalsIgnoreCase(campoOrdenacao)) {
            resultado.sort(Comparator.comparing(Pessoa::getNome, String.CASE_INSENSITIVE_ORDER));
        } else if ("codigo".equalsIgnoreCase(campoOrdenacao)) {
            resultado.sort(Comparator.comparingInt(Pessoa::getCodigo));
        }

        return resultado;
    }

    public Pessoa buscarPorCodigo(int codigo) {
        for (Pessoa pessoa : listaPessoas) {
            if (pessoa.getCodigo() == codigo) {
                return pessoa;
            }
        }
        return null;
    }

    public boolean atualizar(Pessoa pessoaAlterada) {
        for (int indice = 0; indice < listaPessoas.size(); indice++) {
            Pessoa pessoaNaLista = listaPessoas.get(indice);

            if (pessoaNaLista.getCodigo() == pessoaAlterada.getCodigo()) {
                listaPessoas.set(indice, pessoaAlterada);
                salvarNoArquivo();
                Log.registrar("ATUALIZACAO_PESSOA", pessoaAlterada.paraCsv());
                return true;
            }
        }
        return false;
    }

    public boolean excluir(int codigo) {
        Pessoa pessoa = buscarPorCodigo(codigo);

        if (pessoa == null) {
            return false;
        }

        listaPessoas.remove(pessoa);
        salvarNoArquivo();
        Log.registrar("EXCLUSAO_PESSOA", pessoa.paraCsv());
        return true;
    }
}
