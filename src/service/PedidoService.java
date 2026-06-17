package service;

import model.Pedido;
import util.Arquivo;
import util.Log;

import java.util.ArrayList;
import java.util.List;

public class PedidoService {
    private static final String ARQUIVO = "dados/pedidos.csv";
    private final List<Pedido> pedidos = new ArrayList<>();

    public PedidoService() {
        carregar();
    }

    private void carregar() {
        pedidos.clear();
        for (String linha : Arquivo.lerLinhas(ARQUIVO)) {
            Pedido p = Pedido.deCsv(linha);
            if (p != null) pedidos.add(p);
        }
    }

    private void salvar() {
        List<String> linhas = new ArrayList<>();
        for (Pedido p : pedidos) linhas.add(p.paraCsv());
        Arquivo.escreverLinhas(ARQUIVO, linhas);
    }

    private int proximoCodigo() {
        int max = 0;
        for (Pedido p : pedidos) if (p.getCodigo() > max) max = p.getCodigo();
        return max + 1;
    }

    public Pedido cadastrar(Pedido p) {
        p.setCodigo(proximoCodigo());
        pedidos.add(p);
        salvar();
        Log.registrar("CADASTRO_PEDIDO", p.paraCsv());
        return p;
    }

    public List<Pedido> listar(String sortBy) {
        List<Pedido> resultado = new ArrayList<>(pedidos);
        if ("total".equalsIgnoreCase(sortBy)) {
            resultado.sort((a, b) -> Double.compare(b.getMontanteTotal(), a.getMontanteTotal())); // Decrescente
        } else {
            resultado.sort((a, b) -> Integer.compare(a.getCodigo(), b.getCodigo()));
        }
        return resultado;
    }

    public Pedido buscarPorCodigo(int codigo) {
        for (Pedido p : pedidos) if (p.getCodigo() == codigo) return p;
        return null;
    }

    public boolean excluir(int codigo) {
        Pedido p = buscarPorCodigo(codigo);
        if (p == null) return false;
        pedidos.remove(p);
        salvar();
        Log.registrar("EXCLUSAO_PEDIDO", p.paraCsv());
        return true;
    }
}
