// 하노이 탑
// 하노이 탑(Tower of Hanoi)은 퍼즐의 일종입니다.
// 세 개의 기둥과 이 기둥에 꽂을 수 있는 크기가 다양한 원판들이 있고, 
// 퍼즐을 시작하기 전에는 한 기둥에 원판들이 작은 것이 위에 있도록 순서대로 쌓여 있습니다.
// 게임의 목적은 다음 두 가지 조건을 만족시키면서, 
// 한 기둥에 꽂힌 원판들을 그 순서 그대로 다른 기둥으로 옮겨서 다시 쌓는 것입니다.
// 1. 한 번에 하나의 원판만 옮길 수 있습니다.
// 2. 큰 원판이 작은 원판 위에 있어서는 안됩니다.
// 하노이 탑의 세 개의 기둥을 왼쪽 부터 1번, 2번, 3번이라고 하겠습니다. 
// 1번에는 n개의 원판이 있고 이 n개의 원판을 3번 원판으로 최소 횟수로 옮기려고 합니다.
// 1번 기둥에 있는 원판의 개수 n이 매개변수로 주어질 때, n개의 원판을 3번 원판으로 최소로 옮기는 방법을 return하는 solution를 완성해주세요.

// 제한사항
// - n은 15이하의 자연수 입니다.

// 입출력 예
// n           result
// 2    [[1,2], [1,3], [2,3]]

// 입출력 예 설명
// 입출력 예 #1
// 다음과 같이 옮길 수 있습니다.

// Tower of Hanoi
// The Tower of Hanoi is a type of puzzle.
// There are three pegs and disks of various sizes that can be placed on these pegs.
// Before the puzzle begins, all disks are stacked on one peg in order, with the smallest disk on top.
// The goal of the game is to move all the disks from one peg to another while satisfying the following two conditions.
// 1. Only one disk can be moved at a time.
// 2. A larger disk cannot be placed on top of a smaller disk.
// Let's number the three pegs of the Tower of Hanoi from left to right as 1, 2, and 3.
// There are n disks on peg 1, and we want to move all n disks to peg 3 using the minimum number of moves.
// Given the number of disks n on peg 1 as a parameter, complete the solution function that returns the sequence of moves required to move all n disks to peg 3 using the minimum number of moves.

// Constraints
// - n is a natural number less than or equal to 15.

// Input/Output Example
// n           result
// 2    [[1,2], [1,3], [2,3]]

// Example Explanation
// Example #1
// The disks can be moved as follows.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Ex083_HanoiTower {
    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(solution(2)));
    }

    public static int[][] solution(int n) {
        // 원판의 이동 경로를 저장할 리스트 생성 # Create a list to store disk movements
        List<int[]> moves = new ArrayList<>();

        // n개의 원판을 1번 기둥에서 3번 기둥으로 이동 # Move n disks from peg 1 to peg 3
        hanoi(n, 1, 3, 2, moves);

        // 리스트를 2차원 배열로 변환하여 반환 # Convert the list into a 2D array and return it
        return moves.toArray(int[][]::new);
    }

    public static void hanoi(int n, int from, int to, int via, List<int[]> moves) {
        // 원판이 하나라면 출발 기둥에서 도착 기둥으로 이동 # Move the disk directly when only one disk remains
        if (n == 1) {
            moves.add(new int[]{from, to});
            return;
        }

        // 작은 원판 n-1개를 보조 기둥으로 이동 # Move the top n-1 disks to the auxiliary peg
        hanoi(n - 1, from, via, to, moves);

        // 가장 큰 원판을 도착 기둥으로 이동 # Move the largest disk to the destination peg
        moves.add(new int[]{from, to});

        // 작은 원판 n-1개를 보조 기둥에서 도착 기둥으로 이동 # Move the n-1 disks from the auxiliary peg to the destination peg
        hanoi(n - 1, via, to, from, moves);
    }
}