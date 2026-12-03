// 줄 서는 방법
// n명의 사람이 일렬로 줄을 서고 있습니다. n명의 사람들에게는 각각 1번부터 n번까지 번호가 매겨져 있습니다.
// n명의 사람이 줄을 서는 방법은 여러 가지가 있습니다. 예를 들어서 3명의 사람이 있다면 다음과 같이 6개의 방법이 있습니다.
// [1, 2, 3]
// [1, 3, 2]
// [2, 1, 3]
// [2, 3, 1]
// [3, 1, 2]
// [3, 2, 1]
// 사람의 수 n과 자연수 k가 주어질 때, 사람을 나열하는 방법을 사전 순으로 나열했을 때 k번째 방법을 반환하는 solution 함수를 완성해주세요.
// 제한사항
// - n은 20 이하의 자연수입니다.
// - k는 n! 이하의 자연수입니다.

// 입출력 예
// n    k     result
// 3    5    [3, 1, 2]
//
// 입출력 예 설명
// 예제 1
// 3명의 사람이 줄을 서는 방법을 사전 순으로 나열하면 다음과 같습니다.
// [1, 2, 3]
// [1, 3, 2]
// [2, 1, 3]
// [2, 3, 1]
// [3, 1, 2]
// [3, 2, 1]
// 다섯 번째 방법은 [3, 1, 2]이므로 [3, 1, 2]를 반환합니다.

// Line Up
// There are n people standing in a line. Each person is assigned a number from 1 to n.
// There are multiple ways to arrange these n people in a line.
// For example, if there are 3 people, there are 6 possible arrangements.
// [1, 2, 3]
// [1, 3, 2]
// [2, 1, 3]
// [2, 3, 1]
// [3, 1, 2]
// [3, 2, 1]
// Given the number of people n and a natural number k,
// complete the solution function to return the k-th arrangement
// when all possible arrangements are sorted in lexicographical order.

// Constraints
// - n is a natural number less than or equal to 20.
// - k is a natural number less than or equal to n!.

// Input/Output Examples
// n    k     result
// 3    5    [3, 1, 2]

// Example Explanation
// Example 1
// When arranging 3 people in lexicographical order, the possible arrangements are:
// [1, 2, 3]
// [1, 3, 2]
// [2, 1, 3]
// [2, 3, 1]
// [3, 1, 2]
// [3, 2, 1]
// The fifth arrangement is [3, 1, 2], so return [3, 1, 2].

import java.util.ArrayList;
import java.util.Arrays;

public class Ex076_LineUp {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(solution(3, 5)));
    }

    public static int[] solution(int n, long k) {
        int[] result = new int[n];
        ArrayList<Integer> numbers = new ArrayList<>();
        long factorial = 1;

        // 1부터 n까지의 숫자를 ArrayList에 저장합니다. # Store numbers from 1 to n in an ArrayList.
        for (int i = 1; i <= n; i++) {
            numbers.add(i);
        }

        // n!을 계산합니다. # Calculate n factorial.
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }

        // 첫 번째 자리를 결정하기 위해 (n-1)!로 변경합니다. # Change n! to (n-1)! to determine the first position.
        factorial /= n;

        // k번째 순서가 속한 그룹의 인덱스를 계산합니다. # Calculate the index of the group containing the k-th arrangement.
        int index = (int) ((k - 1) / factorial);
        int number = numbers.get(index);

        // 선택한 숫자를 결과 배열에 저장하고 목록에서 제거합니다. # Store the selected number in the result array and remove it from the list.
        result[0] = number;
        numbers.remove(index);

        // 선택한 그룹 안에서의 순서로 k를 갱신합니다. # Update k to its position within the selected group.
        k = (k - 1) % factorial + 1;

        // 다음 자리를 결정하기 위해 (n-2)!로 변경합니다. # Change the factorial to (n-2)! for the next position.
        if (n > 1) {
            factorial /= (n - 1);
        }

        // 남은 자리를 순서대로 결정합니다. # Determine the remaining positions one by one.
        for (int i = 1; i < n; i++) {

            // 현재 k가 속한 그룹의 인덱스를 계산합니다. # Calculate the index of the group containing the current k.
            index = (int) ((k - 1) / factorial);
            number = numbers.get(index);

            // 선택한 숫자를 결과 배열에 저장하고 목록에서 제거합니다. # Store the selected number in the result array and remove it from the list.
            result[i] = number;
            numbers.remove(index);

            // 선택한 그룹 안에서의 순서로 k를 갱신합니다. # Update k to its position within the selected group.
            k = (k - 1) % factorial + 1;

            // 다음 자리를 결정하기 위해 팩토리얼을 갱신합니다. # Update the factorial for the next position.
            if (i < n - 1) {
                factorial /= (n - i - 1);
            }
        }

        return result;
    }
}