package ch05;

public class TypeCastingTest {
    public static void main(String[] args) {
        int a = 2100000000;
//        double b = (double) a; // 작은 형에서 큰 형으로 바꾸는 것은 자동으로 바뀐다
        double b = a;
        System.out.println(a + " -> " + b);

        double pi = 3.14;
        int p = (int) pi;

        System.out.println(pi + " -> " + p);
    }
}
