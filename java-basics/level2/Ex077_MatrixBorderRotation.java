// 행렬 테두리 회전하기
// rows x columns 크기인 행렬이 있습니다.
// 행렬에는 1부터 rows x columns까지의 숫자가 한 줄씩 순서대로 적혀 있습니다.
// 이 행렬에서 직사각형 모양의 범위를 여러 번 선택해, 테두리 부분에 있는 숫자들을 시계방향으로 회전시키려 합니다.
// 각 회전은 (x1, y1, x2, y2)인 정수 4개로 표현합니다.
// x1 행 y1 열부터 x2 행 y2 열까지의 영역에 해당하는 직사각형에서
// 테두리에 있는 숫자들을 한 칸씩 시계방향으로 회전합니다.
// 직사각형 내부의 숫자들은 회전하지 않습니다.
// 행렬의 세로 길이(행 개수) rows, 가로 길이(열 개수) columns,
// 그리고 회전들의 목록 queries가 주어집니다.
// 각 회전들을 배열에 순서대로 적용한 뒤,
// 각 회전에 의해 위치가 바뀐 숫자들 중 가장 작은 숫자들을 순서대로 배열에 담아 반환하도록
// solution 함수를 완성해주세요.

// 제한사항
// - rows는 2 이상 100 이하인 자연수입니다.
// - columns는 2 이상 100 이하인 자연수입니다.
// - 처음에 행렬에는 가로 방향으로 숫자가 1부터 하나씩 증가하면서 적혀 있습니다.
// - 아무 회전도 하지 않았을 때, i행 j열에 있는 숫자는 ((i-1) * columns + j)입니다.
// - queries의 행의 개수(회전의 개수)는 1 이상 10,000 이하입니다.
// - queries의 각 행은 4개의 정수 [x1, y1, x2, y2]입니다.
// - x1행 y1열부터 x2행 y2열까지 영역의 테두리를 시계방향으로 회전한다는 뜻입니다.
// - 1 <= x1 < x2 <= rows
// - 1 <= y1 < y2 <= columns
// - 모든 회전은 순서대로 이루어집니다.
// - 두 번째 회전의 결과는 첫 번째 회전을 실행한 뒤의 행렬 상태에서 계산합니다.

// 입출력 예시
// rows    columns                     queries                                 result
//  6        6              [[2,2,5,4],[3,3,6,6],[5,1,6,3]]                 [8, 10, 25]
//  3        3          [[1,1,2,2],[1,2,2,3],[2,1,3,2],[2,2,3,3]]           [1, 1, 5, 3]
// 100       97                     [[1,1,100,97]]                               [1]

// 입출력 예 설명
// 예제 1
// 회전을 수행하는 과정을 그림으로 표현하면 다음과 같습니다.
// [example1.png]
// 첫 번째 회전, 두 번째 회전, 세 번째 회전을 순서대로 적용하고,
// 각 회전에서 위치가 바뀐 숫자 중 가장 작은 숫자를 구합니다.
// 결과는 [8, 10, 25]입니다.
// 예제 2
// 회전을 수행하는 과정을 그림으로 표현하면 다음과 같습니다.
// [example2.png]
// 네 번의 회전을 순서대로 적용한 결과는 [1, 1, 5, 3]입니다.
// 예제 3
// 이 예시에서는 행렬의 테두리에 위치한 모든 칸들이 움직입니다.
// 행렬의 테두리에 있는 수 중 가장 작은 숫자인 1이 답입니다.

// English Translation
// Matrix Border Rotation
// There is a matrix with rows rows and columns columns.
// The matrix is initially filled with consecutive numbers from 1 to rows * columns,
// increasing from left to right and then from top to bottom.
// You want to select rectangular regions multiple times
// and rotate the numbers along their borders clockwise by one position.
// Each rotation is represented by four integers: (x1, y1, x2, y2).
// For each rotation, rotate the numbers along the border of the rectangle
// from row x1, column y1 to row x2, column y2 clockwise by one position.
// Numbers inside the rectangle do not rotate.
// Given the number of rows, rows, the number of columns, columns,
// and a list of rotations, queries,
// complete the solution function to apply each rotation to the matrix in order.
// After each rotation, find the smallest number among the numbers
// whose positions have changed due to that rotation.
// Return these minimum numbers in an array, in the order of the rotations.

