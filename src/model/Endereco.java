package model;

public class Endereco extends EntidadeBase {
    private int codigoPessoa;
    private TipoEndereco tipo;
    private String cep;
    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String uf;

    public Endereco() {}

    public Endereco(int codigo, int codigoPessoa, TipoEndereco tipo,
                    String cep, String logradouro, String numero,
                    String complemento, String bairro, String cidade, String uf) {
        super(codigo);
        this.codigoPessoa = codigoPessoa;
        this.tipo = tipo;
        this.cep = cep;
        this.logradouro = logradouro;
        this.numero = numero;
        this.complemento = complemento;
        this.bairro = bairro;
        this.cidade = cidade;
        this.uf = uf;
    }

    public int getCodigoPessoa() { return codigoPessoa; }
    public void setCodigoPessoa(int codigoPessoa) { this.codigoPessoa = codigoPessoa; }
    public TipoEndereco getTipo() { return tipo; }
    public void setTipo(TipoEndereco tipo) { this.tipo = tipo; }
    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }
    public String getLogradouro() { return logradouro; }
    public void setLogradouro(String logradouro) { this.logradouro = logradouro; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getComplemento() { return complemento; }
    public void setComplemento(String complemento) { this.complemento = complemento; }
    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }
    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    public String getUf() { return uf; }
    public void setUf(String uf) { this.uf = uf; }

    @Override
    public String paraCsv() {
        return codigo + ";" + codigoPessoa + ";" + tipo.name() + ";" +
               cep + ";" + logradouro + ";" + numero + ";" +
               complemento + ";" + bairro + ";" + cidade + ";" + uf;
    }

    public static Endereco deCsv(String linha) {
        String[] p = linha.split(";", -1);
        if (p.length < 10) return null;
        return new Endereco(
            Integer.parseInt(p[0]),
            Integer.parseInt(p[1]),
            TipoEndereco.valueOf(p[2]),
            p[3], p[4], p[5], p[6], p[7], p[8], p[9]
        );
    }

    @Override
    public String toString() {
        return String.format("[%d] (%s) %s, %s - %s, %s/%s - CEP %s%s",
            codigo, tipo, logradouro, numero, bairro, cidade, uf, cep,
            (complemento == null || complemento.isEmpty() ? "" : " - " + complemento));
    }
}
