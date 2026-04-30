public class Car {
    // 定义属性
    private String name;
    private int price;
    private String color;
    // 无参构造器
    public Car(){}
    // 有参构造器
    public Car(String name,int price,String color){
        this.name=name;
        this.price=price;
        this.color=color;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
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
}
