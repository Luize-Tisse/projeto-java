package model;

public enum TipoEndereco {
    COMERCIAL,
    RESIDENCIAL,
    ENTREGA,
    CORRESPONDENCIA;

    public static TipoEndereco deTexto(String s) {
        if (s == null) return RESIDENCIAL;
        String v = s.trim().toUpperCase();
        switch (v) {
            case "1": case "COMERCIAL": return COMERCIAL;
            case "2": case "RESIDENCIAL": return RESIDENCIAL;
            case "3": case "ENTREGA": return ENTREGA;
            case "4": case "CORRESPONDENCIA": return CORRESPONDENCIA;
            default: return RESIDENCIAL;
        }
    }
}
