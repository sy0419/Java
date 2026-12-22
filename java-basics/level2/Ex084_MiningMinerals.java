// 광물 캐기
// 마인은 곡괭이로 광산에서 광석을 캐려고 합니다. 마인은 다이아몬드 곡괭이, 철 곡괭이, 돌 곡괭이를 각각 0개에서 5개까지 가지고 있으며, 곡괭이로 광물을 캘 때는 피로도가 소모됩니다. 각 곡괭이로 광물을 캘 때의 피로도는 아래 표와 같습니다.
//
//   곡갱이\광물      다이아몬드    철    돌
// 다이아몬드 곡괭이      1         1     1
//    철 곡괭이          5         1     1
//    돌 곡괭이          25        5     1
//
// 예를 들어, 철 곡괭이는 다이아몬드를 캘 때 피로도 5가 소모되며, 철과 돌을 캘때는 피로도가 1씩 소모됩니다. 
// 각 곡괭이는 종류에 상관없이 광물 5개를 캔 후에는 더 이상 사용할 수 없습니다.
// 마인은 다음과 같은 규칙을 지키면서 최소한의 피로도로 광물을 캐려고 합니다.
// - 사용할 수 있는 곡괭이중 아무거나 하나를 선택해 광물을 캡니다.
// - 한 번 사용하기 시작한 곡괭이는 사용할 수 없을 때까지 사용합니다.
// - 광물은 주어진 순서대로만 캘 수 있습니다.
// - 광산에 있는 모든 광물을 캐거나, 더 사용할 곡괭이가 없을 때까지 광물을 캡니다.
// 즉, 곡괭이를 하나 선택해서 광물 5개를 연속으로 캐고, 다음 곡괭이를 선택해서 광물 5개를 연속으로 캐는 과정을 반복하며,
// 더 사용할 곡괭이가 없거나 광산에 있는 모든 광물을 캘 때까지 과정을 반복하면 됩니다.
// 마인이 갖고 있는 곡괭이의 개수를 나타내는 정수 배열 picks와 
// 광물들의 순서를 나타내는 문자열 배열 minerals가 매개변수로 주어질 때, 
// 마인이 작업을 끝내기까지 필요한 최소한의 피로도를 return 하는 solution 함수를 완성해주세요.

// 제한사항
// - picks는 [dia, iron, stone]과 같은 구조로 이루어져 있습니다.
//   - 0 ≤ dia, iron, stone ≤ 5
//   - dia는 다이아몬드 곡괭이의 수를 의미합니다.
//   - iron은 철 곡괭이의 수를 의미합니다.
//   - stone은 돌 곡괭이의 수를 의미합니다.
//   - 곡괭이는 최소 1개 이상 가지고 있습니다.
// - 5 ≤ minerals의 길이 ≤ 50
//   - minerals는 다음 3개의 문자열로 이루어져 있으며 각각의 의미는 다음과 같습니다.
//   - diamond : 다이아몬드
//   - iron : 철
//   - stone : 돌

// 입출력 예
//   picks                                                             minerals                                                   result
// [1, 3, 2]                     ["diamond", "diamond", "diamond", "iron", "iron", "diamond", "iron", "stone"]                      12
// [0, 1, 1]     ["diamond", "diamond", "diamond", "diamond", "diamond", "iron", "iron", "iron", "iron", "iron", "diamond"]         50

// 입출력 예 설명
// 입출력 예 #1
// 다이아몬드 곡괭이로 앞에 다섯 광물을 캐고 철 곡괭이로 남은 다이아몬드, 철, 돌을 1개씩 캐면 
// 12(1 + 1 + 1 + 1+ 1 + 5 + 1 + 1)의 피로도로 캘 수 있으며 이때가 최소값입니다.
// 입출력 예 #2
// 철 곡괭이로 다이아몬드 5개를 캐고 돌 곡괭이고 철 5개를 캐면 50의 피로도로 캘 수 있으며, 이때가 최소값입니다.

// Mining Minerals
// Miner wants to mine minerals in a mine using pickaxes. 
// The miner has 0 to 5 diamond pickaxes, iron pickaxes, and stone pickaxes, respectively. 
// Mining minerals with a pickaxe consumes fatigue. 
// The fatigue required for each pickaxe is shown in the table below.
//                         Diamond    Iron    Stone
// Diamond pickaxe             1       1       1
// Iron pickaxe                5       1       1
// Stone pickaxe              25       5       1
// For example, an iron pickaxe consumes 5 fatigue when mining a diamond, and 1 fatigue each 
// when mining iron and stone. Each pickaxe can be used to mine 5 minerals, regardless of its type, 
// and cannot be used afterward.
// The miner wants to mine minerals with the minimum amount of fatigue while following these rules.
// - Choose any one of the available pickaxes and mine minerals.
// - Once a pickaxe is selected, use it until it can no longer be used.
// - Minerals must be mined in the given order.
// - Continue mining until all minerals in the mine have been mined or there are no more pickaxes to use.
// In other words, choose one pickaxe and mine 5 consecutive minerals, 
// then choose another pickaxe and mine the next 5 consecutive minerals. 
// Repeat this process until there are no more pickaxes or all minerals in the mine have been mined.
// Given an integer array picks representing the number of pickaxes the miner has 
// and a string array minerals representing the order of minerals, 
// complete the solution function that returns the minimum fatigue required to finish the work.

