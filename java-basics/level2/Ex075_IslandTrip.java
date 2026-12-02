 // 무인도 여행
 // 메리는 여름을 맞아 무인도로 여행을 가기 위해 지도를 보고 있습니다. 지도에는 바다와 무인도들에 대한 정보가 표시돼 있습니다.
 // 지도는 1 x 1크기의 사각형들로 이루어진 직사각형 격자 형태이며, 격자의 각 칸에는 'X' 또는 1에서 9 사이의 자연수가 적혀있습니다.
 // 지도의 각 칸에 적힌 숫자는 식량을 나타내며, 'X'는 바다를 나타냅니다.
 // 이때, 상, 하, 좌, 우로 연결되는 땅들은 하나의 무인도를 이룹니다.
 // 지도의 각 칸에 적힌 숫자는 식량을 나타내는데, 상, 하, 좌, 우로 연결되는 칸에 적힌 숫자를 모두 합한 값은 해당 무인도에서 최대 며칠동안 머무를 수 있는지를 나타냅니다.
 // 어떤 섬으로 놀러 갈지 못 정한 메리는 우선 각 섬에서 최대 며칠씩 머무를 수 있는지 알아본 후 놀러갈 섬을 결정하려 합니다.
 // 지도를 나타내는 문자열 배열 maps가 매개변수로 주어질 때, 각 섬에서 최대 며칠씩 머무를 수 있는지 배열에 오름차순으로 담아 return 하는 solution 함수를 완성해주세요.
 // 만약 지낼 수 있는 무인도가 없다면 -1을 배열에 담아 return 해주세요.
 
 // 제한사항
 // - 3 <= maps의 길이 <= 100
 // - 3 <= maps[i]의 길이 <= 100
 // - maps[i]는 'X' 또는 1과 9 사이의 자연수로 이루어진 문자열입니다.
 // - 지도는 직사각형 형태입니다.
 
 // 입출력 예
 //              maps                            result
 // ["X591X","X1X5X","X231X","1XXX1"]          [1, 1, 27]
 //      ["XXX","XXX","XXX"]                      [-1]
 
 // 입출력 예 설명
 // 예제 1
 // 위 문자열은 다음과 같은 지도를 나타냅니다.
 // 연결된 땅들의 값을 합치면 다음과 같으며, 이를 오름차순으로 정렬하면 [1, 1, 27]이 됩니다.
 // 예제 2
 // 위 문자열은 다음과 같은 지도를 나타냅니다.
 // 섬이 존재하지 않기 때문에 -1을 배열에 담아 반환합니다.
 
 // Island Trip
 // Mary is looking at a map to plan a trip to a deserted island during the summer.
 // The map contains information about the sea and deserted islands.
 // The map is a rectangular grid made up of 1 x 1 squares.
 // Each cell contains either 'X' or a natural number between 1 and 9.
 // 'X' represents the sea, and a number represents land on an island.
 // Land cells connected vertically or horizontally belong to the same island.
 // The number in each cell represents the amount of food available.
 // The sum of the numbers in all connected land cells indicates the maximum number of days Mary can stay on that island.
 // Mary wants to find out how many days she can stay on each island before deciding which island to visit.
 // Given a string array maps representing the map, complete the solution function
 // to return an array containing the maximum number of days Mary can stay on each island,
 // sorted in ascending order.
 // If there are no islands where she can stay, return an array containing -1.
 
 // Constraints
 // - 3 <= maps.length <= 100
 // - 3 <= maps[i].length <= 100
 // - Each maps[i] consists of 'X' or natural numbers between 1 and 9.
 // - The map is rectangular.
 
 // Input/Output Examples
 //              maps                            result
 // ["X591X","X1X5X","X231X","1XXX1"]          [1, 1, 27]
 //      ["XXX","XXX","XXX"]                      [-1]
 // Example Explanation
 // Example 1
 // The given strings represent the map shown in the problem.
 // The sum of the numbers in each connected island is [1, 1, 27].
 // After sorting in ascending order, the result is [1, 1, 27].
 // Example 2
 // The given strings represent a map with no islands.
 // Therefore, return an array containing -1.


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Ex075_IslandTrip {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(solution(new String[]{"X591X", "X1X5X", "X231X", "1XXX1"})));
        System.out.println(Arrays.toString(solution(new String[]{"XXX", "XXX", "XXX"})));
    }

    public static int[] solution(String[] maps) {
        // 방문 여부를 기록할 2차원 배열을 생성한다. # Create a 2D array to track visited cells.
        boolean[][] visited = new boolean[maps.length][maps[0].length()];

        // 각 섬의 최대 체류 일수를 저장할 리스트를 생성한다. # Create a list to store the maximum stay days for each island.
        ArrayList<Integer> resultArr = new ArrayList<>();

        // 지도의 모든 행과 열을 순회한다. # Iterate through every row and column of the map.
        for (int i = 0; i < maps.length; i++) {
            for (int j = 0; j < maps[i].length(); j++) {

                // 현재 위치가 땅이고 아직 방문하지 않았다면 새로운 섬의 탐색을 시작한다. # Start exploring a new island if the current cell is land and unvisited.
                if (maps[i].charAt(j) != 'X' && !visited[i][j]) {

                    // 현재 섬에 연결된 모든 땅의 식량 합계를 구한다. # Calculate the total food on all connected land cells of the current island.
                    int days = mapsSearch(maps, i, j, visited);

                    // 현재 섬의 체류 가능 일수를 리스트에 추가한다. # Add the maximum stay days of the current island to the list.
                    resultArr.add(days);
                }
            }
        }

        // 탐색한 섬이 없다면 -1을 담은 배열을 반환한다. # Return an array containing -1 if no island is found.
        if (resultArr.isEmpty()) {
            return new int[]{-1};
        }

        // 각 섬의 체류 가능 일수를 오름차순으로 정렬한다. # Sort the maximum stay days of all islands in ascending order.
        Collections.sort(resultArr);

        // 리스트의 크기만큼 정수 배열을 생성한다. # Create an integer array with the same size as the list.
        int[] result = new int[resultArr.size()];

        // 리스트의 값을 정수 배열에 복사한다. # Copy the list elements into the integer array.
        for (int i = 0; i < resultArr.size(); i++) {
            result[i] = resultArr.get(i);
        }

        // 정렬된 섬별 체류 가능 일수 배열을 반환한다. # Return the sorted array of maximum stay days for each island.
        return result;
    }

    public static int mapsSearch(String[] maps, int i, int j, boolean[][] visited) {
        // 현재 위치의 문자를 정수로 변환한다. # Convert the character at the current position into an integer.
        int currentLocation = Character.getNumericValue(maps[i].charAt(j));

        // 현재 위치를 방문 처리한다. # Mark the current cell as visited.
        visited[i][j] = true;

        // 현재 위치의 식량을 섬의 총 식량에 초기값으로 저장한다. # Initialize the island's total food with the current cell's food.
        int totalDays = currentLocation;

        // 상하좌우 이동을 위한 행과 열의 변화량을 정의한다. # Define row and column offsets for moving up, down, left, and right.
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        // 네 방향을 차례대로 탐색한다. # Explore the four directions one by one.
        for (int k = 0; k < 4; k++) {

            // 이동할 위치의 행과 열을 계산한다. # Calculate the row and column of the next position.
            int nr = i + dr[k];
            int nc = j + dc[k];

            // 이동할 위치가 지도 범위 안에 있는지 확인한다. # Check whether the next position is within the map boundaries.
            if (nr >= 0 && nr < maps.length && nc >= 0 && nc < maps[0].length()) {

                // 이동할 위치가 바다가 아니고 아직 방문하지 않았는지 확인한다. # Check whether the next position is land and has not been visited.
                if (maps[nr].charAt(nc) != 'X' && !visited[nr][nc]) {

                    // 새로운 위치에서 재귀 탐색을 실행하고 반환된 식량 합계를 누적한다. # Recursively explore the new position and add its returned food total.
                    totalDays += mapsSearch(maps, nr, nc, visited);
                }
            }
        }

        // 현재 위치와 연결된 모든 땅의 식량 합계를 반환한다. # Return the total food from all connected land cells.
        return totalDays;
    }
}