// 지게차와 크레인
// A 회사의 물류창고에는 알파벳 대문자로 종류를 구분하는 컨테이너가 세로로 `n` 줄, 가로로 `m`줄 총 `n` x `m`개 놓여 있습니다. 
// 특정 종류 컨테이너의 출고 요청이 들어올 때마다 지게차로 창고에서 접근이 가능한 해당 종류의 컨테이너를 모두 꺼냅니다. 
// 접근이 가능한 컨테이너란 4면 중 적어도 1면이 창고 외부와 연결된 컨테이너를 말합니다.
// 최근 이 물류 창고에서 창고 외부와 연결되지 않은 컨테이너도 꺼낼 수 있도록 크레인을 도입했습니다. 
// 크레인을 사용하면 요청된 종류의 모든 컨테이너를 꺼냅니다.
// 위 그림처럼 세로로 4줄, 가로로 5줄이 놓인 창고를 예로 들어보겠습니다. 
// 이때 "A", "BB", "A" 순서대로 해당 종류의 컨테이너 출고 요청이 들어왔다고 가정하겠습니다. 
// “A”처럼 알파벳 하나로만 출고 요청이 들어올 경우 지게차를 사용해 출고 요청이 들어온 순간 접근 가능한 컨테이너를 꺼냅니다.
// "BB"처럼 같은 알파벳이 두 번 반복된 경우는 크레인을 사용해 요청된 종류의 모든 컨테이너를 꺼냅니다.
// 위 그림처럼 컨테이너가 꺼내져 3번의 출고 요청 이후 남은 컨테이너는 11개입니다. 
// 두 번째 요청은 크레인을 활용해 모든 `B` 컨테이너를 꺼냈음을 유의해 주세요. 
// 세 번째 요청이 들어왔을 때 2행 2열의 `A` 컨테이너만 접근이 가능하고 2행 3열의 `A` 컨테이너는 접근이 불가능했음을 유의해 주세요.
// 처음 물류창고에 놓인 컨테이너의 정보를 담은 1차원 문자열 배열 `storage`와 출고할 컨테이너의 종류와 출고방법을 요청 순서대로 담은 1차원 문자열 배열 `requests`가 매개변수로 주어집니다. 
// 이때 모든 요청을 순서대로 완료한 후 남은 컨테이너의 수를 return 하도록 solution 함수를 완성해 주세요.
 
// 제한사항
// - 2 ≤ `storage`의 길이 = `n` ≤ 50
//   - 2 ≤ `storage[i]`의 길이 = `m` ≤ 50
//     - `storage[i][j]`는 위에서 부터 `i + 1`번째 행 `j + 1`번째 열에 놓인 컨테이너의 종류를 의미합니다.
//     - `storage[i][j]`는 알파벳 대문자입니다.
// - 1 ≤ `requests`의 길이 ≤ 100
//   - 1 ≤ `requests[i]`의 길이 ≤ 2
//   - `requests[i]`는 한 종류의 알파벳 대문자로 구성된 문자열입니다.
//   - `requests[i]`의 길이가 1이면 지게차를 이용한 출고 요청을, 2이면 크레인을 이용한 출고 요청을 의미합니다.

// 테스트 케이스 구성 안내
// 아래는 테스트 케이스 구성을 나타냅니다. 각 그룹 내의 테스트 케이스를 모두 통과하면 해당 그룹에 할당된 점수를 획득할 수 있습니다.
// 그룹    총점    추가 제한 사항
// #1      10%    `requests`에 크레인을 사용한 출고 요청만 존재합니다.
// #2      15%    `requests`에 지게차를 사용한 출고 요청만 존재합니다.
// #3      25%    `requests`에 컨테이너의 종류가 최대 한 번씩 등장합니다. 즉, 이전에 꺼낸 컨테이너 종류를 다시 꺼내지 않습니다.
// #4      50%    제한사항 외 추가조건이 없습니다.

// 입출력 예
//               storage                                requests                   result
// ["AZWQY", "CAABX", "BBDDA", "ACACA"]             ["A", "BB", "A"]                 11
// ["HAH", "HBH", "HHH", "HAH", "HBH"]       ["C", "B", "B", "B", "B", "H"]          4

// 입출력 예 설명
// 입출력 예 #1
// 문제 설명의 예시와 같습니다.
// 입출력 예 #2
// 창고의 초기 상태와 모든 요청을 수행한 뒤의 상태입니다. 남은 컨테이너의 수인 4를 return 해야 합니다.

