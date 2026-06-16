package model;

public enum TipoPessoa {
    CLIENTE,
    FORNECEDOR,
    AMBOS;

    public static TipoPessoa deTexto(String s) {
        if (s == null) return CLIENTE;
        String v = s.trim().toUpperCase();
        switch (v) {
            case "1": case "C": case "CLIENTE": return CLIENTE;
            case "2": case "F": case "FORNECEDOR": return FORNECEDOR;
            case "3": case "A": case "AMBOS": return AMBOS;
            default: return CLIENTE;
        }
    }
}
