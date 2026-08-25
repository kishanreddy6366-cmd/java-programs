package Day3;

public class Product {
        int id; String name; double price;
        Product(int id, String name, double price) {
            this.id=id; this.name=name; this.price=price;
        }
        public static void main(String[] args) {
            Product p=new Product(101,"laptop",55000);
            System.out.println(p.id+" "+p.name+" "+p.price );

    }
}
