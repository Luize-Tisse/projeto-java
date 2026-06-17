package util;

import java.util.Scanner;

// Wrapper simples sobre Scanner com validacoes basicas
public class Entrada {
    private static final Scanner sc = new Scanner(System.in);

    public static String texto(String rotulo) {
        System.out.print(rotulo + ": ");
        return sc.nextLine().trim();
    }

    public static String textoObrigatorio(String rotulo) {
        while (true) {
            String v = texto(rotulo);
            if (!v.isEmpty()) return v;
            System.out.println("Campo obrigatorio. Tente novamente.");
        }
    }

    public static int inteiro(String rotulo) {
        while (true) {
            String v = texto(rotulo);
            try {
                return Integer.parseInt(v);
            } catch (NumberFormatException e) {
                System.out.println("Numero invalido. Tente novamente.");
            }
        }
    }

    public static double decimal(String rotulo) {
        while (true) {
            String v = texto(rotulo).replace(",", ".");
            try {
                double d = Double.parseDouble(v);
                if (d < 0) {
                    System.out.println("O valor nao pode ser negativo.");
                    continue;
                }
                return d;
            } catch (NumberFormatException e) {
                System.out.println("Valor decimal invalido. Tente novamente.");
            }
        }
    }

    public static int inteiroPositivo(String rotulo) {
        while (true) {
            int v = inteiro(rotulo);
            if (v > 0) return v;
            System.out.println("O valor deve ser um numero inteiro positivo.");
        }
    }

    public static String cep(String rotulo) {
        while (true) {
            String v = textoObrigatorio(rotulo).replaceAll("[^0-9]", "");
            if (v.length() == 8) return v;
            System.out.println("CEP deve ter 8 digitos.");
        }
    }
}
