package org.example.beverage;

public abstract class Beverage {
    protected String name;
    protected int price;
    protected String temperature;

    public String getName() {return name;}
    public int getPrice() {return price;}
    public String getTemperature() {return temperature;}

    public void setTemperature(String temperature) {this.temperature = temperature;}

    public abstract String getInfo();
}