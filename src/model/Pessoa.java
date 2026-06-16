package model;

// ENCAPSULAMENTO: atributos privados + getters/setters
// HERANCA: estende EntidadeBase
// POLIMORFISMO: sobrescreve toString() e paraCsv()
public class Pessoa extends EntidadeBase {
    private String nome;
    private TipoPessoa tipo;

    public Pessoa() {}

    public Pessoa(int codigo, String nome, TipoPessoa tipo) {
        super(codigo);
        this.nome = nome;
        this.tipo = tipo;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public TipoPessoa getTipo() { return tipo; }
    public void setTipo(TipoPessoa tipo) { this.tipo = tipo; }

    @Override
    public String paraCsv() {
        // formato: codigo;nome;tipo
        return codigo + ";" + nome + ";" + tipo.name();
    }

    public static Pessoa deCsv(String linha) {
        String[] p = linha.split(";", -1);
        if (p.length < 3) return null;
        return new Pessoa(
            Integer.parseInt(p[0]),
            p[1],
            TipoPessoa.valueOf(p[2])
        );
    }

    @Override
    public String toString() {
        return String.format("[%d] %s (%s)", codigo, nome, tipo);
    }
}
