package br.com.spedison.dia_001;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


public class MainModoLeituraNIO {
    public static void main(String[] args) {

        String fileName = "/mnt/dados/bancos/acidentes-dos-estados-unidos/US_Accidents_March23.csv";

        Path file = Paths.get(fileName);
        try(BufferedReader br = Files.newBufferedReader(file, StandardCharsets.UTF_8)){
            String linha;
            while ((linha = br.readLine()) != null){
                String [] campos = linha.split("[,]");
                if (campos[1].equals("Source2")) {
                    System.out.println(linha);
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}