package com.nuist;

public class Student3 extends People implements Study {
    public void sleep() {
        System.out.println("学生要睡觉");
    }
    public void study() {
        System.out.println("学生要学习");
    }
}
