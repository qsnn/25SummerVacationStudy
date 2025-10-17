package OopHW.demo1;

import java.util.ArrayList;
import java.util.List;

public class Manufacturer {
    private String name;

    private String address;

    private List<Product> products;

    public Manufacturer(String name, String address) {
        this.name = name;
        this.address = address;
        products = new ArrayList<>();
    }

    public void addProduct(Product p){
        products.add(p);
    }

    public void removeProduct(Product p){
        products.remove(p);
    }

    public List<Product> getProducts(){
        return products;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }


}