// Constraints
// - picks has the structure [dia, iron, stone].
//   - 0 ≤ dia, iron, stone ≤ 5
//   - dia represents the number of diamond pickaxes.
//   - iron represents the number of iron pickaxes.
//   - stone represents the number of stone pickaxes.
//   - The miner has at least one pickaxe.
// - 5 ≤ minerals.length ≤ 50
//   - minerals consists of the following three strings:
//   - diamond : diamond
//   - iron : iron
//   - stone : stone
// Input/Output Examples
//   picks                                                             minerals                                                   result
// [1, 3, 2]                     ["diamond", "diamond", "diamond", "iron", "iron", "diamond", "iron", "stone"]                      12
// [0, 1, 1]     ["diamond", "diamond", "diamond", "diamond", "diamond", "iron", "iron", "iron", "iron", "iron", "diamond"]         50

// Example Explanation
// Example #1
// Mining the first five minerals with a diamond pickaxe and then mining the remaining diamond, iron, and stone 
// with an iron pickaxe requires 12 fatigue (1 + 1 + 1 + 1 + 1 + 5 + 1 + 1), which is the minimum.
// Example #2
// Mining five diamonds with an iron pickaxe and then mining five iron minerals 
// with a stone pickaxe requires 50 fatigue, which is the minimum.

import java.util.ArrayList;
import java.util.List;

public class Ex084_MiningMinerals {
    public static void main(String[] args) {
        System.out.println(solution(new int[]{1, 3, 2},
                new String[]{"diamond", "diamond", "diamond", "iron", "iron", "diamond", "iron", "stone"}));

        System.out.println(solution(new int[]{0, 1, 1},
                new String[]{"diamond", "diamond", "diamond", "diamond", "diamond",
                        "iron", "iron", "iron", "iron", "iron", "diamond"}));
    }

    public static int solution(int[] picks, String[] minerals) {
        // 총 피로도를 저장합니다. # Store the total fatigue.
        int totalFatigue = 0;

        // 사용할 수 있는 곡괭이의 총 개수를 계산합니다. # Calculate the total number of available pickaxes.
        int maxPicks = picks[0] + picks[1] + picks[2];

        // 광물 그룹별 곡괭이 피로도를 저장합니다. # Store pickaxe fatigue for each mineral group.
        List<int[]> fatigueList = new ArrayList<>();

        // 곡괭이 개수로 채굴할 수 있는 범위까지만 광물을 5개씩 그룹화합니다. # Group minerals into sets of five within the available pickaxe capacity.
        for (int i = 0; i < Math.min(minerals.length, maxPicks * 5); i += 5) {
            int diamondFatigue = 0;
            int ironFatigue = 0;
            int stoneFatigue = 0;

            // 현재 그룹에 속한 광물의 피로도를 계산합니다. # Calculate fatigue for minerals in the current group.
            for (int j = i; j < Math.min(i + 5, minerals.length); j++) {
                switch (minerals[j]) {
                    case "diamond" -> {
                        diamondFatigue++;
                        ironFatigue += 5;
                        stoneFatigue += 25;
                    }
                    case "iron" -> {
                        diamondFatigue++;
                        ironFatigue++;
                        stoneFatigue += 5;
                    }
                    default -> {
                        diamondFatigue++;
                        ironFatigue++;
                        stoneFatigue += 1;
                    }
                }
            }

            // 다이아몬드, 철, 돌 곡괭이 순서로 피로도를 저장합니다. # Store fatigue in diamond, iron, and stone pickaxe order.
            fatigueList.add(new int[]{diamondFatigue, ironFatigue, stoneFatigue});
        }

        // 돌 곡괭이 기준 피로도가 높은 그룹부터 정렬합니다. # Sort groups by descending stone pickaxe fatigue.
        fatigueList.sort((a, b) -> Integer.compare(b[2], a[2]));

        // 정렬된 그룹에 사용할 수 있는 곡괭이를 순서대로 배정합니다. # Assign available pickaxes to sorted groups in order.
        for (int i = 0; i < fatigueList.size(); i++) {
            int[] group = fatigueList.get(i);

            // 다이아몬드 곡괭이가 남아 있으면 사용합니다. # Use a diamond pickaxe if available.
            if (picks[0] > 0) {
                totalFatigue += group[0];
                picks[0]--;

            // 다이아몬드 곡괭이를 모두 사용했다면 철 곡괭이를 사용합니다. # Use an iron pickaxe if no diamond pickaxes remain.
            } else if (picks[0] == 0 && picks[1] > 0) {
                totalFatigue += group[1];
                picks[1]--;

            // 다이아몬드와 철 곡괭이를 모두 사용했다면 돌 곡괭이를 사용합니다. # Use a stone pickaxe if no diamond or iron pickaxes remain.
            } else if (picks[0] == 0 && picks[1] == 0 && picks[2] > 0) {
                totalFatigue += group[2];
                picks[2]--;

            // 사용할 수 있는 곡괭이가 없으면 반복을 종료합니다. # Stop when no pickaxes are available.
            } else {
                break;
            }
        }

        // 최소 피로도를 반환합니다. # Return the minimum fatigue.
        return totalFatigue;
    }
}