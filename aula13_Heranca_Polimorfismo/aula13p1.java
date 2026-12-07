package aula13_Heranca_Polimorfismo;

public class aula13p1 {
public static void main(String[] args) {
   
/*
-Herança
   Herança permite que uma classe aproveite atributos e métodos de outra classe. Abaixo temos a classe Pai ou também conhecida como Super

-protected
      Permite que os membros da classe sejam acessados pela própria classe, por suas subclasses e por outras classes do mesmo pacote.

*   public class Account {
*      protected String number;
*      protected Double balance;
*
*      public void deposit(Double amount) {
*         balance += amount;
*      }
*   }

   Podemos criar uma conta empresarial, no caso seria a classe Filha, a qual irá herdar métodos ou propriedades da classe Pai:
   A palavra-chave utilizada para herança é: extends
   ?BusinessAccount é uma Account

-super
   Chama o construtor da superclasse, facilitando e evitando o código

*   class BusinessAccount extends Account {
*     private Double loanLimit;

*     public BusinessAccount(String number, Double balance, Double loanLimit) {
*        this.loanLimit = loanLimit;
*        super(number, balance);
*     }
*   }  

-Resumo de Modificadores:

   - private
      Permite o acesso somente dentro da própria classe. Para acessar seus membros externamente, normalmente utilizamos getters e setters.
   - protected
      Permite o acesso dentro da própria classe, pelas classes do mesmo pacote e pelas subclasses, mesmo que estejam em pacotes diferentes.
   - public
      Permite o acesso de qualquer classe, independentemente do pacote em que esteja.
   - default (sem modificador)
      Permite o acesso somente às classes que pertencem ao mesmo pacote (package).


-Modificador	   Mesma classe	   Mesmo pacote	   Subclasse (outro pacote)	   Qualquer classe
   private	      Sim	            Não	            Não	                        Não
   default	      Sim	            Sim	            Não	                        Não
   protected	   Sim	            Sim	            Sim	                        Não
   public	      Sim	            Sim	            Sim	                        Sim





*/ 





}   
}
