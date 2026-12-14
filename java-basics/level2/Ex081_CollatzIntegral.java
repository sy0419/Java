// 우박수열 정적분
// 콜라츠 추측이란 로타르 콜라츠(Lothar Collatz)가 1937년에 제기한 추측으로
// 모든 자연수 k에 대해 다음 작업을 반복하면 항상 1로 만들 수 있다는 추측입니다.
// 1-1. 입력된 수가 짝수라면 2로 나눕니다.
// 1-2. 입력된 수가 홀수라면 3을 곱하고 1을 더합니다.
// 2. 결과로 나온 수에 같은 작업을 1이 될 때까지 반복합니다.
// 예를 들어 주어진 수가 5라면 아래와 같은 과정을 거쳐 1이 됩니다.
// 5 → 16 → 8 → 4 → 2 → 1
// 이렇게 만들어진 우박수열을 그래프로 표현하면,
// x축에는 우박수열의 각 항이 만들어진 순서를,
// y축에는 해당 순서에서의 우박수열 값을 나타낼 수 있습니다.
// 우박수열의 각 항을 점으로 나타내고, 이 점들을 직선으로 연결한 그래프를 생각해 봅시다.
// 이때 그래프와 x축 사이의 넓이를 구할 수 있습니다.
// 정수 k와 정수 배열 ranges가 주어집니다.
// k로 시작하는 우박수열을 만들었을 때,
// 각 구간에 대한 정적분의 값을 배열에 담아 return 하도록
// solution 함수를 완성해주세요.

// 제한사항
// - 2 ≤ k ≤ 10,000
// - 1 ≤ ranges의 길이 ≤ 10,000
// - ranges의 각 원소는 [a, b] 형태의 정수 배열입니다.
// - 0 ≤ a < 200
// - -200 < b ≤ 0
// - ranges의 각 원소에 대해 시작점과 끝점이 유효하지 않으면 -1을 반환합니다.
// - 정답의 절대 또는 상대 오차는 10^-2 이하이면 정답으로 인정됩니다.

// 입출력 예시
// k                  ranges                            result
// 5    [[0, 0], [0, -1], [2, -3], [3, -3]]     [33.0, 31.5, 0.0, -1.0]
// 3         [[0, 0], [1, -2], [3, -3]]            [47.0, 36.0, 12.0]

// 입출력 예 설명
// 예제 1
// k가 5일 때 우박수열은 다음과 같습니다.
// 5 → 16 → 8 → 4 → 2 → 1
// 우박수열의 마지막 항에 해당하는 x좌표는 5입니다.
// ranges의 각 원소에 대해 정적분을 계산하면 다음과 같습니다.
// - [0, 0] : x좌표 0부터 5까지의 넓이 → 33.0
// - [0, -1] : x좌표 0부터 4까지의 넓이 → 31.5
// - [2, -3] : x좌표 2부터 2까지의 넓이 → 0.0
// - [3, -3] : 시작점이 끝점보다 크므로 → -1.0
// 따라서 [33.0, 31.5, 0.0, -1.0]을 반환합니다.
// 예제 2
// k가 3일 때 우박수열은 다음과 같습니다.
// 3 → 10 → 5 → 16 → 8 → 4 → 2 → 1
// 우박수열의 마지막 항에 해당하는 x좌표는 7입니다.
// ranges의 각 원소에 대해 정적분을 계산하면 다음과 같습니다.
// - [0, 0] : x좌표 0부터 7까지의 넓이 → 47.0
// - [1, -2] : x좌표 1부터 5까지의 넓이 → 36.0
// - [3, -3] : x좌표 3부터 4까지의 넓이 → 12.0
// 따라서 [47.0, 36.0, 12.0]을 반환합니다.

// English Translation
// Collatz Integral
// The Collatz conjecture was proposed by Lothar Collatz in 1937.
// It states that the following process will eventually reach 1
// for every positive integer k.
// 1-1. If the given number is even, divide it by 2.
// 1-2. If the given number is odd, multiply it by 3 and add 1.
// 2. Repeat the same process with the resulting number until it reaches 1.
// For example, if the given number is 5, the sequence is:
// 5 → 16 → 8 → 4 → 2 → 1
// The Collatz sequence can be represented as a graph.
// The x-coordinate represents the order in which each number appears,
// and the y-coordinate represents the value of the sequence at that position.
// Each number in the sequence is represented as a point,
// and these points are connected by straight lines.
// We want to calculate the area between this graph and the x-axis.
// You are given an integer k and an integer array ranges.
// Create a Collatz sequence starting from k,
// and complete the solution function to return an array
// containing the definite integral values for each given interval.

