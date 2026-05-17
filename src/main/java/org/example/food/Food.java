package org.example.food;

public class Food {
    protected String name;
    protected int price;

    public String getName() {return name;}
    public int getPrice() {return price;}

    public String getInfo() {return "food" + name + " : " + price + "원";}
}
