package ch08;

// 첫 달 1월 매달 2배
// 몇 달이 지나야 1억을 넘기나요?
public class WhileSalaryTest {
    public static void main(String[] args) {
        int month = 1;
        int salary = 1;

        while (salary <= 1_0000_0000) {
            salary *= 2;
            month++;
        }

        System.out.println(month + "달의 급여: " + salary);
    }
}