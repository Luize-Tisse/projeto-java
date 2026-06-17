package model;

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

    public abstract String paraCsv();
}
