
// 각 퍼즐은 난이도와 소요 시간이 정해져 있습니다.
// 당신의 숙련도에 따라 퍼즐을 풀 때 틀리는 횟수가 바뀌게 됩니다.
// 현재 퍼즐의 난이도를 diff, 현재 퍼즐의 소요 시간을 time_cur,
// 이전 퍼즐의 소요 시간을 time_prev, 당신의 숙련도를 level이라 하면,
// 게임은 다음과 같이 진행됩니다.
// - diff ≤ level이면 퍼즐을 틀리지 않고 time_cur만큼의 시간을 사용하여 해결합니다.
// - diff > level이면, 퍼즐을 총 diff - level번 틀립니다.
//   퍼즐을 틀릴 때마다, time_cur만큼의 시간을 사용하며,
//   추가로 time_prev만큼의 시간을 사용해 이전 퍼즐을 다시 풀고 와야 합니다.
//   이전 퍼즐을 다시 풀 때는 이전 퍼즐의 난이도에 상관없이 틀리지 않습니다.
//   diff - level번 틀린 이후에 다시 퍼즐을 풀면 time_cur만큼의 시간을 사용하여 퍼즐을 해결합니다.
// 예를 들어 diff = 3, time_cur = 2, time_prev = 4인 경우,
// level에 따라 퍼즐을 푸는데 걸리는 시간은 다음과 같습니다.
// - level = 1이면, 퍼즐을 3 - 1 = 2번 틀립니다.
//   한 번 틀릴 때마다 2 + 4 = 6의 시간을 사용하고,
//   다시 퍼즐을 푸는 데 2의 시간을 사용하므로 총 6 × 2 + 2 = 14의 시간을 사용하게 됩니다.
// - level = 2이면, 퍼즐을 3 - 2 = 1번 틀리므로, 6 + 2 = 8의 시간을 사용하게 됩니다.
// - level ≥ 3이면 퍼즐을 틀리지 않으며, 2의 시간을 사용하게 됩니다.
// 퍼즐 게임에는 전체 제한 시간 limit가 정해져 있습니다.
// 제한 시간 내에 퍼즐을 모두 해결하기 위한 숙련도의 최솟값을 구하려고 합니다.
// 난이도, 소요 시간은 모두 양의 정수며, 숙련도도 양의 정수여야 합니다.
// 퍼즐의 난이도를 순서대로 담은 1차원 정수 배열 diffs,
// 퍼즐의 소요 시간을 순서대로 담은 1차원 정수 배열 times,
// 전체 제한 시간 limit이 매개변수로 주어집니다.
// 제한 시간 내에 퍼즐을 모두 해결하기 위한 숙련도의 최솟값을
// 정수로 return 하도록 solution 함수를 완성해 주세요.

// 제한사항
// - 1 ≤ diffs의 길이 = times의 길이 = n ≤ 300,000
//   - diffs[i]는 i번째 퍼즐의 난이도, times[i]는 i번째 퍼즐의 소요 시간입니다.
//   - diffs[0] = 1
//   - 1 ≤ diffs[i] ≤ 100,000
//   - 1 ≤ times[i] ≤ 10,000
// - 1 ≤ limit ≤ 10^15
//   - 제한 시간 내에 퍼즐을 모두 해결할 수 있는 경우만 입력으로 주어집니다.

// 입출력 예
//           diffs                      times                    limit       result
//         [1, 5, 3]                  [2, 4, 7]                   30           3
//        [1, 4, 4, 2]               [6, 3, 8, 2]                 59           2
//   [1, 328, 467, 209, 54]         [2, 7, 1, 4, 3]              1723         294
// [1, 99999, 100000, 99995]    [9999, 9001, 9999, 9001]      3456789012     39354

