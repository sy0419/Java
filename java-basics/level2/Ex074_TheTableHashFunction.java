// 테이블 해시 함수
// 완호가 관리하는 어떤 데이터베이스의 한 테이블은 모두 정수 타입인 컬럼들로 이루어져 있습니다.
// 테이블은 2차원 행렬로 표현할 수 있으며, 열은 컬럼을 나타내고 행은 튜플을 나타냅니다.
// 첫 번째 컬럼은 기본키로서 모든 튜플에 대해 그 값이 중복되지 않도록 보장됩니다.
// 완호는 이 테이블에 대한 해시 함수를 다음과 같이 정의하였습니다.
// 1. 해시 함수는 col, row_begin, row_end을 입력으로 받습니다.
// 2. 테이블의 튜플을 col번째 컬럼의 값을 기준으로 오름차순 정렬을 하되,
//    만약 그 값이 동일하면 기본키인 첫 번째 컬럼의 값을 기준으로 내림차순 정렬합니다.
// 3. 정렬된 데이터에서 S_i를 i번째 행의 튜플에 대해 각 컬럼의 값을 i로 나눈 나머지들의 합으로 정의합니다.
// 4. row_begin ≤ i ≤ row_end인 모든 S_i를 누적하여 bitwise XOR한 값을 해시 값으로 반환합니다.
// 데이터 data와 해시 함수의 입력 col, row_begin, row_end가 주어집니다.
// 테이블의 해시 값을 return 하도록 solution 함수를 완성해주세요.

// 제한사항
// 1 ≤ data의 길이 ≤ 2,500
// 1 ≤ data[i]의 길이 ≤ 500
// 1 ≤ data[i][j] ≤ 1,000,000
// data[i][j]는 i + 1번째 튜플의 j + 1번째 컬럼의 값을 의미합니다.
// 1 ≤ col ≤ data[i].length
// 1 ≤ row_begin ≤ row_end ≤ data.length

// 입출력 예
//              data                     col    row_begin    row_end    result
// [[2,2,6],[1,5,10],[4,2,9],[3,8,3]]     2        2            3          4
// 입출력 예 설명
// 정해진 방법에 따라 튜플을 정렬하면 다음과 같습니다.
// [4, 2, 9], [2, 2, 6], [1, 5, 10], [3, 8, 3]
// S_2 = (2 % 2) + (2 % 2) + (6 % 2) = 0
// S_3 = (1 % 3) + (5 % 3) + (10 % 3) = 4
// 따라서 해시 값은 S_2 XOR S_3 = 4 입니다.

// The Table Hash Function
// A table in a database managed by Wanho consists entirely of integer columns.
// The table can be represented as a two-dimensional matrix, where columns represent database columns and rows represent tuples.
// The first column is the primary key, which guarantees that its values are unique across all tuples.
// Wanho defines a hash function for this table as follows:
// 1. The hash function takes col, row_begin, and row_end as inputs.
// 2. Sort the tuples in ascending order based on the value in the col-th column.
//    If the values are equal, sort them in descending order based on the value in the first column, which is the primary key.
// 3. For each row i in the sorted table, define S_i as the sum of the remainders obtained by dividing each column value by i.
// 4. Calculate the bitwise XOR of all S_i values where row_begin ≤ i ≤ row_end, and return the result as the hash value.
// Given the table data and the hash function parameters col, row_begin, and row_end,
// complete the solution function to return the hash value of the table.

// Constraints
// 1 ≤ data.length ≤ 2,500
// 1 ≤ data[i].length ≤ 500
// 1 ≤ data[i][j] ≤ 1,000,000
// data[i][j] represents the value in the (i + 1)-th tuple and the (j + 1)-th column.
// 1 ≤ col ≤ data[i].length
// 1 ≤ row_begin ≤ row_end ≤ data.length

// Input and Output Example
//              data                     col    row_begin    row_end    result
// [[2,2,6],[1,5,10],[4,2,9],[3,8,3]]     2        2            3          4

// Explanation of the Example
// After sorting the tuples according to the given rules, the result is:
// [4, 2, 9], [2, 2, 6], [1, 5, 10], [3, 8, 3]
// S_2 = (2 % 2) + (2 % 2) + (6 % 2) = 0
// S_3 = (1 % 3) + (5 % 3) + (10 % 3) = 4
// Therefore, the hash value is S_2 XOR S_3 = 4.

import java.util.Arrays;

public class Ex074_TheTableHashFunction {
    public static void main(String[] args) {
        System.out.println(solution(new int[][] {{2, 2, 6}, {1, 5, 10}, {4, 2, 9}, {3, 8, 3}}, 2, 2, 3));
    }

    public static int solution(int[][] data, int col, int row_begin, int row_end) {
        int result = 0;

        // col번째 컬럼을 기준으로 오름차순 정렬하고, 값이 같으면 첫 번째 컬럼을 기준으로 내림차순 정렬합니다. # Sort by the col-th column in ascending order, and by the first column in descending order when values are equal.
        Arrays.sort(data, (a, b) -> {
            if (a[col - 1] == b[col - 1]) {
                return Integer.compare(b[0], a[0]);
            }
            return Integer.compare(a[col - 1], b[col - 1]);
        });

        // row_begin부터 row_end까지 각 행의 나머지 합을 계산합니다. # Calculate the sum of remainders for each row from row_begin to row_end.
        for (int i = row_begin; i <= row_end; i++) {
            int remainSum = 0;

            // 현재 행의 각 컬럼 값을 행 번호 i로 나눈 나머지를 더합니다. # Add the remainders of each column value divided by the current row number i.
            for (int j = 0; j < data[i - 1].length; j++) {
                remainSum += data[i - 1][j] % i;
            }

            // 각 행에서 구한 나머지 합을 XOR 연산으로 누적합니다. # Accumulate each row's remainder sum using the XOR operation.
            result ^= remainSum;
        }

        // 최종 해시 값을 반환합니다. # Return the final hash value.
        return result;
    }
}