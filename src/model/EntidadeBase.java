package model;

// Classe abstrata base - exemplo de HERANCA e ABSTRACAO
public abstract class EntidadeBase {
    protected int codigo;

    public EntidadeBase() {}

    public EntidadeBase(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    // metodo abstrato - cada filha sabe se serializar para CSV
    public abstract String paraCsv();
}
