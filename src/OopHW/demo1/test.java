package OopHW.demo1;

import java.util.Date;

public class test {
    public static void main(String[] args) {
        //创建工厂
        Manufacturer coco = new Manufacturer("Coco", "America");

        //创建商品
        FoodProduct cola = new FoodProduct(
                "001", "可乐", 3.5,
                new Date(2025,3,6), "九个月",
                new Date(2025,12,6));
        cola.setManufacturer(coco);
        coco.addProduct(cola);

        //打印信息
        System.out.println("商品名称：" + cola.getDescription());
        System.out.println("工厂名称：" + cola.getManufacturer().getName());
        System.out.println(cola.isExpired() ? "未过期" : "已过期");
    }
}
