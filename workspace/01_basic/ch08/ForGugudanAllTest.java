package ch08;

// 2단부터 9단까지 구구단을 출력한다
public class ForGugudanAllTest {
    public static void main(String[] args) {
        for (int i = 1; i <= 9; i++) {
            for (int j = 2; j <= 9; j++) {
                System.out.printf("%d x %d = %d\t", j, i, i * j);
            }
            System.out.println();
        }
    }
}
