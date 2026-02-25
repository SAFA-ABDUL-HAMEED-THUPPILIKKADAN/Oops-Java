class Product {
    int pcode;
    String pname;
    int price;

    Product(int code, String name, int price) {
        this.pcode = code;
        this.pname = name;
        this.price = price;
    }

    public static void main(StringFunctions[] args) {

        Product P1 = new Product(1, "Safa", 1000);
        Product P2 = new Product(2, "Sara", 2000);
        Product P3 = new Product(3, "Sana", 3000);

        if (P1.price <= P2.price && P1.price <= P3.price) {
            System.out.println("P1 has the lowest cost");
        } 
        else if (P2.price <= P1.price && P2.price <= P3.price) {
            System.out.println("P2 has the lowest cost");
        } 
        else {
            System.out.println("P3 has the lowest cost");
        }
    }
}
