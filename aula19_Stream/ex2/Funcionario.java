package aula19_Stream.ex2;

public class Funcionario {
   String nome;
   String email;
   Double salario;

   public Funcionario(String nome, String email, Double salario) {
      this.nome = nome;
      this.email = email;
      this.salario = salario;
   }

   public String getNome() {
      return nome;
   }

   public String getEmail() {
      return email;
   }

   public Double getSalario() {
      return salario;
   }

   public void setNome(String nome) {
      this.nome = nome;
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public void setSalario(Double salario) {
      this.salario = salario;
   }

   @Override 
   public String toString() {
      StringBuilder sb = new StringBuilder();
      int espaco = 30;
      sb.append("Nome: " + nome);
      sb.append(" ".repeat(20 - ("Nome: " + nome).length()));
      sb.append("Email: " + email);
      sb.append(" ".repeat(espaco - ("Email: " + email).length()));
      sb.append(String.format("Salário: R$%.2f", salario));
      sb.append(" ".repeat(espaco - ("Salário: " + salario).length()));

      return sb.toString();
   }
}
