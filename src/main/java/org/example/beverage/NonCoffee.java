package org.example.beverage;

public class NonCoffee extends Beverage{

    @Override
    public String getInfo() {return "non-coffee" + name + "(" + temperature + ") : " + price + "원";}
}
