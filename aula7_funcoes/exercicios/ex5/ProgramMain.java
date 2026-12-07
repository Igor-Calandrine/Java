package aula7_funcoes.exercicios.ex5;

import java.util.Scanner;

public class ProgramMain {
public static void main(String[] args) {

      Scanner scanner = new Scanner(System.in);

      String operacao = scanner.nextLine().trim();
      boolean operacaoValida = false;

      if (operacao.equals("DEPOSITO") || operacao.equals("SAQUE") || operacao.equals("TRANSFERENCIA")) {
         operacaoValida = true;
      }
      else {
         operacaoValida = false;
      }

      System.out.println(operacaoValida ? "VALID" : "INVALID");

      scanner.close();
   }
}
