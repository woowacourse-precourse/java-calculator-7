package calculator;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("덧셈할 숫자들을 입력해주세요 (숫자 사이에는 공백 없이 입력): ");
        String arr = sc.next();
        sc.close();

        int m = arr.length();
        int sum = 0;
        for (int i = 0; i < m; i++) {
            char c = arr.charAt(i);
            if (c >= '0' && c <= '9') { // 문자가 숫자인 경우
                sum += c - '0'; // 문자를 숫자로 변환하여 더함
            }
        }
        System.out.println("결과: " + sum); // 결과 출력
    }
}