// Constraints
// - rows is a natural number between 2 and 100.
// - columns is a natural number between 2 and 100.
// - Initially, the matrix is filled with consecutive numbers starting from 1,
//   increasing from left to right.
// - Without any rotations, the number at row i and column j is
//   ((i - 1) * columns + j).
// - The number of rotations, which is the number of rows in queries,
//   is between 1 and 10,000.
// - Each row of queries contains four integers: [x1, y1, x2, y2].
// - This means rotating the border of the rectangle
//   from row x1, column y1 to row x2, column y2 clockwise by one position.
// - 1 <= x1 < x2 <= rows
// - 1 <= y1 < y2 <= columns
// - All rotations are performed in order.
// - Each rotation is applied to the matrix after all previous rotations.

// Input/Output Examples
// rows    columns                     queries                                 result
//  6        6              [[2,2,5,4],[3,3,6,6],[5,1,6,3]]                 [8, 10, 25]
//  3        3          [[1,1,2,2],[1,2,2,3],[2,1,3,2],[2,2,3,3]]           [1, 1, 5, 3]
// 100       97                     [[1,1,100,97]]                               [1]

// Example Explanations
// Example 1
// The rotation process is illustrated in the following image.
// [example1.png]
// Apply the first, second, and third rotations in order.
// After each rotation, find the smallest number among the numbers whose positions changed.
// The result is [8, 10, 25].
// Example 2
// The rotation process is illustrated in the following image.
// [example2.png]
// After applying all four rotations in order, the result is [1, 1, 5, 3].
// Example 3
// In this example, every cell on the border of the matrix moves.
// Therefore, the answer is 1, which is the smallest number on the matrix border.

import java.util.Arrays;

public class Ex077_MatrixBorderRotation {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(solution(6, 6, new int[][] {{2, 2, 5, 4}, {3, 3, 6, 6}, {5, 1, 6, 3}})));
    }

    public static int[] solution(int rows, int columns, int[][] queries) {
        // 행렬을 생성하고 숫자를 1부터 채우기 # Create a matrix and fill it with numbers starting from 1
        int[][] matrix = new int[rows][columns];
        int number = 1;

        // 행과 열을 순회하며 행렬 초기화 # Initialize the matrix by iterating through rows and columns
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = number;
                number++;
            }
        }

        // 각 회전에서 구한 최솟값을 저장할 배열 생성 # Create an array to store the minimum value from each rotation
        int[] result = new int[queries.length];

        // 주어진 회전 정보를 순서대로 처리 # Process each rotation in the given order
        for (int i = 0; i < queries.length; i++) {
            // 회전 영역의 시작점과 끝점 가져오기 # Get the starting and ending coordinates of the rotation
            int x1 = queries[i][0];
            int y1 = queries[i][1];
            int x2 = queries[i][2];
            int y2 = queries[i][3];

            // 시작 위치의 숫자를 임시 저장하고 최솟값 초기화 # Save the starting value and initialize the minimum
            int temp = matrix[x1 - 1][y1 - 1];
            int min = temp;

            // 왼쪽 테두리의 숫자를 위쪽으로 이동 # Move the left border values upward
            for (int j = x1 - 1; j < x2 - 1; j++) {
                min = Math.min(min, matrix[j + 1][y1 - 1]);
                matrix[j][y1-1] = matrix[j + 1][y1-1];
            }

            // 아래쪽 테두리의 숫자를 왼쪽으로 이동 # Move the bottom border values to the left
            for (int j = y1 - 1; j < y2 - 1; j++) {
                min = Math.min(min, matrix[x2 - 1][j + 1]);
                matrix[x2-1][j] = matrix[x2-1][j+1];
            }

            // 오른쪽 테두리의 숫자를 아래쪽으로 이동 # Move the right border values downward
            for (int j = x2 -1; j > x1 - 1; j--) {
                min = Math.min(min, matrix[j - 1][y2 - 1]);
                matrix[j][y2 -1] = matrix[j-1][y2-1];
            }

            // 위쪽 테두리의 숫자를 오른쪽으로 이동 # Move the top border values to the right
            for (int j = y2 - 1; j > y1; j--) {
                min = Math.min(min, matrix[x1 - 1][j - 1]);
                matrix[x1 - 1][j] = matrix[x1 - 1][j - 1];
            }

            // 임시 저장한 숫자를 시작 위치에 배치 # Place the temporarily saved value at the starting position
            matrix[x1 - 1][y1] = temp;

            // 현재 회전에서 구한 최솟값 저장 # Store the minimum value from the current rotation
            result[i] = min;
        }

        // 모든 회전의 최솟값 반환 # Return the minimum values from all rotations
        return result;
    }
}