package hw01;

import java.util.Scanner;

// [문제 3] 피라미드 별 찍기
public class StarPyramidSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.
        int answer = (int) (Math.random() * 50) + 1; // 1 <= num <= 50
        int count = 0;
        int num;
        while (true) {
            System.out.print("1~50 사이 숫자 입력: ");
            num = scanner.nextInt();
            if (num < 0 || num > 50) {
                System.out.println("1부터 50 사이의 숫자를 입력해 주세요.");
                continue;
            }
            if (answer < num) {
                System.out.println("DOWN");
                count++;
            } else if (answer > num) {
                System.out.println("UP");
                count++;
            } else {
                System.out.printf("정답입니다! %d번 만에 맞혔습니다.", count);
                break;
            }
        }
    }
}