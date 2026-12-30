package ch08;

public class WhileTest {
    public static void main(String[] args) {
        int i = 1; // 시작
        int num = 10000; // 마지막
        int sum = 0; // 합계

        /* // 반복문이 없이 만든다
        sum += i;
        System.out.println("i: " + i + ", sum: " + sum); // 1, 1
        i++; // 2

        sum += i;
        System.out.println("i: " + i + ", sum: " + sum); // 2, 3
        i++; // 3

        sum += i;
        System.out.println("i: " + i + ", sum: " + sum); // 3, 6
        i++; // 4

        sum += i;
        System.out.println("i: " + i + ", sum: " + sum); // 4, 10
        i++; // 5

        sum += i;
        System.out.println("i: " + i + ", sum: " + sum); // 5, 15
        i++; // 6  */

        while (i <= num) {
            sum += i;
            System.out.println("i: " + i + ", sum: " + sum);
            i++;
        }

        System.out.println("1부터 " + num + "까지의 합계: " + sum);
    }
}
