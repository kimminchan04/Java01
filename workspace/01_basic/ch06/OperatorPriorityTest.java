package ch06;

public class OperatorPriorityTest {
    public static void main(String[] args) {
        int result1 = 5 + 3 * 2; // 5 + 6 = 11
        System.out.println("result1 = " + result1); 
        
        // 괄호를 사용해서 우선 순위를 1순위로 높인다
        int result2 = (5 + 3) * 2; // 8 * 2 = 16
        System.out.println("result2 =" + result2);
        
        // 비교 연산자가 논리 연산자보다 먼저 계산된다
        boolean result3 = 10 > 5 && 3 < 1; // true && false = false
        System.out.println("result3 = " + result3);
    }
}
