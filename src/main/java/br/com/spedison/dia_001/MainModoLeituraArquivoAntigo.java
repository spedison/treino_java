package br.com.spedison.dia_001;

import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;


public class MainModoLeituraArquivoAntigo {
    public static void main(String[] args) {

        // Arquivo em https://www.kaggle.com/datasets/joytuntonny/us-accidents-march23
        String fileName = "/mnt/dados/bancos/acidentes-dos-estados-unidos/US_Accidents_March23.csv";

        Path file = Paths.get(fileName);
        try(BufferedReader br = new BufferedReader(new FileReader(file.toFile()))){
            String linha;
            while ((linha = br.readLine()) != null){
                String [] campos = linha.split("[,]");
                if (campos[1].equals("Source1")) {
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