package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.
        int menu;
        int num;
        int sum = 0;
        while (true) {
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");
            System.out.print("메뉴 번호 입력: ");
            menu = scanner.nextInt();
            if (menu == 0) {
                break;
            }
            if (menu != 1 && menu != 2 && menu != 3 && menu != 0) {
                System.out.println("잘못된 메뉴 번호입니다.");
                continue;
            }
            System.out.print("수량 입력: ");
            num = scanner.nextInt();
            if (num < 1) {
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }
            sum += switch (menu) {
                case 1 -> 3000 * num;
                case 2 -> 3500 * num;
                case 3 -> 4000 * num;
                case 0 -> 0;
                default -> {
                    yield 0;
                }
            };
        }
        System.out.println("총 주문 금액: " + sum + "원");
        if (sum >= 15000) {
            System.out.println("할인 금액: " + sum / 10 + "원");
        }
        System.out.println("최종 결제 금액: " + (sum * 9) / 10 + "원");
    }
}
