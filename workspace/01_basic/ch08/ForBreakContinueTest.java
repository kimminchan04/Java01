package ch08;

public class ForBreakContinueTest {
    public static void main(String[] args) {
        // continue를 이용한 홀수 합계
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                continue;
            }
            sum += i;
        }

        System.out.println("1부터 100의 홀수 합계: " + sum);

        // 1에서 100까지 합계
        sum = 0;
        int num = 1;
        while (true) {
            if (num > 100) {
                break;
            }
            sum += num++;
        }

        System.out.println("1부터 100까지 합계: " + sum);
    }
}