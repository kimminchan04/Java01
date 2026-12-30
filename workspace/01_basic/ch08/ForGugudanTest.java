package ch08;

// 입력을 받은 숫자로 구구단을 출력한다
public class ForGugudanTest {
    public static void main(String[] args) {
        int dan = Integer.parseInt(args[0]);
        for (int i = 1; i <= 9; i++) {
            System.out.printf("%d x %d = %d%n", dan, i, dan * i);
        }
    }
}
