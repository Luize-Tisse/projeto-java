package model;

public class ItemPedido {
    private int codigoProduto;
    private String descricaoProduto;
    private int quantidade;
    private double precoUnitario;

    public ItemPedido() {}

    public ItemPedido(int codigoProduto, String descricaoProduto, int quantidade, double precoUnitario) {
        this.codigoProduto = codigoProduto;
        this.descricaoProduto = descricaoProduto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public int getCodigoProduto() { return codigoProduto; }
    public void setCodigoProduto(int codigoProduto) { this.codigoProduto = codigoProduto; }

    public String getDescricaoProduto() { return descricaoProduto; }
    public void setDescricaoProduto(String descricaoProduto) { this.descricaoProduto = descricaoProduto; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }

    public double getSubtotal() { return quantidade * precoUnitario; }

    public String paraCsv() {
        return codigoProduto + ":" + descricaoProduto + ":" + quantidade + ":" + precoUnitario;
    }

    public static ItemPedido deCsv(String parte) {
        String[] p = parte.split(":");
        if (p.length < 4) return null;
        return new ItemPedido(
            Integer.parseInt(p[0]),
            p[1],
            Integer.parseInt(p[2]),
            Double.parseDouble(p[3])
        );
    }

    @Override
    public String toString() {
        return String.format("%dx %s (R$%.2f) = R$%.2f", 
            quantidade, descricaoProduto, precoUnitario, getSubtotal());
    }
}
