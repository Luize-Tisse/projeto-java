import model.*;
import service.EnderecoService;
import service.PessoaService;
import util.Arquivo;
import util.Entrada;
import util.Menu;

import java.util.List;

public class Main {

    private static final PessoaService pessoaService = new PessoaService();
    private static final EnderecoService enderecoService = new EnderecoService();

    public static void main(String[] args) {
        Arquivo.garantirPasta("dados");
        Arquivo.garantirPasta("log");

        while (true) {
            Menu.exibir("menus/menu_principal.txt");
            int op = Entrada.inteiro("");
            switch (op) {
                case 1:
                    menuPessoas();
                    break;
                case 2:
                    menuEnderecos();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    return;
                default:
                    System.out.println("Opcao invalida.");
            }
        }
    }

    private static void menuPessoas() {
        while (true) {
            Menu.exibir("menus/menu_pessoa.txt");
            int op = Entrada.inteiro("");
            switch (op) {
                case 1:
                    cadastrarPessoa();
                    break;
                case 2:
                    listarPessoas();
                    break;
                case 3:
                    buscarPessoa();
                    break;
                case 4:
                    atualizarPessoa();
                    break;
                case 5:
                    excluirPessoa();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Opcao invalida.");
            }
        }
    }

    private static void cadastrarPessoa() {
        String nome = Entrada.textoObrigatorio("Nome");
        System.out.println("Tipo: 1-Cliente  2-Fornecedor  3-Ambos");
        TipoPessoa tipo = TipoPessoa.deTexto(Entrada.textoObrigatorio("Tipo"));
        Pessoa p = pessoaService.cadastrar(nome, tipo);
        System.out.println("Cadastrada: " + p);
    }

    private static void listarPessoas() {
        List<Pessoa> lista = pessoaService.listarOrdenadoPorNome();
        if (lista.isEmpty()) {
            System.out.println("(nenhuma pessoa cadastrada)");
            return;
        }
        System.out.println("--- PESSOAS ---");
        for (Pessoa p : lista)
            System.out.println(p);
    }

    private static void buscarPessoa() {
        int cod = Entrada.inteiro("Codigo");
        Pessoa p = pessoaService.buscarPorCodigo(cod);
        System.out.println(p == null ? "Nao encontrada." : p);
    }

    private static void atualizarPessoa() {
        int cod = Entrada.inteiro("Codigo");
        Pessoa p = pessoaService.buscarPorCodigo(cod);
        if (p == null) {
            System.out.println("Nao encontrada.");
            return;
        }
        System.out.println("Atual: " + p);
        String nome = Entrada.textoObrigatorio("Novo nome");
        System.out.println("Tipo: 1-Cliente  2-Fornecedor  3-Ambos");
        TipoPessoa tipo = TipoPessoa.deTexto(Entrada.textoObrigatorio("Novo tipo"));
        pessoaService.atualizar(cod, nome, tipo);
        System.out.println("Atualizada.");
    }

    private static void excluirPessoa() {
        int cod = Entrada.inteiro("Codigo");
        if (pessoaService.excluir(cod)) {
            enderecoService.excluirPorPessoa(cod);
            System.out.println("Excluida (e seus enderecos).");
        } else {
            System.out.println("Nao encontrada.");
        }
    }

    private static void menuEnderecos() {
        while (true) {
            Menu.exibir("menus/menu_endereco.txt");
            int op = Entrada.inteiro("");
            switch (op) {
                case 1:
                    cadastrarEndereco();
                    break;
                case 2:
                    listarEnderecos();
                    break;
                case 3:
                    atualizarEndereco();
                    break;
                case 4:
                    excluirEndereco();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Opcao invalida.");
            }
        }
    }

    private static void cadastrarEndereco() {
        int codPessoa = Entrada.inteiro("Codigo da pessoa");
        Pessoa p = pessoaService.buscarPorCodigo(codPessoa);
        if (p == null) {
            System.out.println("Pessoa nao encontrada.");
            return;
        }
        System.out.println("Tipo: 1-Comercial 2-Residencial 3-Entrega 4-Correspondencia");
        TipoEndereco tipo = TipoEndereco.deTexto(Entrada.textoObrigatorio("Tipo"));
        String cep = Entrada.cep("CEP (somente numeros)");
        String log = Entrada.textoObrigatorio("Logradouro");
        String num = Entrada.textoObrigatorio("Numero");
        String comp = Entrada.texto("Complemento");
        String bairro = Entrada.textoObrigatorio("Bairro");
        String cidade = Entrada.textoObrigatorio("Cidade");
        String uf = Entrada.textoObrigatorio("UF");
        Endereco e = enderecoService.cadastrar(codPessoa, tipo, cep, log, num, comp, bairro, cidade, uf);
        System.out.println("Cadastrado: " + e);
    }

    private static void listarEnderecos() {
        int codPessoa = Entrada.inteiro("Codigo da pessoa");
        List<Endereco> lista = enderecoService.listarPorPessoa(codPessoa);
        if (lista.isEmpty()) {
            System.out.println("(sem enderecos)");
            return;
        }
        for (Endereco e : lista)
            System.out.println(e);
    }

    private static void atualizarEndereco() {
        int cod = Entrada.inteiro("Codigo do endereco");
        Endereco e = enderecoService.buscarPorCodigo(cod);
        if (e == null) {
            System.out.println("Nao encontrado.");
            return;
        }
        System.out.println("Atual: " + e);
        System.out.println("Tipo: 1-Comercial 2-Residencial 3-Entrega 4-Correspondencia");
        e.setTipo(TipoEndereco.deTexto(Entrada.textoObrigatorio("Tipo")));
        e.setCep(Entrada.cep("CEP"));
        e.setLogradouro(Entrada.textoObrigatorio("Logradouro"));
        e.setNumero(Entrada.textoObrigatorio("Numero"));
        e.setComplemento(Entrada.texto("Complemento"));
        e.setBairro(Entrada.textoObrigatorio("Bairro"));
        e.setCidade(Entrada.textoObrigatorio("Cidade"));
        e.setUf(Entrada.textoObrigatorio("UF"));
        enderecoService.atualizar(e);
        System.out.println("Atualizado.");
    }

    private static void excluirEndereco() {
        int cod = Entrada.inteiro("Codigo do endereco");
        System.out.println(enderecoService.excluir(cod) ? "Excluido." : "Nao encontrado.");
    }
}
