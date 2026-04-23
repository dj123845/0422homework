package com.nuist;

public class Teacher {
    String name;
    int age;
   public Teacher(){
        this.name="无";
        this.age=0;
    }
    public Teacher(String name){
       this.name=name;
       this.age=0;
    }
    public Teacher(String name,int age){
       this.name=name;
       this.age=age;
    }
    public void show2(){
       System.out.println("姓名"+name+"年龄"+age);
    }
}

