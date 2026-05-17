package org.example;

import org.example.beverage.*;
import org.example.food.HotDog;
import org.example.food.Sandwich;
import org.example.order.Order;
import org.example.order.Payment;

import java.util.Scanner;

public class CafeApp {
    private Scanner scanner = new Scanner(System.in);
    private Order order;

    public void run(){
        System.out.println("카페 주문 시스템");
        selectCategory();
        scanner.close();
    }

    private void selectCategory(){
        System.out.println("\n 주문하실 카테고리를 선택해주세요");
        System.out.println("a=Coffee  b=Non-Coffee  c=Food  d=Exit");
        System.out.println("선택 : ");
        String input = scanner.nextLine().trim();

        switch (input){
            case "a" : selectCoffee(); break;
            case "b" : selectNonCoffee(); break;
            case "c" : selectFood(); break;
            case "d" :
                System.out.println("이용해 주셔서 감사합니다. 안녕히가세요!");
                break;
            default:
                System.out.println("잘못된 입력입니다. 다시 선택해 주세요.");
                selectCategory();
        }
    }

    private void selectCoffee(){
        System.out.println("\n 커피 메뉴를 선택해 주세요.");
        System.out.println("a = 아메리카노(2000원)   b = 라떼(3000원) ");
        System.out.println("선택 : ");
        String input = scanner.nextLine().trim();

        Beverage beverage = null;
        switch (input){
            case "a" :
                beverage = new Americano();
                break;
            case "b" :
                beverage = new Latte();
                break;
            default:
                System.out.println("잘못된 입력입니다. 다시 선택해 주세요.");
                selectCoffee();
                return;

        }
        selectTemperature(beverage);
    }

    private void selectNonCoffee(){
        System.out.println("\n 논커피 메뉴를 선택해 주세요.");
        System.out.println("a = 초코라떼(4000원)   b = 밀크티(3500원) ");
        System.out.println("선택 : ");
        String input = scanner.nextLine().trim();
        
        Beverage beverage = null;
        switch (input){
            case "a" :
                beverage = new ChocoLatte();
                break;
            case "b" :
                beverage
                        = new MilkTea();
                break;
            default:
                System.out.println("잘못된 입력입니다. 다시 선택해 주세요.");
                selectNonCoffee();
                return;

        }
        selectTemperature(beverage);
    }

    private void selectTemperature(Beverage beverage){
        System.out.println("\n 온도를 선택해 주세요.");
        System.out.println(" a = ICE   b = HOT");
        System.out.println("선택 : ");
        String input = scanner.nextLine().trim();

        switch (input) {
            case "a": beverage.setTemperature("ICE"); break;
            case "b": beverage.setTemperature("HOT"); break;
            default:
                System.out.println("잘못된 입력입니다. 다시 선택해 주세요.");
                selectTemperature(beverage);
                return;
        }

        System.out.println("\n선택하신 메뉴: " + beverage.getInfo());
        order = new Order(beverage.getName() + " " + beverage.getTemperature(), beverage.getPrice());
        processPayment();

    }

    private void selectFood(){
        System.out.println("\n 음식을 선택해 주세요.");
        System.out.println("a = 핫도그(4500원)   b = 샌드위치(4500원) ");
        System.out.println("선택 : ");
        String input = scanner.nextLine().trim();

        switch (input){
            case "a" :
                HotDog hotDog = new HotDog();
                break;
            case "b" :
                Sandwich sandwich = new Sandwich();
                break;
            default:
                System.out.println("잘못된 입력입니다. 다시 선택해 주세요.");
                selectFood();
                return;
        }
    }
    
    private void processPayment(){
        System.out.println("\n" + order);
        Payment payment = new Payment(order.getTotal());
        payment.proces(scanner);
    }
}
