package com.nuist;

public class Dog extends Animal {
    String name="子类狗";
    private String bark;
    public void beginbark(){
        System.out.println("开始狗叫");
    }
    public void eat(){
        System.out.println("狗吃东西");
    }
    public void test(){
        System.out.println(super.name);//访问父类成员变量
        super.play();//调用父类方法
    }


}