// 입출력 예 설명
// 입출력 예 #1
// 숙련도가 3인 경우 다음과 같이 진행됩니다.
// - 1번째 퍼즐을 2의 시간을 사용하여 해결합니다.
// - 2번째 퍼즐을 5 - 3 = 2번 틀려서 총 (4 + 2) × 2 + 4 = 16의 시간을 사용하여 해결합니다.
// - 3번째 퍼즐을 7의 시간을 사용하여 해결합니다.
// 총 2 + 16 + 7 = 25의 시간을 사용하여 모든 퍼즐을 해결할 수 있습니다.
// 숙련도가 3보다 작은 경우 제한 시간인 30 이내에 모든 퍼즐을 해결할 수 없습니다.
// 따라서 3을 return 해야 합니다.
// 입출력 예 #2
// 숙련도가 2인 경우 다음과 같이 진행됩니다.
// - 1번째 퍼즐을 6의 시간을 사용하여 해결합니다.
// - 2번째 퍼즐을 4 - 2 = 2번 틀려서 총 (3 + 6) × 2 + 3 = 21의 시간을 사용하여 해결합니다.
// - 3번째 퍼즐을 4 - 2 = 2번 틀려서 총 (8 + 3) × 2 + 8 = 30의 시간을 사용하여 해결합니다.
// - 4번째 퍼즐을 2의 시간을 사용하여 해결합니다.
// 총 6 + 21 + 30 + 2 = 59의 시간을 사용하여 모든 퍼즐을 해결할 수 있습니다.
// 숙련도가 2보다 작은 경우 제한 시간인 59 이내에 모든 퍼즐을 해결할 수 없습니다.
// 따라서 2를 return 해야 합니다.
// 입출력 예 #3
// 숙련도가 294인 경우 다음과 같이 진행됩니다.
// - 1번째 퍼즐을 2의 시간을 사용하여 해결합니다.
// - 2번째 퍼즐을 328 - 294 = 34번 틀려서 총 (7 + 2) × 34 + 7 = 313의 시간을 사용하여 해결합니다.
// - 3번째 퍼즐을 467 - 294 = 173번 틀려서 총 (1 + 7) × 173 + 1 = 1385의 시간을 사용하여 해결합니다.
// - 4번째 퍼즐을 4의 시간을 사용하여 해결합니다.
// - 5번째 퍼즐을 3의 시간을 사용하여 해결합니다.
// 총 2 + 313 + 1385 + 4 + 3 = 1707의 시간을 사용하여 모든 퍼즐을 해결할 수 있습니다.
// 숙련도가 294보다 작은 경우 제한 시간인 1723 이내에 모든 퍼즐을 해결할 수 없습니다.
// 따라서 294를 return 해야 합니다.
// 입출력 예 #4
// 숙련도가 39354인 경우 다음과 같이 진행됩니다.
// - 1번째 퍼즐을 9999의 시간을 사용하여 해결합니다.
// - 2번째 퍼즐을 99999 - 39354 = 60645번 틀려서 총 (9001 + 9999) × 60645 + 9001 = 1152264001의 시간을 사용하여 해결합니다.
// - 3번째 퍼즐을 100000 - 39354 = 60646번 틀려서 총 (9999 + 9001) × 60646 + 9999 = 1152283999의 시간을 사용하여 해결합니다.
// - 4번째 퍼즐을 99995 - 39354 = 60641번 틀려서 총 (9001 + 9999) × 60641 + 9001 = 1152188001의 시간을 사용하여 해결합니다.
// 총 9999 + 1152264001 + 1152283999 + 1152188001 = 3456746000의 시간을 사용하여 모든 퍼즐을 해결할 수 있습니다.
// 숙련도가 39354보다 작은 경우 제한 시간인 3456789012 이내에 모든 퍼즐을 해결할 수 없습니다.
// 따라서 39354를 return 해야 합니다.

