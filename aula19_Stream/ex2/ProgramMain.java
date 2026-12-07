package aula19_Stream.ex2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class ProgramMain {
public static void main(String[] args) {
Locale.setDefault(Locale.US);
Scanner input = new Scanner(System.in);

ArrayList<Funcionario> listaFuncionario = new ArrayList<>();
String path = "aula19_Stream\\ex2\\dados.txt";

try (BufferedReader br = new BufferedReader(new FileReader(path))) {
   String linha = br.readLine();

   while(linha != null) {
      String dados[] = linha.split(",");
      String nome = dados[0];
      String email = dados[1];
      Double salario = Double.parseDouble(dados[2]);

      Funcionario funcionario = new Funcionario(nome, email, salario);
      listaFuncionario.add(funcionario);

      linha = br.readLine();
   }
} catch (IOException e) {
   System.err.println("Error: " + e.getMessage());
}

System.out.print("Digite o salário para verificar: ");
Double salario = input.nextDouble();
input.nextLine();

listaFuncionario.stream().filter(funcionario -> funcionario.getSalario() >= salario).map(Funcionario::getEmail).forEach(System.out::println);

Double somaSalarioM = listaFuncionario.stream().filter(funcionario -> funcionario.getNome().toUpperCase().startsWith("M")).mapToDouble(Funcionario::getSalario).sum();
System.out.printf("\nSoma de salários com a letra M: R$%.2f ", somaSalarioM);


// listaFuncionario.forEach(System.out::println);

input.close();
} 
}
