package org.example.order;

import java.util.Scanner;

public class Payment {
    private int total;

    public Payment(int total) {this.total = total;}

    public void proces(Scanner scanner){
        System.out.println("결제 금액 : " + total + "원");
        System.out.println("투입 금액을 입력해주세요 : ");
        int amount = Integer.parseInt(scanner.nextLine());

        if(amount < total){
            System.out.println("금액이 부족합니다. 다시 작성해주세요");
            proces(scanner);
        }else {
            System.out.println("거스름돈 : " + (amount-total) + "원");
            System.out.println("감사합니다. 안녕히가세요 :) ");
        }
    }
}