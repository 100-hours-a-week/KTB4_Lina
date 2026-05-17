package org.example.beverage;

public class Coffee extends Beverage{

    @Override
    public String getInfo() {return "coffee" + name + "(" + temperature + ") : " + price + "원";}
}