// Forklift and Crane
// A logistics warehouse of company A contains containers arranged in `n` rows and `m` columns. 
// Each type of container is identified by an uppercase English letter. 
// Whenever a request to retrieve a specific type of container is received, 
// all containers of that type that are accessible from outside the warehouse are removed using a forklift. 
// A container is considered accessible if at least one of its four sides is connected to the outside of the warehouse.
// Recently, a crane was introduced to this warehouse so that containers that are not connected to the outside can also be removed. 
// When using a crane, all containers of the requested type are removed.
// Suppose there is a warehouse with 4 rows and 5 columns, as shown in the example above. 
// Assume that requests to retrieve containers of types "A", "BB", and "A" are received in that order. 
// When a request consists of a single letter, such as "A", a forklift is used to remove all containers 
// of the requested type that are accessible at the time the request is made. 
// When the same letter is repeated twice, such as "BB", a crane is used to remove all containers of the requested type.
// After processing the three requests, 11 containers remain, as shown in the example above. 
// Note that the second request uses a crane to remove all containers of type `B`. 
// When the third request is made, only the `A` container at row 2, column 2 is accessible, 
// while the `A` container at row 2, column 3 is not accessible.
// You are given a 1-dimensional string array `storage`, 
// containing the types of containers initially placed in the warehouse, 
// and a 1-dimensional string array `requests`, 
// containing the requested container types and retrieval methods in the order they are received. 
// Complete the solution function so that it returns the number of containers remaining 
// after all requests have been processed in order.

// Constraints
// - 2 ≤ length of `storage` = `n` ≤ 50
//   - 2 ≤ length of `storage[i]` = `m` ≤ 50
//     - `storage[i][j]` represents the type of container placed in the (i + 1)-th row and (j + 1)-th column from the top.
//     - `storage[i][j]` is an uppercase English letter.
// - 1 ≤ length of `requests` ≤ 100
//   - 1 ≤ length of `requests[i]` ≤ 2
//   - `requests[i]` consists of one type of uppercase English letter.
//   - If the length of `requests[i]` is 1, the request uses a forklift. If its length is 2, the request uses a crane.

// Test Case Groups
// The following table describes the test case groups. You can earn the points assigned to each group by passing all test cases in that group.
// Group   Score   Additional Constraints
// #1      10%     Only crane retrieval requests appear in `requests`.
// #2      15%     Only forklift retrieval requests appear in `requests`.
// #3      25%     Each container type appears at most once in `requests`. In other words, no previously removed container type is requested again.
// #4      50%     There are no additional constraints beyond the given constraints.

// Examples
//               storage                                requests                   result
// ["AZWQY", "CAABX", "BBDDA", "ACACA"]             ["A", "BB", "A"]                 11
// ["HAH", "HBH", "HHH", "HAH", "HBH"]       ["C", "B", "B", "B", "B", "H"]          4

