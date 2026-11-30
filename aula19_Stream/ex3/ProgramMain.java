package aula19_Stream.ex3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class ProgramMain {
public static void main(String[] args) {
Locale.setDefault(Locale.US);
String path = "aula19_Stream\\ex3\\dados.txt";
List<Product> listProducts = new ArrayList<>();

try (BufferedReader br = new BufferedReader(new FileReader(path))) {
   String line = br.readLine();
   
   while(line != null) {
      String dadosLine[] = line.split(",");
      String name = dadosLine[0].trim();
      double price = Double.parseDouble(dadosLine[1]);
      int quantity = Integer.parseInt(dadosLine[2]);
      
      Product product = new Product(name, price, quantity);
      listProducts.add(product);

      line = br.readLine();
   }
} catch (IOException e) {
   System.err.println("Error: " + e.getMessage());
}

// listProducts.forEach(System.out::println);

//1.1. Exiba todos os produtos com preço superior a R$ 500,00.
System.out.println("\nEx1.1");
List<Product> more500 = listProducts.stream().filter(product -> product.getPrice() >= 500).collect(Collectors.toList());
more500.forEach(System.out::println);

//1.2. Exiba os produtos que possuem quantidade superior a 10 unidades.
System.out.println("\nEx1.2");
listProducts.stream().filter(product -> product.getQuantity() >= 10).forEach(System.out::println);

//1.3. Ordene os produtos pelo nome em ordem alfabética.
System.out.println("\nEx1.3");
List<Product> listSorted = listProducts.stream().sorted(Comparator.comparing(Product::getName, String.CASE_INSENSITIVE_ORDER)).collect(Collectors.toList());

listSorted.forEach(System.out::println);

//1.4. Ordene os produtos pelo preço em ordem crescente.
System.out.println("\nEx1.4");
listProducts.stream().sorted(Comparator.comparing(Product::getPrice)).forEach(System.out::println);

//1.5 Ordene os produtos pelo preço em ordem decrescente.
System.out.println("\nEx1.5");
listProducts.stream().sorted(Comparator.comparing(Product::getPrice).reversed()).forEach(System.out::println);

//2.1 Crie uma nova lista contendo apenas os nomes dos produtos.
System.out.println("\nEx2.1");
List<String> listaNomes = new ArrayList<>();
listaNomes = listProducts.stream().map(Product::getName).collect(Collectors.toList());
listaNomes.forEach(System.out::println);

//2.2 Crie uma nova lista contendo os produtos com preço inferior a R$ 1.000,00.
System.out.println("\nEx2.2");
List<Product> listaFiltro22 = listProducts.stream().filter(product -> product.getPrice() < 1000).collect(Collectors.toList());
listaFiltro22.forEach(System.out::println);

//2.3 Exiba os nomes dos produtos em letras maiúsculas.
System.out.println("\nEx2.3");
List<Product> listaUpper = listProducts.stream().map(product -> 
   new Product(product.getName().toUpperCase(), product.getPrice(), product.getQuantity()))
   .collect(Collectors.toList());

   listaUpper.forEach(System.out::println);

//2.4 Crie uma lista contendo apenas os produtos disponíveis em estoque (quantidade maior que zero).
System.out.println("\nEx2.4");
List<Product> emEstoque = listProducts.stream().filter(product -> product.getQuantity() > 0).collect(Collectors.toList());
emEstoque.forEach(System.out::println);

//3.1 Calcule o preço médio dos produtos
System.out.println("\nEx3.1");
Double media = listProducts.stream().mapToDouble(Product::getPrice).average().orElse(0.0);
System.out.println(media);

//3.2 Encontre o produto mais caro
System.out.println("\nEx3.2");
Double maxPrice = listProducts.stream().map(Product::getPrice).max(Double::compareTo).orElse(0.0);
System.out.println(maxPrice);

//3.3 Encontre o produto mais barato
System.out.println("\nEx3.3");
Double minPrice = listProducts.stream().map(Product::getPrice).min(Double::compareTo).orElse(0.0);
System.out.println(minPrice);

//3.4 Calcule a quantidade total de produtos em estoque
System.out.println("\nEx3.4");
Integer totalEstoque = listProducts.stream().mapToInt(Product::getQuantity).sum();
System.out.println(totalEstoque);

//3.5 Verifique se existe algum produto com preço superior a R$ 3.000,00.
System.out.println("\nEx3.5");
List<Product> maior3000 = listProducts.stream().filter(product -> product.getPrice() > 3000).toList();
maior3000.forEach(System.out::println);

//3.6 Verifique se todos os produtos possuem quantidade superior a zero
System.out.println("\nEx3.6");

Boolean estoqueZerado = listProducts.stream().anyMatch(product -> product.getQuantity() == 0);
System.out.println(estoqueZerado);

List<Product> listaEstoqueZerado = listProducts.stream().filter(product -> product.getQuantity() == 0).toList();
listaEstoqueZerado.forEach(System.out::println);






}
}
