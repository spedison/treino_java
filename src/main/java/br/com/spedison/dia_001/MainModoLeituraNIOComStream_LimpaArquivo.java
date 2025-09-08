package br.com.spedison.dia_001;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Stream;


public class MainModoLeituraNIOComStream_LimpaArquivo {
    public static void main(String[] args) {

        final Pattern regExpClean = Pattern.compile("(?i)^(campus|instituto|[0-9])");

        String fileName = "nomes.txt";

        Predicate<String> filtro = (s) -> {
            var strLimpa = s.trim().toLowerCase();

            if (strLimpa.isEmpty()) return false;

            if (strLimpa.contains("masculino") ||
                    strLimpa.contains("feminino") ||
                    strLimpa.contains("género") ||
                    strLimpa.contains("nome")) {
                return false;
            }

            return !regExpClean.matcher(strLimpa).find();
        };

        Comparator<String> comparator = (s1, s2) -> {
          Character c1 = s1.charAt(2);
          Character c2 = s2.charAt(2);
          return Character.compare(c1, c2);
        };


        Path file = Paths.get(fileName);
        try (Stream<String> lines = Files
                .lines(file, StandardCharsets.UTF_8)) {

            lines
                    .filter(filtro)
                    .filter(s -> s.toLowerCase().startsWith("a") ||s.toLowerCase().startsWith("k") )
                    .filter(s -> s.length() >=3 )
                    .sorted(comparator)
                    .forEach(System.out::println);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}