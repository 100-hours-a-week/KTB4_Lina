package org.example.order;

public class Order {
    private String itemName;
    private int itemPrice;

    public Order(String itemName, int itemPrice){
        this.itemName = itemName;
        this.itemPrice = itemPrice;
    }

    public int getTotal(){return itemPrice;}

    @Override
    public String toString() {return "주문하시는 메뉴는 " + itemName + " : " + itemPrice + "원"; }
}