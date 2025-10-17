package OopHW.demo1;

import java.util.Date;

public class Product {
    private final String code;

    private final String description;

    private final double price;

    private final Date productionDate;

    private final String shelfLife;

    private Manufacturer manufacturer;

    public Product(String code, String description, double price, Date productionDate, String shelfLife) {
        this.code = code;
        this.description = description;
        this.price = price;
        this.productionDate = productionDate;
        this.shelfLife = shelfLife;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public Date getProductionDate() {
        return productionDate;
    }

    public String getShelfLife() {
        return shelfLife;
    }

    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(Manufacturer manufacturer) {
        this.manufacturer = manufacturer;
    }

    @Override
    public boolean equals(Object obj) {
        if(!(obj instanceof Product)){
            return false;
        }
        Product o = (Product) obj;
        return code.equals(o.getCode());
    }
}
