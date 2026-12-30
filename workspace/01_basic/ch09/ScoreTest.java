package ch09;

// 국어, 수학, 영어 점수의 총점과 평균을 구하세요.
public class ScoreTest {
    public static void main(String[] args) {
        // haru
        int haruKor = 100;
        int haruEng = 90;
        int haruMath = 85;

        // namu
        int namuKor = 90;
        int namuEng = 80;
        int namuMath = 75;

//        int[] arr = new int[]{1, 2, 3};
//        int[] arr2 = {1, 2, 3};

        // 각 학생의 총점과 평균을 출력한다
        int haruSum = haruKor + haruEng + haruMath;
        double haruAvg = haruSum / 3.0;
        haruAvg = Math.round(haruAvg * 10) / 10.0;
        System.out.println("하루의 총점: " + haruSum);
        System.out.println("하루의 평균: " + haruAvg);

        int namuSum = namuKor + namuEng + namuMath;
        double namuAvg = namuSum / 3.0;
        System.out.println("나무의 총점: " + namuSum);
        System.out.println("나무의 평균: " + namuAvg);

        // 반 총점과 평균을 출력한다
        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum / (3 * 2.0);
        System.out.println("전체 총점: " + totalSum);
        System.out.println("전체 평균: " + totalAvg);
    }
}
