package aula19_Stream.ex1;

public class Product {
   private String name;
   private double price;
   private int quantity;

   public Product(String name, double price, int quantity) {
      this.name = name;
      this.price = price;
      this.quantity = quantity;
   }

   public String getName() {
      return name;
   }

   public double getPrice() {
      return price;
   }

   public int getQuantity() {
      return quantity;
   }

   public void setName(String name) {
      this.name = name;
   }

   public void setPrice(double price) {
      this.price = price;
   }

   public void setQuantity(int quantity) {
      this.quantity = quantity;
   }

   @Override 
   public String toString() {
      StringBuilder sb = new StringBuilder();
      int space = 20;

      sb.append("Name: " + name);
      sb.append(" ".repeat(space - ("Name: " + name).length()));
      sb.append("Price: " + price);
      sb.append(" ".repeat(space - ("Price: " + price).length()));
      sb.append("Quantity: " + quantity);

      return sb.toString();
   }
}