// Puzzle Game
// You are playing a puzzle game where you must solve n puzzles in order within a time limit.
// Each puzzle has a difficulty and a time required to solve it.
// The number of mistakes you make depends on your skill level.
// Let diff be the difficulty of the current puzzle,
// time_cur be the time required to solve the current puzzle,
// time_prev be the time required to solve the previous puzzle,
// and level be your skill level.
// - If diff ≤ level, you solve the puzzle without mistakes using time_cur.
// - If diff > level, you make diff - level mistakes.
//   For each mistake, you spend time_cur and additionally spend time_prev
//   to solve the previous puzzle again.
//   When solving the previous puzzle again, you never make a mistake,
//   regardless of its difficulty.
//   After making diff - level mistakes, you solve the current puzzle using time_cur
// For example, if diff = 3, time_cur = 2, and time_prev = 4,
// the time required depends on level as follows.
// - If level = 1, you make 2 mistakes.
//   Each mistake takes 2 + 4 = 6, and solving the puzzle afterward takes 2.
//   The total time is 6 × 2 + 2 = 14.
// - If level = 2, you make 1 mistake, so the total time is 6 + 2 = 8.
// - If level ≥ 3, you make no mistakes and use 2 time.
// The puzzle game has a total time limit, limit.
// Find the minimum skill level required to solve all puzzles within the time limit.
// Difficulty, solving time, and skill level are all positive integers.
// You are given an integer array diffs containing puzzle difficulties in order,
// an integer array times containing puzzle solving times in order,
// and a total time limit limit.
// Complete the solution function to return the minimum skill level
// required to solve all puzzles within the time limit.

// Constraints
// - 1 ≤ diffs.length = times.length = n ≤ 300,000
//   - diffs[i] is the difficulty of the i-th puzzle.
//   - times[i] is the time required to solve the i-th puzzle.
//   - diffs[0] = 1
//   - 1 ≤ diffs[i] ≤ 100,000
//   - 1 ≤ times[i] ≤ 10,000
// - 1 ≤ limit ≤ 10^15
//   - The input guarantees that all puzzles can be solved within the time limit.

// Examples
//           diffs                      times                    limit       result
//         [1, 5, 3]                  [2, 4, 7]                   30           3
//        [1, 4, 4, 2]               [6, 3, 8, 2]                 59           2
//   [1, 328, 467, 209, 54]         [2, 7, 1, 4, 3]              1723         294
// [1, 99999, 100000, 99995]    [9999, 9001, 9999, 9001]      3456789012     39354

// Example Explanations
// Example #1
// At skill level 3:
// - Solve the first puzzle in 2 time.
// - Make 2 mistakes on the second puzzle, taking (4 + 2) × 2 + 4 = 16.
// - Solve the third puzzle in 7 time.
// The total time is 2 + 16 + 7 = 25.
// A skill level lower than 3 cannot solve all puzzles within the limit of 30.
// Therefore, return 3.
// Example #2
// At skill level 2:
// - Solve the first puzzle in 6 time.
// - Make 2 mistakes on the second puzzle, taking (3 + 6) × 2 + 3 = 21.
// - Make 2 mistakes on the third puzzle, taking (8 + 3) × 2 + 8 = 30.
// - Solve the fourth puzzle in 2 time.
// The total time is 6 + 21 + 30 + 2 = 59.
// A skill level lower than 2 cannot solve all puzzles within the limit of 59.
// Therefore, return 2.
// Example #3
// At skill level 294:
// - Solve the first puzzle in 2 time.
// - Make 34 mistakes on the second puzzle, taking (7 + 2) × 34 + 7 = 313.
// - Make 173 mistakes on the third puzzle, taking (1 + 7) × 173 + 1 = 1385.
// - Solve the fourth puzzle in 4 time.
// - Solve the fifth puzzle in 3 time.
// The total time is 2 + 313 + 1385 + 4 + 3 = 1707.
// A skill level lower than 294 cannot solve all puzzles within the limit of 1723.
// Therefore, return 294.
// Example #4
// At skill level 39354:
// - Solve the first puzzle in 9999 time.
// - Make 60645 mistakes on the second puzzle, taking (9001 + 9999) × 60645 + 9001 = 1152264001.
// - Make 60646 mistakes on the third puzzle, taking (9999 + 9001) × 60646 + 9999 = 1152283999.
// - Make 60641 mistakes on the fourth puzzle, taking (9001 + 9999) × 60641 + 9001 = 1152188001.
// The total time is 9999 + 1152264001 + 1152283999 + 1152188001 = 3456746000.
// A skill level lower than 39354 cannot solve all puzzles within the limit of 3456789012.
// Therefore, return 39354.

