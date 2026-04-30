package test3;

import java.util.Scanner;

public class StudentTest {
    public static void main(String[] args) {
        // 要输入几个学生
        Scanner sc=new Scanner(System.in);
        System.out.print("请输入学生人数：");
        int number=sc.nextInt();
        // 创建动态化数组来进行存储学生对象
        Student arr[]=new Student[number];
        // 创建学生对象并添加到数组当中
        for (int i = 0; i < arr.length; i++) {
            //创建学生对象
            Student s=new Student();
            //输入学生ID
            System.out.print("请输入学生ID:");
            int id=sc.nextInt();
            s.setId(id); 
            //输入学生姓名
            System.out.print("请输入学生姓名:");
            String name=sc.next();
            s.setName(name);
            //输入学生年龄
            System.out.print("请输入学生年龄:");
            int age=sc.nextInt();
            s.setAge(age);

            arr[i]=s;
            System.out.println("---------------------------------");
        }
        // 要求再添加学生对象，并对学号进行唯一性判断
        System.out.print("请输入需要添加的学生人数：");
        int addNumber = sc.nextInt();
        
        // 创建新数组，长度为原数组长度 + 添加人数
        Student newArr[] = new Student[arr.length + addNumber];
        
        // 将原数组元素复制到新数组
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        
        // 添加新学生
        for (int i = 0; i < addNumber; i++) {
            Student s = new Student();
            
            // 输入学生ID，确保唯一性
            int id;
            while (true) {
                System.out.print("请输入学生ID:");
                id = sc.nextInt();
                if (!contains(newArr, id)) {
                    break;
                }
                System.out.println("该学号已存在，请重新输入！");
            }
            s.setId(id);
            
            // 输入学生姓名
            System.out.print("请输入学生姓名:");
            String name = sc.next();
            s.setName(name);
            
            // 输入学生年龄
            System.out.print("请输入学生年龄:");
            int age = sc.nextInt();
            s.setAge(age);
            
            newArr[arr.length + i] = s;
            System.out.println("---------------------------------");
        }
        
        // 更新数组引用
        arr = newArr;
        
        // 输出所有学生信息
        System.out.println("所有学生信息：");
        for (int i = 0; i < arr.length; i++) {
            Student st = arr[i];
            System.out.println("ID: " + st.getId() + ", 姓名: " + st.getName() + ", 年龄: " + st.getAge());
        }

    }
    // 编写一个方法，用来判断学号id是否唯一
    public static boolean contains(Student arr[],int id){
        for (int i = 0; i < arr.length; i++) {
            // 依次获取数组中的每一个学生对象
            Student st=arr[i];
            // 如果当前位置为空，跳过
            if (st == null) {
                continue;
            }
            //  获取数组中的学生对象id
            int sid=st.getId();
            // 比较
            if(sid==id){
                return true;
            }
        }
        // 当循环结束后，还没找到一样的，那就表明数组中要查找的id是不存在的
        return false;
    }
}
