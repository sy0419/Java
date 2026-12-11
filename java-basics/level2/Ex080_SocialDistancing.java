
import java.util.Arrays;

// 거리두기 확인하기
// 개발자를 희망하는 죠르디가 카카오에 면접을 보러 왔습니다.
// 코로나 바이러스 감염 예방을 위해 응시자들은 거리를 둬서 대기를 해야 합니다.
// 개발 직군 면접인 만큼 아래와 같은 규칙으로 대기실에 거리두기를 지켜 앉도록 안내하고 있습니다.
// 대기실은 5개이며, 각 대기실은 5x5 크기입니다.
// 거리두기를 위하여 응시자들끼리는 맨해튼 거리가 2 이하로 앉지 않아야 합니다.
// 단, 응시자가 앉아 있는 자리 사이가 파티션으로 막혀 있을 경우에는 허용합니다.
// P는 응시자가 앉아 있는 자리를 의미합니다.
// O는 빈 테이블을 의미합니다.
// X는 파티션을 의미합니다.
// 응시자들이 앉아 있는 자리의 정보와 대기실 구조를 대기실별로 담은
// 2차원 문자열 배열 places가 매개변수로 주어집니다.
// 각 대기실별로 거리두기를 지키고 있으면 1을,
// 한 명이라도 지키지 않고 있으면 0을 배열에 담아 반환하도록
// solution 함수를 완성해주세요.

// 제한사항
// - places의 행 길이(대기실 개수)는 5입니다.
// - places의 각 행은 하나의 대기실 구조를 나타냅니다.
// - places의 열 길이(대기실 세로 길이)는 5입니다.
// - places의 원소는 P, O, X로 이루어진 문자열입니다.
// - places 원소의 길이(가로 길이)는 5입니다.
// - P는 응시자가 앉아 있는 자리입니다.
// - O는 빈 테이블입니다.
// - X는 파티션입니다.
// - 입력으로 주어지는 5개 대기실의 크기는 모두 5x5입니다.
// - 반환값은 5개의 원소를 담은 1차원 정수 배열입니다.
// - 대기실별로 모든 응시자가 거리두기를 지키고 있으면 1,
//   한 명이라도 지키지 않고 있으면 0을 반환합니다.
// 입출력 예시
//                     places                                  result
//  [ ["POOOP", "OXXOX", "OPXPX", "OOXOX", "POXXP"],       [1, 0, 1, 1, 1]
//   ["POOPX", "OXPXP", "PXXXO", "OXXXO", "OOOPP"],
//   ["PXOPX", "OXOXP", "OXPOX", "OXXOP", "PXPOX"],
//   ["OOOXX", "XOOOX", "OOOXX", "OXOOX", "OOOOO"],
//   ["PXPXP", "XPXPX", "PXPXP", "XPXPX", "PXPXP"] ]

// 입출력 예 설명
// 예제 1
// 첫 번째 대기실
// 모든 응시자가 거리두기를 지키고 있습니다.
// 두 번째 대기실
// 다음 응시자들이 거리두기를 지키고 있지 않습니다.
// - (0, 0)과 (2, 0)
// - (1, 2)와 (0, 3)
// - (4, 3)과 (4, 4)
// 세 번째 대기실
// 모든 응시자가 거리두기를 지키고 있습니다.
// 네 번째 대기실
// 응시자가 없으므로 거리두기를 지키고 있습니다.
// 다섯 번째 대기실
// 모든 응시자가 거리두기를 지키고 있습니다.
// 두 번째 대기실을 제외한 모든 대기실에서 거리두기가 지켜지고 있으므로
// [1, 0, 1, 1, 1]을 반환합니다.
// 맨해튼 거리
// 두 테이블 T1, T2가 행렬 (r1, c1), (r2, c2)에 각각 위치한다면,
// 두 테이블 사이의 맨해튼 거리는 다음과 같습니다.
// |r1 - r2| + |c1 - c2|

// English Translation
// Social Distancing
// Jordy, who wants to become a developer, has come to Kakao for an interview.
// To prevent the spread of COVID-19, applicants must maintain distance while waiting.
// Since this is a developer interview, applicants are instructed to follow specific
// social distancing rules when sitting in the waiting rooms.
// There are five waiting rooms, and each room has a size of 5x5.
// Applicants must not sit within a Manhattan distance of 2 or less from one another.
// However, this restriction does not apply when partitions block the path between
// the seats occupied by applicants.
// P represents a seat occupied by an applicant.
// O represents an empty table.
// X represents a partition.
// The 2D string array places contains the seating information and layout
// of each waiting room.
// Complete the solution function to return an array containing 1 if all applicants
// in a waiting room follow social distancing rules, or 0 if even one applicant
// violates the rules.

