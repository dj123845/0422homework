package com.nuist;

public class Override {
    private String name;
    private int age;
    private String gender;
    public void get(String name){
        System.out.println("姓名"+name);;
    }
    public void get(String name, int age){
        System.out.println("姓名"+name+"年龄"+age);
    }
    public void get(String name, int age, String gender){
        System.out.println("姓名"+name+"年龄"+age+"性别"+gender);
    }
}
