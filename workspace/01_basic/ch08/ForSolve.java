package ch08;

public class ForSolve {
    public static void main(String[] args) {
        // 1부터 100까지 합계
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("1부터 100까지 합계: " + sum);

        // 1부터 100까지 홀수의 합계
        int sum2 = 0;
        for (int i = 1; i <= 100; i += 2) {
            sum2 += i;
        }
        System.out.println("1부터 100까지 홀수 합계: " + sum2);

        // 1부터 100까지 짝수 합계
        int sum3 = 0;
        for (int i = 2; i <= 100; i += 2) {
            sum3 += i;
        }
        System.out.println("1부터 100까지 짝수 합계: " + sum3);
    }
}
