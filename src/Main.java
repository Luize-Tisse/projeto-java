import model.*;
import service.*;
import util.Arquivo;
import util.Entrada;
import util.Menu;

import java.util.List;
import java.util.ArrayList;

public class Main {

    private static final PessoaService pessoaService = new PessoaService();
    private static final EnderecoService enderecoService = new EnderecoService();
    private static final ProdutoService produtoService = new ProdutoService();
    private static final PedidoService pedidoService = new PedidoService();

    public static void main(String[] args) {
        Arquivo.garantirPasta("dados");
        Arquivo.garantirPasta("log");

        while (true) {
            Menu.exibir("menus/menu_principal.txt");
            int op = Entrada.inteiro("");
            switch (op) {
                case 1: menuPessoas(); break;
                case 2: menuEnderecos(); break;
                case 3: menuProdutos(); break;
                case 4: menuPedidos(); break;
                case 0:
                    System.out.println("Encerrando...");
                    return;
                default:
                    System.out.println("Opcao invalida.");
            }
        }
    }

    // --- MENU PESSOAS ---
    private static void menuPessoas() {
        while (true) {
            Menu.exibir("menus/menu_pessoa.txt");
            int op = Entrada.inteiro("");
            switch (op) {
                case 1: cadastrarPessoa(); break;
                case 2: listarPessoas(); break;
                case 3: buscarPessoa(); break;
                case 4: atualizarPessoa(); break;
                case 5: excluirPessoa(); break;
                case 0: return;
                default: System.out.println("Opcao invalida.");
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
        System.out.println("Filtrar por nome (deixe vazio para todos):");
        String filtro = Entrada.texto("");
        System.out.println("Ordenar por: 1-Nome 2-Codigo");
        int ord = Entrada.inteiro("");
        String sortBy = (ord == 2) ? "codigo" : "nome";

        List<Pessoa> lista = pessoaService.listar(filtro.isEmpty() ? null : filtro, sortBy);
        if (lista.isEmpty()) {
            System.out.println("(nenhuma pessoa encontrada)");
            return;
        }
        System.out.println("--- PESSOAS ---");
        for (Pessoa p : lista) System.out.println(p);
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
        
        p.setNome(nome);
        p.setTipo(tipo);
        
        if (pessoaService.atualizar(p)) {
            System.out.println("Atualizada com sucesso.");
        } else {
            System.out.println("Erro ao atualizar (inconsistencia de chave).");
        }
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

    // --- MENU ENDERECOS ---
    private static void menuEnderecos() {
        while (true) {
            Menu.exibir("menus/menu_endereco.txt");
            int op = Entrada.inteiro("");
            switch (op) {
                case 1: cadastrarEndereco(); break;
                case 2: listarEnderecos(); break;
                case 3: atualizarEndereco(); break;
                case 4: excluirEndereco(); break;
                case 0: return;
                default: System.out.println("Opcao invalida.");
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
        for (Endereco e : lista) System.out.println(e);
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

    // --- MENU PRODUTOS ---
    private static void menuProdutos() {
        while (true) {
            Menu.exibir("menus/menu_produto.txt");
            int op = Entrada.inteiro("");
            switch (op) {
                case 1: cadastrarProduto(); break;
                case 2: listarProdutos(); break;
                case 3: buscarProduto(); break;
                case 4: atualizarProduto(); break;
                case 5: excluirProduto(); break;
                case 0: return;
                default: System.out.println("Opcao invalida.");
            }
        }
    }

    private static void cadastrarProduto() {
        String desc = Entrada.textoObrigatorio("Descricao");
        double custo = Entrada.decimal("Custo (R$)");
        double venda = Entrada.decimal("Preco de Venda (R$)");
        int codForn = Entrada.inteiro("Codigo do Fornecedor");
        
        Pessoa forn = pessoaService.buscarPorCodigo(codForn);
        if (forn == null || (forn.getTipo() != TipoPessoa.FORNECEDOR && forn.getTipo() != TipoPessoa.AMBOS)) {
            System.out.println("Aviso: Fornecedor nao encontrado ou nao e do tipo FORNECEDOR.");
        }
        
        Produto p = produtoService.cadastrar(desc, custo, venda, codForn);
        System.out.println("Cadastrado: " + p);
    }

    private static void listarProdutos() {
        System.out.println("Filtrar por descricao (vazio para todos):");
        String filtro = Entrada.texto("");
        System.out.println("Ordenar por: 1-Codigo 2-Descricao 3-Preco");
        int ord = Entrada.inteiro("");
        String sortBy = "codigo";
        if (ord == 2) sortBy = "descricao";
        else if (ord == 3) sortBy = "preco";

        List<Produto> lista = produtoService.listar(filtro.isEmpty() ? null : filtro, sortBy);
        if (lista.isEmpty()) {
            System.out.println("(nenhum produto encontrado)");
            return;
        }
        for (Produto p : lista) System.out.println(p);
    }

    private static void buscarProduto() {
        int cod = Entrada.inteiro("Codigo");
        Produto p = produtoService.buscarPorCodigo(cod);
        System.out.println(p == null ? "Nao encontrado." : p);
    }

    private static void atualizarProduto() {
        int cod = Entrada.inteiro("Codigo");
        Produto p = produtoService.buscarPorCodigo(cod);
        if (p == null) {
            System.out.println("Nao encontrado.");
            return;
        }
        System.out.println("Atual: " + p);
        p.setDescricao(Entrada.textoObrigatorio("Nova Descricao"));
        p.setCusto(Entrada.decimal("Novo Custo (R$)"));
        p.setPrecoVenda(Entrada.decimal("Novo Preco de Venda (R$)"));
        p.setCodigoFornecedor(Entrada.inteiro("Novo Codigo do Fornecedor"));
        
        produtoService.atualizar(p);
        System.out.println("Atualizado.");
    }

    private static void excluirProduto() {
        int cod = Entrada.inteiro("Codigo");
        System.out.println(produtoService.excluir(cod) ? "Excluido." : "Nao encontrado.");
    }

    // --- MENU PEDIDOS ---
    private static void menuPedidos() {
        while (true) {
            Menu.exibir("menus/menu_pedido.txt");
            int op = Entrada.inteiro("");
            switch (op) {
                case 1: cadastrarPedido(); break;
                case 2: listarPedidos(); break;
                case 3: detalhesPedido(); break;
                case 4: excluirPedido(); break;
                case 0: return;
                default: System.out.println("Opcao invalida.");
            }
        }
    }

    private static void cadastrarPedido() {
        int codCli = Entrada.inteiro("Codigo do Cliente");
        Pessoa cli = pessoaService.buscarPorCodigo(codCli);
        if (cli == null || (cli.getTipo() != TipoPessoa.CLIENTE && cli.getTipo() != TipoPessoa.AMBOS)) {
            System.out.println("Cliente invalido.");
            return;
        }

        List<Endereco> ends = enderecoService.listarPorPessoa(codCli);
        if (ends.isEmpty()) {
            System.out.println("Cliente nao possui enderecos cadastrados.");
            return;
        }
        System.out.println("Selecione o endereco de entrega:");
        for (Endereco e : ends) System.out.println(e);
        int codEnd = Entrada.inteiro("Codigo do Endereco");
        
        Pedido ped = new Pedido(0, codCli, codEnd);
        
        while (true) {
            int codProd = Entrada.inteiro("Codigo do Produto (0 para finalizar)");
            if (codProd == 0) break;
            Produto prod = produtoService.buscarPorCodigo(codProd);
            if (prod == null) {
                System.out.println("Produto nao encontrado.");
                continue;
            }
            int qtd = Entrada.inteiro("Quantidade");
            ped.getItens().add(new ItemPedido(prod.getCodigo(), prod.getDescricao(), qtd, prod.getPrecoVenda()));
            System.out.println("Item adicionado.");
        }

        if (ped.getItens().isEmpty()) {
            System.out.println("Pedido vazio cancelado.");
        } else {
            pedidoService.cadastrar(ped);
            System.out.println("Pedido realizado! Total: R$" + ped.getMontanteTotal());
        }
    }

    private static void listarPedidos() {
        System.out.println("Ordenar por: 1-Numero 2-Valor Total (Decrescente)");
        int ord = Entrada.inteiro("");
        String sortBy = (ord == 2) ? "total" : "codigo";

        List<Pedido> lista = pedidoService.listar(sortBy);
        if (lista.isEmpty()) {
            System.out.println("(nenhum pedido realizado)");
            return;
        }
        for (Pedido p : lista) System.out.println(p);
    }

    private static void detalhesPedido() {
        int cod = Entrada.inteiro("Numero do Pedido");
        Pedido p = pedidoService.buscarPorCodigo(cod);
        if (p == null) {
            System.out.println("Nao encontrado.");
            return;
        }
        System.out.println("--- DETALHES DO PEDIDO #" + p.getCodigo() + " ---");
        Pessoa cli = pessoaService.buscarPorCodigo(p.getCodigoCliente());
        System.out.println("Cliente: " + (cli != null ? cli.getNome() : "Desconhecido"));
        System.out.println("Itens:");
        for (ItemPedido item : p.getItens()) System.out.println("  - " + item);
        System.out.println("Total: R$" + p.getMontanteTotal());
    }

    private static void excluirPedido() {
        int cod = Entrada.inteiro("Numero do Pedido");
        System.out.println(pedidoService.excluir(cod) ? "Excluido." : "Nao encontrado.");
    }
}