// Constraints
// - 2 ≤ k ≤ 10,000
// - 1 ≤ ranges.length ≤ 10,000
// - Each element of ranges is an integer array in the form [a, b].
// - 0 ≤ a < 200
// - -200 < b ≤ 0
// - If the start and end points of an interval are invalid, return -1.
// - An absolute or relative error of 10^-2 or less is accepted.

// Input/Output Example
// k                  ranges                            result
// 5    [[0, 0], [0, -1], [2, -3], [3, -3]]     [33.0, 31.5, 0.0, -1.0]
// 3         [[0, 0], [1, -2], [3, -3]]            [47.0, 36.0, 12.0]

// Example Explanation
// Example 1
// When k is 5, the Collatz sequence is:
// 5 → 16 → 8 → 4 → 2 → 1
// The x-coordinate of the last element is 5.
// Calculate the definite integral for each element in ranges:
// - [0, 0] : Area from x = 0 to x = 5 → 33.0
// - [0, -1] : Area from x = 0 to x = 4 → 31.5
// - [2, -3] : Area from x = 2 to x = 2 → 0.0
// - [3, -3] : The start point is greater than the end point → -1.0
// Therefore, return [33.0, 31.5, 0.0, -1.0].
// Example 2
// When k is 3, the Collatz sequence is:
// 3 → 10 → 5 → 16 → 8 → 4 → 2 → 1
// The x-coordinate of the last element is 7.
// Calculate the definite integral for each element in ranges:
// - [0, 0] : Area from x = 0 to x = 7 → 47.0
// - [1, -2] : Area from x = 1 to x = 5 → 36.0
// - [3, -3] : Area from x = 3 to x = 4 → 12.0
// Therefore, return [47.0, 36.0, 12.0].

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Ex081_CollatzIntegral {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(solution(5, new int[][] {{0, 0}, {0, -1}, {2, -3}, {3, -3}})));
        System.out.println(Arrays.toString(solution(3, new int[][] {{0, 0}, {1, -2}, {3, -3}})));
    }

    public static double[] solution(int k, int[][] ranges) {
        double[] result = new double[ranges.length];

        // 우박수열의 숫자를 저장할 리스트 생성 # Create a list to store the Collatz sequence
        List<Integer> sequence = new ArrayList<>();
        sequence.add(k);

        // 우박수열의 마지막 x좌표를 저장할 변수 # Store the last x-coordinate of the sequence
        int n = 0;

        // 현재 숫자가 1이 될 때까지 우박수열 생성 # Generate the Collatz sequence until the number reaches 1
        while (k != 1) {
            n++;

            // 짝수이면 2로 나누기 # Divide by 2 if the number is even
            if (k % 2 == 0) {
                k = k / 2;
            } else {
                // 홀수이면 3을 곱하고 1을 더하기 # Multiply by 3 and add 1 if the number is odd
                k = k * 3 + 1;
            }

            // 계산한 다음 숫자를 리스트에 추가 # Add the next number to the list
            sequence.add(k);
        }

        // 주어진 각 구간의 정적분 계산 # Calculate the definite integral for each given range
        for (int i = 0; i < ranges.length; i++) {
            // 실제 적분 구간의 시작점과 끝점 계산 # Calculate the actual start and end points
            int start = ranges[i][0];
            int end = n + ranges[i][1];

            // 시작점이 끝점보다 크면 유효하지 않은 구간 # Check whether the interval is invalid
            if (start > end) {
                result[i] = -1.0;
            } else {
                // 현재 구간의 넓이를 누적할 변수 # Initialize the accumulated area for the current range
                double sum = 0;

                // 시작점부터 끝점 직전까지 반복 # Iterate from the start point to the point before the end
                for (int j = start; j < end; j++) {
                    // 인접한 두 점으로 사다리꼴의 넓이를 계산하여 누적 # Calculate and accumulate the trapezoid area between adjacent points
                    sum += (sequence.get(j) + sequence.get(j + 1)) / 2.0;
                }

                // 현재 구간의 정적분 결과 저장 # Store the integral result for the current range
                result[i] = sum;
            }
        }

        return result;
    }
}