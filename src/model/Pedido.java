package model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Pedido extends EntidadeBase {
    private int codigoCliente;
    private int codigoEnderecoEntrega;
    private List<ItemPedido> itens = new ArrayList<>();
    private double montanteTotal;

    public Pedido() {}

    public Pedido(int codigo, int codigoCliente, int codigoEnderecoEntrega) {
        super(codigo);
        this.codigoCliente = codigoCliente;
        this.codigoEnderecoEntrega = codigoEnderecoEntrega;
    }

    public int getCodigoCliente() { return codigoCliente; }
    public void setCodigoCliente(int codigoCliente) { this.codigoCliente = codigoCliente; }

    public int getCodigoEnderecoEntrega() { return codigoEnderecoEntrega; }
    public void setCodigoEnderecoEntrega(int codigoEnderecoEntrega) { this.codigoEnderecoEntrega = codigoEnderecoEntrega; }

    public List<ItemPedido> getItens() { return itens; }
    public void setItens(List<ItemPedido> itens) { this.itens = itens; }

    public double getMontanteTotal() {
        return itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }

    @Override
    public String paraCsv() {
        // formato: codigo;codigoCliente;codigoEnderecoEntrega;item1|item2|item3
        String itensCsv = itens.stream()
            .map(ItemPedido::paraCsv)
            .collect(Collectors.joining("|"));
        return codigo + ";" + codigoCliente + ";" + codigoEnderecoEntrega + ";" + itensCsv;
    }

    public static Pedido deCsv(String linha) {
        String[] p = linha.split(";", -1);
        if (p.length < 4) return null;
        Pedido ped = new Pedido(
            Integer.parseInt(p[0]),
            Integer.parseInt(p[1]),
            Integer.parseInt(p[2])
        );
        if (!p[3].isEmpty()) {
            String[] itensPartes = p[3].split("\\|");
            for (String s : itensPartes) {
                ItemPedido item = ItemPedido.deCsv(s);
                if (item != null) ped.getItens().add(item);
            }
        }
        return ped;
    }

    @Override
    public String toString() {
        return String.format("Pedido #%d | Cliente: %d | Total: R$%.2f | Itens: %d", 
            codigo, codigoCliente, getMontanteTotal(), itens.size());
    }
}
