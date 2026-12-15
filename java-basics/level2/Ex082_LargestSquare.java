// 가장 큰 정사각형 찾기
// 1와 0로 채워진 표(board)가 있습니다.
// 표 1칸은 1 x 1 의 정사각형으로 이루어져 있습니다.
// 표에서 1로 이루어진 가장 큰 정사각형을 찾아 넓이를 return 하는 solution 함수를 완성해 주세요.
// (단, 정사각형이란 축에 평행한 정사각형을 말합니다.)
// 예를 들어
// |  1  |  2  |  3  |  4  |
// | :-: | :-: | :-: | :-: |
// |  0  |  1  |  1  |  1  |
// |  1  |  1  |  1  |  1  |
// |  1  |  1  |  1  |  1  |
// |  0  |  0  |  1  |  0  |
// 가 있다면 가장 큰 정사각형은
// |  1  |  2  |  3  |  4  |
// | :-: | :-: | :-: | :-: |
// |  0  | `1` | `1` | `1` |
// |  1  | `1` | `1` | `1` |
// |  1  | `1` | `1` | `1` |
// |  0  |  0  |  1  |  0  |
// 가 되며 넓이는 9가 되므로 9를 반환해 주면 됩니다.

// 제한사항
// - 표(board)는 2차원 배열로 주어집니다.
// - 표(board)의 행(row)의 크기 : 1,000 이하의 자연수
// - 표(board)의 열(column)의 크기 : 1,000 이하의 자연수
// - 표(board)의 값은 1또는 0으로만 이루어져 있습니다.

// 입출력 예
//                   board                        answer
// [[0,1,1,1],[1,1,1,1],[1,1,1,1],[0,0,1,0]]         9
//          [[0,0,1,1],[1,1,1,1]]                    4

// 입출력 예 설명
// 입출력 예 #1
// 위의 예시와 같습니다.
// 입출력 예 #2
// | 0 | 0 | `1` | `1` |
// | 1 | 1 | `1` | `1` |
// 로 가장 큰 정사각형의 넓이는 4가 되므로 4를 return합니다.

// English Translation

// Find the Largest Square
// There is a board filled with 1s and 0s.
// Each cell of the board is a 1 x 1 square.
// Complete the solution function to find the largest square consisting only of 1s
// and return its area.
// (A square must be parallel to the axes.)
// For example, given the board below:
// |  1  |  2  |  3  |  4  |
// | :-: | :-: | :-: | :-: |
// |  0  |  1  |  1  |  1  |
// |  1  |  1  |  1  |  1  |
// |  1  |  1  |  1  |  1  |
// |  0  |  0  |  1  |  0 |
// The largest square is:
// |  1  |  2  |  3  |  4  |
// | :-: | :-: | :-: | :-: |
// |  0  | `1` | `1` | `1` |
// |  1  | `1` | `1` | `1` |
// |  1  | `1` | `1` | `1` |
// |  0  |  0  |  1  |  0 |
// Its area is 9, so the function should return 9.

// Constraints
// - The board is given as a 2-dimensional array.
// - The number of rows in board: A natural number less than or equal to 1,000.
// - The number of columns in board: A natural number less than or equal to 1,000.
// - The values in board consist only of 1s and 0s.

// Examples
//                   board                        answer
// [[0,1,1,1],[1,1,1,1],[1,1,1,1],[0,0,1,0]]         9
//          [[0,0,1,1],[1,1,1,1]]                    4

// Example Explanations
// Example #1
// It is the same as the example above.
// Example #2
// The largest square consists of the following cells:
// | 0 | 0 | `1` | `1` |
// | 1 | 1 | `1` | `1` |
// The area of the largest square is 4, so the function returns 4.

public class Ex082_LargestSquare {
    public static void main(String[] args) {
        System.out.println(solution(new int[][] {{0, 1, 1, 1}, {1, 1, 1, 1},
                                                 {1, 1, 1, 1}, {0, 0, 1, 0}}));

        System.out.println(solution(new int[][] {{0, 0, 1, 1}, {1, 1, 1, 1}}));
    }

    public static int solution(int[][] board) {
        int result = 0;
        int[][] dp = new int[board.length][board[0].length];

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 0) {
                    // 현재 위치가 0이면 정사각형을 만들 수 없음 # Cannot form a square if the current cell is 0
                    dp[i][j] = 0;
                } else if (i == 0 || j == 0) {
                    // 첫 번째 행 또는 열은 정사각형의 한 변 길이를 1로 설정 # Set the side length to 1 for the first row or column
                    dp[i][j] = 1;
                } else {
                    // 위쪽, 왼쪽, 왼쪽 위 대각선 중 최소값에 1을 더함 # Add 1 to the minimum of the top, left, and top-left diagonal values
                    dp[i][j] = Math.min(dp[i - 1][j], Math.min(dp[i][j - 1], dp[i - 1][j - 1])) + 1;
                }

                // 가장 큰 정사각형의 한 변 길이를 갱신 # Update the largest square's side length
                result = Math.max(result, dp[i][j]);
            }
        }

        // 가장 큰 정사각형의 넓이를 반환 # Return the area of the largest square
        return result * result;
    }
}