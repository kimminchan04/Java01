package ch08;

// 6이 나올 때까지 주사위를 던진다
public class WhileDiceTest {
    public static void main(String[] args) {
        int num = 0; // 주사위 숫자
        int count = 0;

        while (num != 6) {
            num = (int) (Math.random() * 6) + 1;
            count++;
            System.out.println("count: " + count + ", num: " + num);
        }
    }
}
