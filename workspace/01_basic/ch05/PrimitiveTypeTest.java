package ch05;

public class PrimitiveTypeTest {
    public static void main(String[] args) { // main method, Java Program의 시작점
        int age; // 변수 선언한다
        age = 25; // 변수에 값을 할당한다
        System.out.println(age); // console에 지정한 값을 출력하고 줄을 바꾼다
        age = 30; // 변수에 값을 다시 할당한다
        System.out.println(age); // console에 지정한 값을 출력하고 줄을 바꾼다

        int score = 100; // 변수를 선언하면서 할당한다
        System.out.println(score);

        byte b = 127;
        System.out.println(b);

        short s = 10000;
        System.out.println(s);

        int num = 1000000000;
        System.out.println(num);

        long bigNum = 10000000000L;
        System.out.println(bigNum);

        float pi = 3.14F;

        double pi2 = 3.1415926535;
        System.out.println(pi2);

        // 반지름이 5인 원의 넓이를 계산해서 출력한다
        int half = 5;
        System.out.println(pi * half * half);

        // 반지름이 4인 원의 넓이를 계산해서 출력한다
        half = 4;

        float shortPi = 3.14F;
        System.out.println(shortPi);

        boolean isGood = true;
        System.out.println(isGood);

        boolean isMan = false;
        System.out.println(isMan);

        char grade = 'A';
        System.out.println(grade);

        // 문자열
        System.out.println("25π: " + 25 * pi);

        String firstName = "Kim";
        String secondName = "Roberto";
        System.out.println(firstName);
        System.out.println(secondName);
        System.out.println(firstName + " " + secondName);

        // Java에서는 const가 없다
        final double PI = 3.1415926535; // 상수는 다시 할당하는 것이 불가능하다

        System.out.println(PI * 5 * 5);
        System.out.println(PI * 4 * 4);


    }
}
