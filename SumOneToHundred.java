/**
 * 1부터 100까지의 합계를 구하는 예제
 *
 * 실행 환경
 * - JDK 8 이상 (작성/검증: JDK 21)
 * - 컴파일 : javac -encoding UTF-8 SumOneToHundred.java
 * - 실행   : java SumOneToHundred
 *
 * 두 가지 방법으로 계산하고 결과를 비교한다.
 * 1) 반복문 : i를 1씩 늘리며 누적 → 시간 복잡도 O(n)
 * 2) 공식   : 가우스 합 공식 n(n+1)/2 → 시간 복잡도 O(1)
 */
public class SumOneToHundred {

    public static void main(String[] args) {
        final int n = 100;   // 합계를 구할 마지막 수

        // 1) 반복문으로 누적 합계 계산
        int loopSum = 0;
        for (int i = 1; i <= n; i++) {
            loopSum += i;    // loopSum = loopSum + i
        }

        // 2) 공식으로 계산 : 곱셈을 먼저 하므로 n이 크면 int 오버플로에 주의 (n=100은 안전)
        int formulaSum = n * (n + 1) / 2;

        System.out.println("반복문으로 구한 1~" + n + " 합계 : " + loopSum);
        System.out.println("공식으로 구한 1~" + n + " 합계 : " + formulaSum);
        System.out.println("두 결과 일치 여부 : " + (loopSum == formulaSum));
    }
}
