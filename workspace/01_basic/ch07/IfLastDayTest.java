package ch07;

public class IfLastDayTest {
    public static void main(String[] args) {
        int month = 4;

        // v01
        if (month == 1) {
            System.out.println(month + "월의 마지막 날은 31일입니다");
        } else if (month == 2) {
            System.out.println(month + "월의 마지막 날은 28일입니다");
        } else if (month == 3) {
            System.out.println(month + "월의 마지막 날은 31일입니다");
        } else if (month == 4) {
            System.out.println(month + "월의 마지막 날은 30일입니다");
        } else if (month == 5) {
            System.out.println(month + "월의 마지막 날은 31일입니다");
        } else if (month == 6) {
            System.out.println(month + "월의 마지막 날은 30일입니다");
        } else if (month == 7) {
            System.out.println(month + "월의 마지막 날은 31일입니다");
        } else if (month == 8) {
            System.out.println(month + "월의 마지막 날은 31일입니다");
        } else if (month == 9) {
            System.out.println(month + "월의 마지막 날은 30일입니다");
        } else if (month == 10) {
            System.out.println(month + "월의 마지막 날은 31일입니다");
        } else if (month == 11) {
            System.out.println(month + "월의 마지막 날은 30일입니다");
        } else if (month == 12) {
            System.out.println(month + "월의 마지막 날은 31일입니다");
        }

        // v02 Refactoring
        if (month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 ||month == 12) {
            System.out.println(month + "월의 마지막 날은 31일입니다");
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            System.out.println(month + "월의 마지막 날은 30일입니다");
        } else if (month == 2) {
            System.out.println(month + "월의 마지막 날은 28일입니다");
        }

        // v03 Refactoring
        if (month == 2) {
            System.out.println(month + "월의 마지막 날은 28일입니다");
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            System.out.println(month + "월의 마지막 날은 30일입니다");
        } else {
            System.out.println(month + "월의 마지막 날은 31일입니다");
        }
    }
}
