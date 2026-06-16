package service;

import model.Endereco;
import model.TipoEndereco;
import util.Arquivo;
import util.Log;

import java.util.ArrayList;
import java.util.List;

public class EnderecoService {
    private static final String ARQUIVO = "dados/enderecos.csv";
    private final List<Endereco> enderecos = new ArrayList<>();

    public EnderecoService() {
        carregar();
    }

    private void carregar() {
        enderecos.clear();
        for (String linha : Arquivo.lerLinhas(ARQUIVO)) {
            Endereco e = Endereco.deCsv(linha);
            if (e != null) enderecos.add(e);
        }
    }

    private void salvar() {
        List<String> linhas = new ArrayList<>();
        for (Endereco e : enderecos) linhas.add(e.paraCsv());
        Arquivo.escreverLinhas(ARQUIVO, linhas);
    }

    private int proximoCodigo() {
        int max = 0;
        for (Endereco e : enderecos) if (e.getCodigo() > max) max = e.getCodigo();
        return max + 1;
    }

    public Endereco cadastrar(int codigoPessoa, TipoEndereco tipo, String cep,
                              String logradouro, String numero, String complemento,
                              String bairro, String cidade, String uf) {
        Endereco e = new Endereco(proximoCodigo(), codigoPessoa, tipo, cep,
                                  logradouro, numero, complemento, bairro, cidade, uf);
        enderecos.add(e);
        salvar();
        Log.registrar("CADASTRO_ENDERECO", e.paraCsv());
        return e;
    }

    public List<Endereco> listarPorPessoa(int codigoPessoa) {
        List<Endereco> r = new ArrayList<>();
        for (Endereco e : enderecos)
            if (e.getCodigoPessoa() == codigoPessoa) r.add(e);
        return r;
    }

    public Endereco buscarPorCodigo(int codigo) {
        for (Endereco e : enderecos) if (e.getCodigo() == codigo) return e;
        return null;
    }

    public boolean atualizar(Endereco atualizado) {
        Endereco atual = buscarPorCodigo(atualizado.getCodigo());
        if (atual == null) return false;
        atual.setTipo(atualizado.getTipo());
        atual.setCep(atualizado.getCep());
        atual.setLogradouro(atualizado.getLogradouro());
        atual.setNumero(atualizado.getNumero());
        atual.setComplemento(atualizado.getComplemento());
        atual.setBairro(atualizado.getBairro());
        atual.setCidade(atualizado.getCidade());
        atual.setUf(atualizado.getUf());
        salvar();
        Log.registrar("ATUALIZACAO_ENDERECO", atual.paraCsv());
        return true;
    }

    public boolean excluir(int codigo) {
        Endereco e = buscarPorCodigo(codigo);
        if (e == null) return false;
        enderecos.remove(e);
        salvar();
        Log.registrar("EXCLUSAO_ENDERECO", e.paraCsv());
        return true;
    }

    public void excluirPorPessoa(int codigoPessoa) {
        enderecos.removeIf(e -> e.getCodigoPessoa() == codigoPessoa);
        salvar();
    }
}
