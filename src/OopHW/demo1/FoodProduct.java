package OopHW.demo1;

import java.util.Date;

public class FoodProduct extends Product{
    private Date expirationDate;

    public FoodProduct(String code, String description, double price, Date productionDate, String shelfLife, Date expirationDate) {
        super(code, description, price, productionDate, shelfLife);
        this.expirationDate = expirationDate;
    }


    public boolean isExpired(){
        return new Date().before(expirationDate);
    }
}
