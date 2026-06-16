package util;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

// Utilitario simples para ler/escrever arquivos texto
public class Arquivo {

    public static void garantirPasta(String caminho) {
        try {
            Files.createDirectories(Paths.get(caminho));
        } catch (IOException e) {
            System.err.println("Erro ao criar pasta " + caminho + ": " + e.getMessage());
        }
    }

    public static List<String> lerLinhas(String caminhoArquivo) {
        List<String> linhas = new ArrayList<>();
        File f = new File(caminhoArquivo);
        if (!f.exists()) return linhas;
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.trim().isEmpty()) linhas.add(linha);
            }
        } catch (IOException e) {
            System.err.println("Erro lendo " + caminhoArquivo + ": " + e.getMessage());
        }
        return linhas;
    }

    public static void escreverLinhas(String caminhoArquivo, List<String> linhas) {
        File f = new File(caminhoArquivo);
        File pai = f.getParentFile();
        if (pai != null && !pai.exists()) pai.mkdirs();
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(f, false), StandardCharsets.UTF_8))) {
            for (String l : linhas) {
                bw.write(l);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro escrevendo " + caminhoArquivo + ": " + e.getMessage());
        }
    }

    public static void anexar(String caminhoArquivo, String linha) {
        File f = new File(caminhoArquivo);
        File pai = f.getParentFile();
        if (pai != null && !pai.exists()) pai.mkdirs();
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(f, true), StandardCharsets.UTF_8))) {
            bw.write(linha);
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Erro anexando em " + caminhoArquivo + ": " + e.getMessage());
        }
    }

    public static String lerTudo(String caminhoArquivo) {
        StringBuilder sb = new StringBuilder();
        for (String linha : lerLinhas(caminhoArquivo)) {
            sb.append(linha).append(System.lineSeparator());
        }
        return sb.toString();
    }
}
