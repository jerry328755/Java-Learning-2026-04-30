import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        // 创建一个数组用来存储三种汽�?
        Car arr[] = new Car[3];
        // 创建汽车对象，数据用键盘录入
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            // 创建汽车的对�?
            Car c = new Car();
            // 录入品牌
            System.out.print("请输入汽车的品牌�?");
            String name = sc.next();
            c.setName(name);
            // 录入价格
            System.out.print("请输入汽车的价格�?");
            int price = sc.nextInt();
            c.setPrice(price);
            // 录入颜色
            System.out.print("请输入汽车的颜色�?");
            String color = sc.next();
            c.setColor(color);
            // 把汽车对象添加到数组�?
            arr[i] = c;
            System.out.println("-------------------------");
        }
        // 遍历数组
        for (int i = 0; i < arr.length; i++) {
            Car car = arr[i];
            System.out.println(car.getName() + " " + car.getPrice() + " " + car.getColor());
        }
    }
}
