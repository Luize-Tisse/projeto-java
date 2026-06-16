package util;

public class Menu {
    public static void exibir(String caminhoArquivo) {
        String conteudo = Arquivo.lerTudo(caminhoArquivo);
        if (conteudo.isEmpty()) {
            System.out.println("(menu " + caminhoArquivo + " nao encontrado)");
            return;
        }
        System.out.println();
        System.out.print(conteudo);
        System.out.print(" ");
    }
}
