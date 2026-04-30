package test2;

public class PhoneTest {
    public static void main(String[] args) {
        //创建动态初始化数组
        Phone arr[]=new Phone[3];
        // 创建手机的对象
        Phone p1=new Phone("小米", 1688, "白色");
        Phone p2=new Phone("vivo", 2688, "黑色");
        Phone p3=new Phone("oppo", 3688, "红色");
        // 手机对象添加到数组中
        arr[0]=p1;
        arr[1]=p2;
        arr[2]=p3;
        // 获取三部手机的平均价格
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            Phone p=arr[i];
            sum=sum+p.getPrice();
        }
        // 求平均值
        double average=1.0*sum/arr.length;
        System.out.println(average);
    }
}
