package ch07;

/*
    회원 등급에 따른 할인 등급을 적용하는 예제
    A, Gold: 50% discount
    B, Silver: 30% discount
    C, Bronze: 10% discount
    D, General: 0% discount
*/
public class SwitchDiscountTest {
    public static void main(String[] args) {
        int price = 10000;
        char grade = 'C';
        double discountRate = 0;
        double lastPrice = price;

        // if
        if (grade == 'A') {
            discountRate = 50;
        } else if (grade == 'B') {
            discountRate = 30;
        } else if (grade == 'C') {
            discountRate = 10;
        } else {
            discountRate = 0;
        }

        // switch
        switch (grade) {
            case 'A':
                discountRate = 50;
                break;
            case 'B':
                discountRate = 30;
                break;
            case 'C':
                discountRate = 10;
                break;
            case 'D':
                discountRate = 0;
                break;
        }

        lastPrice = price * (1 - discountRate / 100);

        System.out.printf("회원님은 %s등급이므로 정상가 %d원에서 %.1f%% 할인된 금액인 가격이 %.0f원입니다.", grade, price, discountRate, lastPrice);
    }
}