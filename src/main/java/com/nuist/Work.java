package com.nuist;

public class Work {
    public static void main(String[] args) {
        //1、创建一个类,定义main方法,在main方法中分别输出8种基本数据类型的值(值随便)
byte b=1;
short s=2;
int i=3;
long l=4;
float f=5;
double d=6;
char c='坤';
boolean flag=false;
System.out.println(b);
System.out.println(s);
System.out.println(i);
System.out.println(l);
System.out.println(f);
System.out.println(d);
System.out.println(c);
System.out.println(flag);
        //2、演示基本数据类型转换(强制转换、隐式转换)
        int a=1;
        double d2=a;
        System.out.println("隐式转换"+d2);
        double d3=1.1;
        int a2=(int)d3;
        System.out.println("强制转换"+a2);
        //3、演示数组的动态初始化和静态初始化、并演示它的特性
        int[] arr1=new int[5];//只指定长度 系统赋值
        int[] arr2={1,2,3,4,5};//直接赋值
        System.out.println(arr1);
        System.out.println(arr2);
        //4、使用2种方式遍历数组并输出到控制台
        for(int i1=0;i1<arr2.length;i1++){
            System.out.println(arr2[i1]);
        }
        for(int n:arr2){
            System.out.println(n);
        }
        //5、创建一个类,定义一些属性,定义一个show方法,在show方法,通过调用show方法显式属性的值
        Student student=new Student();
        student.show();
        //6、演示构造函数重载
        Student student1=new Student();
        student1.show();
        Student student2=new Student("坤",1);
        student2.show();
        //7、创建一个类,定义一些属性,使用构造函数重载进行属性初始化
        Teacher t1=new Teacher();
        t1.show2();
        Teacher t2=new Teacher("坤");
        t2.show2();
        Teacher t3=new Teacher("坤",1);
        t3.show2();
        //8、创建一个类,定义一些属性,在另一个类中使用set/get方法调用属性
            Student2 stu =new Student2();
            stu.setName("蔡");
            stu.setAge(1);
            System.out.println("姓名"+stu.getName());
            System.out.println("年龄"+stu.getAge());
        //9、演示this关键字的用法
        //this.变量 说明是类的成员变量
        //this.show(); 调用本类的成员方法
        //10、创建一个类,定义一个求和的方法,并调用
        Sum ss=new Sum();
        int res= ss.sum(1,2);
        System.out.println("和:"+res);
        //11、演示继承及其特性
        Dog dog=new Dog();
        dog.name="狗蛋";
        System.out.println("名字:"+dog.name);
        dog.play();
        dog.eat();
        dog.beginbark();
        //12、演示方法重载并调用
        Override override=new Override();
        override.get("张三");
        override.get("张三",11);
        override.get("张三",11,"男");
        //13、演示方法重写并调用
        Animal2 animal2=new Animal2();
        animal2.shout();
        Cat cat=new Cat();
        cat.shout();
        //14、演示运行时多态
        Animal an1=new Dog();
        Animal2 an2=new Cat();
        an1.eat();
        an2.eat();
        //15、演示接口和抽象类的区别
        Student3 s3=new Student3();
        s3.sleep();//接口方法
        s3.study();//重写抽象方法
        s3.eat();//抽象类方法
        //抽象类有构造方法,接口没有构造方法
        //抽象类可定义变量和常量 接口只能定义常量
        //抽象类可以使用抽象方法和普通方法 接口类只能用抽象方法
        //17、演示super的用法
        Dog dog1=new Dog();
        dog1.test();
        //18、演示instanceof的用法
        //判断类型
        System.out.println(dog instanceof Dog);
        System.out.println(dog instanceof Animal);
        //19、演示运行时异常和检查异常
        int m=0;
        int n=1;
        int z;
        z = n / m;
        System.out.println(z);//运行时异常
        int m=1;//检查异常
        //20、演示String和StringBuffer StringBuilder的区别
            // String：不可变字符序列，每次拼接都会新建对象，效率低
            //StringBuffer：可变字符序列、线程安全、效率稍低
            //StringBuilder：可变字符序列、线程不安全、效率最高
            // 21、演示String的常用方法15个(带作用)//
         //length() 获取字符串长度
         //charAt()根据下标获取字符
         //indexOf 查字符串第一次出现的索引
         //toUppercase()转大写
         //toLowercase()转小写
         //trim()去首尾半角空格
         //substring()截取
         //equals()判断是否相同
         //equalsIgnorecase()忽略大小写判断是否相同
         //isEmpty()判断是否为空字符串
         //replace()替换
         //split()拆分
         //repeat()重复
         //strip()去所有空白字符
         //startwith()判断是否以指定字符为开头
         //endwith()判断是否以指定字符为结尾
    }

}
