public class Product_HW19 {
    private String name;
    private int code;
    private double price;

    // 1. getters and setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    //2. constructor

    public Product_HW19(String name, int code, double price) {
        this.name = name;
        this.code = code;
        this.price = price;
    }

    //3. to string

    @Override
    public String toString() {
        return "Product_HW19{" +
                "name='" + name + '\'' +
                ", code=" + code +
                ", price=" + price +
                '}';
    }
}

/*
HW19
ArrayList<Product>
Product
--------
name (String)
code (int)
price(double)

input ->
add number products use sreams
and
add to list

printLists
 */