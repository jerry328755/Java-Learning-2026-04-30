package test2;

public class Phone {
    // 属性
    private String brand;
    private int price;
    private String color;
    // 无参构造器
    public Phone(){}
    // 有参数构造器
    public Phone(String brand, int price, String color) {
        this.brand = brand;
        this.price = price;
        this.color = color;
    }
    // 标准的JavaBean
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    // 
    
    
}