// Example Explanations
// Example #1
// This is the same as the example described in the problem statement.
// Example #2
// The initial state of the warehouse and the state after processing all requests are shown in the example. Return 4, the number of containers remaining.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Ex086_ForkliftAndCrane {

    public static void main(String[] args) {
        System.out.println(solution(new String[]{"AZWQY", "CAABX", "BBDDA", "ACACA"}, new String[]{"A", "BB", "A"}));
        System.out.println(solution(new String[]{"HAH", "HBH", "HHH", "HAH", "HBH"}, new String[]{"C", "B", "B", "B", "B", "H"}));
    }

    public static int solution(String[] storage, String[] requests) {
        int result = 0;

        // 창고 외부 공간을 확보하기 위해 행과 열을 각각 2칸씩 추가합니다. # Add two rows and columns to create an outer space around the warehouse.
        char[][] mapStorage = new char[storage.length + 2][storage[0].length() + 2];

        // 창고 외부 공간을 빈칸으로 초기화합니다. # Initialize the outer space with empty spaces.
        for (char[] mapStorage1 : mapStorage) {
            Arrays.fill(mapStorage1, ' ');
        }

        // 원본 창고 데이터를 바깥 테두리를 제외한 내부에 복사합니다. # Copy the original warehouse data into the inner area.
        for (int i = 0; i < storage.length; i++) {
            for (int j = 0; j < storage[i].length(); j++) {
                mapStorage[i + 1][j + 1] = storage[i].charAt(j);
            }
        }

        // 상하좌우 이동을 위한 방향 배열을 생성합니다. # Create direction arrays for moving up, down, left, and right.
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        // 요청을 입력된 순서대로 처리합니다. # Process each request in the given order.
        for (String request : requests) {

            // 요청 길이가 1이면 지게차를 사용합니다. # Use a forklift when the request contains one character.
            if (request.length() == 1) {

                // 외부와 연결된 빈 공간을 새로 탐색하기 위해 방문 배열을 생성합니다. # Create a new visited array to explore empty spaces connected to the outside.
                boolean[][] visited = new boolean[mapStorage.length][mapStorage[0].length];
                visited[0][0] = true;

                // 외부 공간의 시작 좌표를 큐에 추가합니다. # Add the starting coordinate of the outside space to the queue.
                Queue<int[]> queue = new LinkedList<>();
                queue.offer(new int[]{0, 0});

                // 큐에 탐색할 좌표가 남아 있는 동안 BFS를 수행합니다. # Perform BFS while there are coordinates left in the queue.
                while (!queue.isEmpty()) {
                    int[] current = queue.poll();

                    int x = current[0];
                    int y = current[1];

                    // 현재 위치에서 상하좌우 네 방향을 확인합니다. # Check the four directions from the current position.
                    for (int d = 0; d < 4; d++) {
                        int nx = x + dx[d];
                        int ny = y + dy[d];

                        // 배열 범위를 벗어난 좌표는 탐색하지 않습니다. # Skip coordinates outside the array boundaries.
                        if (nx < 0 || ny < 0 ||
                                nx >= mapStorage.length || ny >= mapStorage[0].length) {
                            continue;
                        }

                        // 방문하지 않은 빈 공간이면 방문 처리하고 큐에 추가합니다. # Mark an unvisited empty space as visited and add it to the queue.
                        if (!visited[nx][ny] && mapStorage[nx][ny] == ' ') {
                            visited[nx][ny] = true;
                            queue.offer(new int[]{nx, ny});
                        }
                    }
                }

                // 이번 요청에서 제거할 컨테이너의 좌표를 저장합니다. # Store the coordinates of containers to be removed in this request.
                List<int[]> removeList = new ArrayList<>();

                // 창고 전체를 탐색하여 요청한 종류의 컨테이너를 찾습니다. # Search the entire warehouse for containers of the requested type.
                for (int j = 0; j < mapStorage.length; j++) {
                    for (int k = 0; k < mapStorage[j].length; k++) {

                        // 현재 칸의 컨테이너가 요청한 종류와 같은지 확인합니다. # Check whether the current container matches the requested type.
                        if (mapStorage[j][k] == request.charAt(0)) {

                            // 해당 컨테이너의 상하좌우 네 방향을 확인합니다. # Check the four directions around the container.
                            for (int d = 0; d < 4; d++) {
                                int nx = j + dx[d];
                                int ny = k + dy[d];

                                // 주변에 외부와 연결된 빈 공간이 있으면 제거 대상으로 저장합니다. # Add the container to the removal list if an adjacent space is connected to the outside.
                                if (visited[nx][ny]) {
                                    removeList.add(new int[]{j, k});
                                    break;
                                }
                            }
                        }
                    }
                }

                // 탐색이 끝난 후 제거 대상 컨테이너를 한꺼번에 빈 공간으로 변경합니다. # Remove all selected containers simultaneously after the search is complete.
                for (int[] position : removeList) {
                    mapStorage[position[0]][position[1]] = ' ';
                }

            } else {

                // 요청 길이가 2이면 크레인을 사용하여 창고 전체를 탐색합니다. # Use a crane and search the entire warehouse when the request contains two characters.
                for (char[] mapStorage1 : mapStorage) {
                    for (int k = 0; k < mapStorage1.length; k++) {

                        // 요청한 종류의 컨테이너를 찾으면 바로 빈 공간으로 변경합니다. # Replace every container of the requested type with an empty space.
                        if (mapStorage1[k] == request.charAt(0)) {
                            mapStorage1[k] = ' ';
                        }
                    }
                }
            }
        }

        // 모든 요청을 처리한 후 남아 있는 컨테이너의 개수를 계산합니다. # Count the remaining containers after processing all requests.
        for (char[] mapStorage1 : mapStorage) {
            for (int j = 0; j < mapStorage1.length; j++) {

                // 빈 공간이 아닌 칸은 컨테이너이므로 개수를 증가시킵니다. # Increase the count if the current cell contains a container.
                if (mapStorage1[j] != ' ') {
                    result++;
                }
            }
        }

        return result;
    }
}