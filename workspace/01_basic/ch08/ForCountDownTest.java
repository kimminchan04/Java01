package ch08;

// 10부터 1까지 Count Down을 수행한다
public class ForCountDownTest {
    public static void main(String[] args) throws InterruptedException {
        for (int i = 10; i >= 1; i--) {
            System.out.println("Count Down: " + i);
            Thread.sleep(1000);
        }
    }
}
