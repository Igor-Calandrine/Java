package aula13_Heranca_Polimorfismo;

public class aula13p5 {
public static void main(String[] args) {
/*
-Classe abstrata
   A palavra-chave abstract é utilizada quando queremos criar uma estrutura genérica que servirá de base para outras classes, mas que não deve ser utilizada diretamente para criar objetos.
   A ideia principal é definir o que as subclasses devem ter ou fazer, deixando que cada uma implemente seu próprio comportamento quando necessário.

   Exemplo:
   Imagine que estamos desenvolvendo um sistema de funcionários. Todo funcionário possui nome e salário, mas existem diferentes tipos de funcionários, como mensalistas e horistas.
   Podemos criar uma classe abstrata Funcionario para representar as características comuns:

*  public abstract class Funcionario {
*  
*     protected String nome;
*     protected double salario;
*  
*     public Funcionario(String nome, double salario) {
*        this.nome = nome;
*        this.salario = salario;
*     }
*  
*     public void exibirDados() {
*        System.out.println(nome + " - " + salario);
*     }
*  }

   Agora podemos criar subclasses que herdam de Funcionario:

*    public class FuncionarioMensalista extends Funcionario {
*  
*       public FuncionarioMensalista(String nome, double salario) {
*           super(nome, salario);
*       }
*    }

*     public class FuncionarioHorista extends Funcionario {
*     
*        public FuncionarioHorista(String nome, double salario) {
*           super(nome, salario);
*        }
*     }

   Funcionario funciona como uma estrutura-base que reúne características comuns.
   Não podemos instanciar diretamente a classe Funcionario.
   FuncionarioMensalista e FuncionarioHorista herdam seus atributos e métodos.
   Podemos instanciar as subclasses normalmente.

-A classe abstrata permite:
   Evitar instâncias genéricas: impede criar um objeto de um conceito que não faz sentido isoladamente.
   Reaproveitamento de código: concentra atributos, construtores e métodos comuns.
   Organização: estabelece uma estrutura comum para as subclasses.
   Padronização: garante que diferentes classes compartilhem uma mesma estrutura.

-Método abstrato
   Um método abstrato é declarado sem fornecer sua implementação.
   Ele define uma obrigação para as subclasses: elas deverão implementar aquele método, cada uma com seu próprio comportamento.

   ?É como dizer:
   ?"Toda classe que herdar de mim precisa saber calcular seu pagamento, mas eu não vou dizer aqui como isso deve ser feito."

   Exemplo:
   Cada tipo de funcionário possui uma maneira diferente de calcular seu pagamento. 
   Na classe Funcionario, podemos declarar:

*   public abstract class Funcionario {
*
*      protected String nome;
*
*      public Funcionario(String nome) {
*         this.nome = nome;
*      }
*
*      public abstract double calcularPagamento();
*   }

-Observe:
   Utilizamos abstract na declaração do método
   Não existe corpo { } com implementação
   O método possui apenas sua assinatura e termina com ;

   Agora cada subclasse precisa implementar o método:

*   public class FuncionarioMensalista extends Funcionario {
*
*      public FuncionarioMensalista(String nome) {
*         super(nome);
*      }
*
*      @Override
*      public double calcularPagamento() {
*         return 3000.0;
*      }
*   }

*   public class FuncionarioHorista extends Funcionario {
*
*      public FuncionarioHorista(String nome) {
*         super(nome);
*      }
*
*      @Override
*      public double calcularPagamento() {
*         return 25.0 * 160;
*      }
*   }

-Por que utilizar métodos abstratos?
   Imagine que você possui vários tipos de funcionários e todos precisam calcular seus pagamentos.
   Sem métodos abstratos, cada classe poderia ter métodos com nomes diferentes, dificultando a padronização e o uso dessas classes.
   Com métodos abstratos, você estabelece uma regra: todas as subclasses concretas precisam implementar aquele comportamento.

-Regras importantes

-Regra	                     -Explicação
Classe abstrata	            Não pode ser instanciada diretamente.
Método abstrato	            Não possui corpo, apenas declaração.
Classe com método abstrato	   Obrigatoriamente deve ser abstrata.
Subclasse concreta	         Deve implementar todos os métodos abstratos herdados.
Subclasse abstrata	         Pode deixar métodos abstratos para suas próprias subclasses implementarem.
Métodos concretos	            Uma classe abstrata também pode possuir métodos normalmente implementados.





*/ 
}
}