public class Ex085_PuzzleGame {

    public static void main(String[] args) {
        System.out.println(solution(new int[]{1, 5, 3}, new int[]{2, 4, 7}, 30));
        System.out.println(solution(new int[]{1, 4, 4, 2}, new int[]{6, 3, 8, 2}, 59));
        System.out.println(solution(new int[]{1, 328, 467, 209, 54}, new int[]{2, 7, 1, 4, 3}, 1723));
        System.out.println(solution(new int[]{1, 99999, 100000, 99995}, new int[]{9999, 9001, 9999, 9001}, 3456789012L));
    }

    public static int solution(int[] diffs, int[] times, long limit) {
        // 최소 숙련도와 최대 숙련도를 탐색 범위로 설정합니다. # Set the minimum and maximum skill levels as the search range.
        int left = 1;
        int right = 100000;

        // 탐색 범위가 남아 있는 동안 이분 탐색을 반복합니다. # Repeat binary search while the search range remains.
        while (left <= right) {
            // 현재 탐색 범위의 중간값을 계산합니다. # Calculate the midpoint of the current search range.
            int mid = (left + right) / 2;

            // 현재 숙련도로 제한 시간 안에 모든 퍼즐을 풀 수 있는지 확인합니다. # Check whether all puzzles can be solved within the time limit at the current skill level.
            if (canSolve(diffs, times, mid, limit)) {
                // 제한 시간 안에 풀 수 있다면 더 낮은 숙련도를 탐색합니다. # If the puzzles can be solved in time, search for a lower skill level.
                right = mid - 1;
            } else {
                // 제한 시간을 초과한다면 더 높은 숙련도를 탐색합니다. # If the time limit is exceeded, search for a higher skill level.
                left = mid + 1;
            }
        }

        // 제한 시간 안에 풀 수 있는 최소 숙련도를 반환합니다. # Return the minimum skill level that satisfies the time limit.
        return left;
    }

    public static boolean canSolve(int[] diffs, int[] times, int mid, long limit) {
        // 모든 퍼즐을 푸는 데 필요한 총 시간을 저장합니다. # Store the total time required to solve all puzzles.
        long totalTime = 0;

        // 모든 퍼즐을 순서대로 확인합니다. # Check all puzzles in order.
        for (int i = 0; i < diffs.length; i++) {
            // 첫 번째 퍼즐은 이전 퍼즐이 없으므로 현재 퍼즐 시간만 더합니다. # Add only the current puzzle time because there is no previous puzzle.
            if (i == 0) {
                totalTime += times[i];
            } 
            // 현재 퍼즐의 난이도가 숙련도보다 높으면 실수 횟수를 계산합니다. # Calculate the number of mistakes if the current puzzle difficulty exceeds the skill level.
            else if (diffs[i] > mid) {
                int mistakes = diffs[i] - mid;

                // 실수할 때마다 현재 퍼즐과 이전 퍼즐을 다시 푸는 시간에 최종 풀이 시간을 더합니다. # Add the time for retrying both puzzles for each mistake and the final attempt.
                totalTime += ((long) times[i] + times[i - 1]) * mistakes + times[i];
            } 
            // 숙련도가 충분하면 실수 없이 현재 퍼즐을 풉니다. # Solve the current puzzle without mistakes when the skill level is sufficient.
            else {
                totalTime += times[i];
            }
        }

        // 총 소요 시간이 제한 시간 이하인지 반환합니다. # Return whether the total required time is within the time limit.
        return totalTime <= limit;
    }
}