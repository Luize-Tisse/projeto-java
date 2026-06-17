package service;

import model.Produto;
import util.Arquivo;
import util.Log;

import java.util.ArrayList;
import java.util.List;

public class ProdutoService {
    private static final String ARQUIVO = "dados/produtos.csv";
    private final List<Produto> produtos = new ArrayList<>();

    public ProdutoService() {
        carregar();
    }

    private void carregar() {
        produtos.clear();
        for (String linha : Arquivo.lerLinhas(ARQUIVO)) {
            Produto p = Produto.deCsv(linha);
            if (p != null) produtos.add(p);
        }
    }

    private void salvar() {
        List<String> linhas = new ArrayList<>();
        for (Produto p : produtos) linhas.add(p.paraCsv());
        Arquivo.escreverLinhas(ARQUIVO, linhas);
    }

    private int proximoCodigo() {
        int max = 0;
        for (Produto p : produtos) if (p.getCodigo() > max) max = p.getCodigo();
        return max + 1;
    }

    public Produto cadastrar(String descricao, double custo, double precoVenda, int codigoFornecedor) {
        Produto p = new Produto(proximoCodigo(), descricao, custo, precoVenda, codigoFornecedor);
        produtos.add(p);
        salvar();
        Log.registrar("CADASTRO_PRODUTO", p.paraCsv());
        return p;
    }

    public List<Produto> listar(String filtroDesc, String sortBy) {
        List<Produto> resultado = new ArrayList<>();
        for (Produto p : produtos) {
            if (filtroDesc == null || p.getDescricao().toLowerCase().contains(filtroDesc.toLowerCase())) {
                resultado.add(p);
            }
        }

        if ("descricao".equalsIgnoreCase(sortBy)) {
            resultado.sort((a, b) -> a.getDescricao().compareToIgnoreCase(b.getDescricao()));
        } else if ("preco".equalsIgnoreCase(sortBy)) {
            resultado.sort((a, b) -> Double.compare(a.getPrecoVenda(), b.getPrecoVenda()));
        } else {
            resultado.sort((a, b) -> Integer.compare(a.getCodigo(), b.getCodigo()));
        }
        
        return resultado;
    }

    public Produto buscarPorCodigo(int codigo) {
        for (Produto p : produtos) if (p.getCodigo() == codigo) return p;
        return null;
    }

    public boolean atualizar(Produto p) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getCodigo() == p.getCodigo()) {
                produtos.set(i, p);
                salvar();
                Log.registrar("ATUALIZACAO_PRODUTO", p.paraCsv());
                return true;
            }
        }
        return false;
    }

    public boolean excluir(int codigo) {
        Produto p = buscarPorCodigo(codigo);
        if (p == null) return false;
        produtos.remove(p);
        salvar();
        Log.registrar("EXCLUSAO_PRODUTO", p.paraCsv());
        return true;
    }
}