// Constraints
// - The number of waiting rooms in places is 5.
// - Each row of places represents one waiting room.
// - Each waiting room has 5 rows and 5 columns.
// - Each element consists only of P, O, and X.
// - Each string representing a row has a length of 5.
// - P represents an applicant's seat.
// - O represents an empty table.
// - X represents a partition.
// - All five waiting rooms have a size of 5x5.
// - The return value is a one-dimensional integer array with five elements.
// - Return 1 if all applicants in a room follow the rules;
//   otherwise, return 0.

// Input/Output Example
//                     places                                  result
//  [ ["POOOP", "OXXOX", "OPXPX", "OOXOX", "POXXP"],       [1, 0, 1, 1, 1]
//   ["POOPX", "OXPXP", "PXXXO", "OXXXO", "OOOPP"],
//   ["PXOPX", "OXOXP", "OXPOX", "OXXOP", "PXPOX"],
//   ["OOOXX", "XOOOX", "OOOXX", "OXOOX", "OOOOO"],
//   ["PXPXP", "XPXPX", "PXPXP", "XPXPX", "PXPXP"] ]

// Example Explanation
// Example 1
// First waiting room:
// All applicants follow social distancing rules.
// Second waiting room:
// The following pairs of applicants violate the rules:
// - (0, 0) and (2, 0)
// - (1, 2) and (0, 3)
// - (4, 3) and (4, 4)
// Third waiting room:
// All applicants follow social distancing rules.
// Fourth waiting room:
// There are no applicants, so the rules are followed.
// Fifth waiting room:
// All applicants follow social distancing rules.
// Since all waiting rooms except the second one follow the rules,
// the result is [1, 0, 1, 1, 1].
// Manhattan Distance
// If two tables T1 and T2 are located at (r1, c1) and (r2, c2),
// respectively, their Manhattan distance is:
// |r1 - r2| + |c1 - c2|

