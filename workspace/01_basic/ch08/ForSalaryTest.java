package ch08;

// 첫 달 1월 매달 2배
// 3년이 되는 달에 얼마를 받나요?
public class ForSalaryTest {
    public static void main(String[] args) {
        long salary = 1;

        for (int month = 1; month <= 36; month++) {
            System.out.println(month + " month Salary: " + salary);
            salary *= 2;
        }

        System.out.println("3년 첫 달의 급여: " + salary);
    }
}
