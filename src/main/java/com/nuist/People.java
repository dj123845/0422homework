package com.nuist;

abstract class People {
    String name;
    public People() {

    }
    public void eat() {
        System.out.println("人需要吃");
    }
    public abstract void sleep();
}
