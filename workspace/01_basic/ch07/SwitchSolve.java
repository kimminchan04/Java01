package ch07;

public class SwitchSolve {
    public static void main(String[] args) {
        String result = "";
        // ADMIN일 경우 "관리자 권한" 출력한다
        // USER일 경우 "일반 사용자" 출력한다
        // 둘 다 아니면 "권한이 없다"을 출력한다
        String role = "ADMIN"; // "ADMIN" or "USER"
        switch (role) {
            case "ADMIN":
                result += "관리자 권한, ";
                break;
            case "USER":
                result += "일반 사용자, ";
                break;
            default:
                result += "권한이 없습니다, ";
                break;
        }

        // Switch Expression으로 구현한다
        result += switch (role) {
            case "ADMIN" -> "관리자 권한, ";
            case "USSER" -> "일반 사용자, ";
            default -> "권한이 없습니다, ";
        };

        // SUN, SAT일 경우 "주말" 출력한다
        // MON, TUE, WED, THR, FRI는 "평일" 출력한다
        // 나머지는 "알 수 없다"를 출력한다
        String day = "SUN"; // SUN, MON, TUE, WED, THR, FRI, SAT
        switch (day) {
            case "SUN":
                result += "주말, ";
                break;
            case "SAT":
                result += "주말, ";
                break;
            case "MON":
                result += "평일, ";
                break;
            case "TUE":
                result += "평일, ";
                break;
            case "WED":
                result += "평일, ";
                break;
            case "THR":
                result += "평일, ";
                break;
            case "FRI":
                result += "평일, ";
                break;
            default:
                result += "알 수 없다, ";
                break;
        }

        // switch expression
        result += switch (day) {
            case "SUN", "SAT" -> "주말, ";
            case "MON", "TUE", "WED", "THR", "FRI" -> "평일, ";
            default -> "알 수 없다, ";
        };

        // 1이면 "하나"
        // 2이면 "둘"
        // 나머지는 "기타" 출력한다
        int number = 2; // 1 또는 2
        switch (number) {
            case 1:
                result += "하나";
                break;
            case 2:
                result += "둘";
                break;
            default:
                result += "기타";
                break;
        }

        // switch expression
        result = switch (number) {
            case 1 -> "하나";
            case 2 -> "둘";
            default -> "기타";
        };

        System.out.println(result);
    }
}
