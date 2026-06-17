package service;

import model.Endereco;
import model.TipoEndereco;
import util.Arquivo;
import util.Log;

import java.util.ArrayList;
import java.util.List;

public class EnderecoService {

    private static final String ARQUIVO_ENDERECOS = "dados/enderecos.csv";
    private final List<Endereco> listaEnderecos = new ArrayList<>();

    public EnderecoService() {
        carregarDoArquivo();
    }

    private void carregarDoArquivo() {
        listaEnderecos.clear();

        for (String linha : Arquivo.lerLinhas(ARQUIVO_ENDERECOS)) {
            Endereco endereco = Endereco.deCsv(linha);
            if (endereco != null) {
                listaEnderecos.add(endereco);
            }
        }
    }

    private void salvarNoArquivo() {
        List<String> linhas = new ArrayList<>();

        for (Endereco endereco : listaEnderecos) {
            linhas.add(endereco.paraCsv());
        }

        Arquivo.escreverLinhas(ARQUIVO_ENDERECOS, linhas);
    }

    private int gerarProximoCodigo() {
        int maiorCodigo = 0;

        for (Endereco endereco : listaEnderecos) {
            if (endereco.getCodigo() > maiorCodigo) {
                maiorCodigo = endereco.getCodigo();
            }
        }

        return maiorCodigo + 1;
    }

    public Endereco cadastrar(int codigoPessoa, TipoEndereco tipo, String cep,
                              String logradouro, String numero, String complemento,
                              String bairro, String cidade, String uf) {
        Endereco endereco = new Endereco(gerarProximoCodigo(), codigoPessoa, tipo, cep,
                logradouro, numero, complemento, bairro, cidade, uf);
        listaEnderecos.add(endereco);
        salvarNoArquivo();
        Log.registrar("CADASTRO_ENDERECO", endereco.paraCsv());
        return endereco;
    }

    public List<Endereco> listarPorPessoa(int codigoPessoa) {
        List<Endereco> enderecosDaPessoa = new ArrayList<>();

        for (Endereco endereco : listaEnderecos) {
            if (endereco.getCodigoPessoa() == codigoPessoa) {
                enderecosDaPessoa.add(endereco);
            }
        }

        return enderecosDaPessoa;
    }

    public Endereco buscarPorCodigo(int codigo) {
        for (Endereco endereco : listaEnderecos) {
            if (endereco.getCodigo() == codigo) {
                return endereco;
            }
        }
        return null;
    }

    public boolean atualizar(Endereco enderecoAlterado) {
        for (int indice = 0; indice < listaEnderecos.size(); indice++) {
            Endereco enderecoNaLista = listaEnderecos.get(indice);

            if (enderecoNaLista.getCodigo() == enderecoAlterado.getCodigo()) {
                listaEnderecos.set(indice, enderecoAlterado);
                salvarNoArquivo();
                Log.registrar("ATUALIZACAO_ENDERECO", enderecoAlterado.paraCsv());
                return true;
            }
        }
        return false;
    }

    public boolean excluir(int codigo) {
        Endereco endereco = buscarPorCodigo(codigo);

        if (endereco == null) {
            return false;
        }

        listaEnderecos.remove(endereco);
        salvarNoArquivo();
        Log.registrar("EXCLUSAO_ENDERECO", endereco.paraCsv());
        return true;
    }

    public void excluirPorPessoa(int codigoPessoa) {
        boolean removeuAlgum = false;

        for (int indice = listaEnderecos.size() - 1; indice >= 0; indice--) {
            Endereco endereco = listaEnderecos.get(indice);

            if (endereco.getCodigoPessoa() == codigoPessoa) {
                listaEnderecos.remove(indice);
                removeuAlgum = true;
            }
        }

        if (removeuAlgum) {
            salvarNoArquivo();
        }
    }
}