public class Ex080_SocialDistancing {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(solution(new String[][] {{"POOOP", "OXXOX", "OPXPX", "OOXOX", "POXXP"},
                                                                    {"POOPX", "OXPXP", "PXXXO", "OXXXO", "OOOPP"},
                                                                    {"PXOPX", "OXOXP", "OXPOX", "OXXOP", "PXPOX"},
                                                                    {"OOOXX", "XOOOX", "OOOXX", "OXOOX", "OOOOO"},
                                                                    {"PXPXP", "XPXPX", "PXPXP", "XPXPX", "PXPXP"}})));
    }

    public static int[] solution(String[][] places) {
        // 각 대기실의 거리두기 준수 여부를 저장할 배열 # Store whether each room follows distancing rules
        int[] result = new int[places.length];

        // 상하좌우 이동 방향을 저장 # Store the four movement directions
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        // 각 대기실을 순서대로 검사 # Check each waiting room
        for (int i = 0; i < places.length; i++) {
            boolean isSafe = true;

            // 각 행을 순회하며 거리두기 위반 여부 확인 # Check each row for distancing violations
            for (int j = 0; j < places[i].length && isSafe; j++) {
                // 각 열을 순회하며 응시자 위치 확인 # Check each column for a person
                for (int k = 0; k < places[i][j].length() && isSafe; k++) {
                    if (places[i][j].charAt(k) == 'P') {
                        // 현재 위치에서 상하좌우 네 방향 검사 # Check the four cardinal directions
                        for (int d = 0; d < dr.length && isSafe; d++) {
                            int nr = j + dr[d];
                            int nc = k + dc[d];

                            // 한 칸 떨어진 위치가 범위 안에 있는지 확인 # Check whether the adjacent position is in bounds
                            if (nr >= 0 && nr < 5 && nc >= 0 && nc < 5) {
                                // 한 칸 떨어진 곳에 다른 응시자가 있으면 위반 # Violate distancing if another person is adjacent
                                if (places[i][nr].charAt(nc) == 'P') {
                                    isSafe = false;
                                }
                            }

                            // 두 칸 떨어진 위치와 중간 칸의 좌표 계산 # Calculate the position two cells away and its middle cell
                            int nr2 = j + dr[d] * 2;
                            int nc2 = k + dc[d] * 2;
                            int mr = j + dr[d];
                            int mc = k + dc[d];

                            // 두 칸 떨어진 위치가 범위 안에 있는지 확인 # Check whether the position two cells away is in bounds
                            if (nr2 >= 0 && nr2 < 5 && nc2 >= 0 && nc2 < 5) {
                                // 두 칸 떨어진 곳에 응시자가 있고 중간에 파티션이 없으면 위반 # Violate distancing if a person is two cells away without a partition between them
                                if (places[i][nr2].charAt(nc2) == 'P') {
                                    if (places[i][mr].charAt(mc) != 'X') {
                                        isSafe = false;
                                    }
                                }
                            }

                            // 오른쪽 아래 대각선 위치와 중간 칸 계산 # Calculate the bottom-right diagonal and its middle cells
                            int nr3 = j + 1;
                            int nc3 = k + 1;
                            int mr1 = j;
                            int mc1 = k + 1;
                            int mr2 = j + 1;
                            int mc2 = k;

                            // 대각선 위치가 범위 안에 있는지 확인 # Check whether the diagonal position is in bounds
                            if (nr3 >= 0 && nr3 < 5 && nc3 >= 0 && nc3 < 5) {
                                // 대각선에 응시자가 있고 중간 칸 중 하나라도 파티션이 아니면 위반 # Violate distancing if either middle cell is not a partition
                                if (places[i][nr3].charAt(nc3) == 'P') {
                                    if (places[i][mr1].charAt(mc1) != 'X'
                                            || places[i][mr2].charAt(mc2) != 'X') {
                                        isSafe = false;
                                    }
                                }
                            }

                            // 오른쪽 위 대각선 위치와 중간 칸 계산 # Calculate the top-right diagonal and its middle cells
                            int nr4 = j - 1;
                            int nc4 = k + 1;
                            int mr3 = j - 1;
                            int mc3 = k;
                            int mr4 = j;
                            int mc4 = k + 1;

                            // 대각선 위치가 범위 안에 있는지 확인 # Check whether the diagonal position is in bounds
                            if (nr4 >= 0 && nr4 < 5 && nc4 >= 0 && nc4 < 5) {
                                // 대각선에 응시자가 있고 중간 칸 중 하나라도 파티션이 아니면 위반 # Violate distancing if either middle cell is not a partition
                                if (places[i][nr4].charAt(nc4) == 'P') {
                                    if (places[i][mr3].charAt(mc3) != 'X'
                                            || places[i][mr4].charAt(mc4) != 'X') {
                                        isSafe = false;
                                    }
                                }
                            }

                            // 왼쪽 아래 대각선 위치와 중간 칸 계산 # Calculate the bottom-left diagonal and its middle cells
                            int nr5 = j + 1;
                            int nc5 = k - 1;
                            int mr5 = j;
                            int mc5 = k - 1;
                            int mr6 = j + 1;
                            int mc6 = k;

                            // 대각선 위치가 범위 안에 있는지 확인 # Check whether the diagonal position is in bounds
                            if (nr5 >= 0 && nr5 < 5 && nc5 >= 0 && nc5 < 5) {
                                // 대각선에 응시자가 있고 중간 칸 중 하나라도 파티션이 아니면 위반 # Violate distancing if either middle cell is not a partition
                                if (places[i][nr5].charAt(nc5) == 'P') {
                                    if (places[i][mr5].charAt(mc5) != 'X'
                                            || places[i][mr6].charAt(mc6) != 'X') {
                                        isSafe = false;
                                    }
                                }
                            }

                            // 왼쪽 위 대각선 위치와 중간 칸 계산 # Calculate the top-left diagonal and its middle cells
                            int nr6 = j - 1;
                            int nc6 = k - 1;
                            int mr7 = j - 1;
                            int mc7 = k;
                            int mr8 = j;
                            int mc8 = k - 1;

                            // 대각선 위치가 범위 안에 있는지 확인 # Check whether the diagonal position is in bounds
                            if (nr6 >= 0 && nr6 < 5 && nc6 >= 0 && nc6 < 5) {
                                // 대각선에 응시자가 있고 중간 칸 중 하나라도 파티션이 아니면 위반 # Violate distancing if either middle cell is not a partition
                                if (places[i][nr6].charAt(nc6) == 'P') {
                                    if (places[i][mr7].charAt(mc7) != 'X'
                                            || places[i][mr8].charAt(mc8) != 'X') {
                                        isSafe = false;
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 거리두기 준수 여부에 따라 결과 저장 # Store the result based on distancing compliance
            if (isSafe) {
                result[i] = 1;
            } else {
                result[i] = 0;
            }
        }
        return result;
    }
}