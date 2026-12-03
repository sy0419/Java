// 수식 최대화
// IT 벤처 회사를 운영하고 있는 라이언은 매년 사내 해커톤 대회를 개최하여 우승자에게 상금을 지급합니다.
// 이번 대회에서는 우승자에게 지급되는 상금을 이전 대회와는 다른 방식으로 결정하려고 합니다.
// 참가자들에게는 숫자와 3가지 연산자(+, -, *)로 이루어진 수식이 전달됩니다.
// 참가자의 미션은 수식에 포함된 연산자의 우선순위를 자유롭게 재정의하여 만들 수 있는 가장 큰 숫자를 제출하는 것입니다.
// 단, 같은 순위의 연산자는 없어야 합니다.
// 즉, + > - > * 또는 - > * > +처럼 연산자마다 서로 다른 우선순위를 부여해야 합니다.
// 연산자가 2개라면 가능한 우선순위 조합은 2! = 2가지이고,
// 연산자가 3개라면 가능한 우선순위 조합은 3! = 6가지입니다.
// 계산 결과가 음수라면 절댓값으로 변환하여 제출합니다.
// 가장 큰 숫자를 제출한 참가자가 우승하며, 제출한 숫자를 상금으로 받습니다.
// 예를 들어 다음과 같은 수식이 주어집니다.
// "100-200*300-500+20"
// 일반적인 연산자 우선순위에서는 곱하기가 더하기와 빼기보다 우선순위가 높습니다.
// 하지만 대회 규칙에 따라 연산자 우선순위를 자유롭게 변경할 수 있습니다.
// + > - > * 로 우선순위를 정하면 계산 결과는 22,000입니다.
// 반면 * > + > - 로 우선순위를 정하면 계산 결과는 -60,420입니다.
// 음수는 절댓값으로 변환하므로 최종 상금은 60,420입니다.
// 참가자에게 주어진 연산 수식이 담긴 문자열 expression이 매개변수로 주어집니다.
// 연산자 우선순위를 자유롭게 정했을 때 받을 수 있는 가장 큰 상금 금액을 반환하도록
// solution 함수를 완성해주세요.

// 제한사항
// - expression은 길이가 3 이상 100 이하인 문자열입니다.
// - expression은 공백과 괄호 없이 숫자와 3가지 연산자(+, -, *)만으로 이루어집니다.
// - expression은 올바른 중위표기법으로 표현된 수식입니다.
// - 피연산자는 0 이상 999 이하의 숫자입니다.
// - 999를 초과하는 피연산자는 주어지지 않습니다.
// - 음수인 피연산자는 주어지지 않습니다.
// - expression에는 적어도 1개 이상의 연산자가 포함되어 있습니다.
// - 연산자 우선순위를 어떻게 적용하더라도 중간 계산값과 최종 결과의 절댓값은 2^63 - 1 이하입니다.
// - 같은 연산자끼리는 앞에 있는 것의 우선순위가 더 높습니다.

// 입출력 예시
// expression             result
// "100-200*300-500+20"    60420
// "50*6-3*2"                300

// 입출력 예 설명
// 예제 1
// * > + > - 로 연산자 우선순위를 정했을 때 가장 큰 절댓값을 얻을 수 있습니다.
// 계산 과정은 다음과 같습니다.
// 100-200*300-500+20
// = 100-(200*300)-500+20
// = 100-60000-(500+20)
// = (100-60000)-520
// = -60420
// 따라서 상금은 |-60420| = 60420입니다.
// 예제 2
// - > * 로 연산자 우선순위를 정했을 때 가장 큰 절댓값을 얻을 수 있습니다.
// + 연산자는 수식에 없으므로 고려하지 않습니다.
// 계산 과정은 다음과 같습니다.
// 50*6-3*2
// = 50*(6-3)*2
// = (50*3)*2
// = 300
// 따라서 상금은 300입니다.

// English Translation
// Expression Maximization
// Ryan runs an IT venture company and holds an annual in-house hackathon.
// The winner receives prize money.
// This year, the prize money will be determined differently from previous competitions.
// Each participant receives an arithmetic expression consisting of numbers
// and three operators: +, -, and *.
// The participant must redefine the precedence of the operators
// to obtain the largest possible number.
// However, every operator must have a different precedence.
// For example, + > - > * or - > * > + are valid precedence orders.
// If an expression contains two different operators, there are 2! = 2 possible orders.
// If it contains all three operators, there are 3! = 6 possible orders.
// If the calculated result is negative, its absolute value is submitted.
// The participant who submits the largest absolute value wins the prize.
// For example, consider the following expression:
// "100-200*300-500+20"
// Under normal arithmetic rules, multiplication has higher precedence
// than addition and subtraction.
// However, the competition allows participants to change the operator precedence.
// If the precedence is + > - > *, the result is 22,000.
// If the precedence is * > + > -, the result is -60,420.
// Since the absolute value is submitted, the prize money is 60,420.
// Given a string expression containing the arithmetic expression,
// complete the solution function to return the largest possible prize money.

// Constraints
// - expression is a string with a length between 3 and 100.
// - expression contains only numbers and the three operators (+, -, *).
// - expression is a valid infix expression without spaces or parentheses.
// - Each operand is an integer between 0 and 999.
// - No operand exceeds 999.
// - Negative operands are not given.
// - expression contains at least one operator.
// - The absolute values of all intermediate and final results are at most 2^63 - 1.
// - When the same operator appears multiple times, the earlier occurrence has higher precedence.

// Input/Output Examples
// expression             result
// "100-200*300-500+20"    60420
// "50*6-3*2"                300

// Example Explanations
// Example 1
// The precedence order * > + > - produces the largest absolute value.
// The calculation proceeds as follows:
// 100-200*300-500+20
// = 100-(200*300)-500+20
// = 100-60000-(500+20)
// = (100-60000)-520
// = -60420
// Therefore, the prize money is |-60420| = 60420.
// Example 2
// The precedence order - > * produces the largest absolute value.
// The + operator does not appear in the expression, so it does not need to be considered.
// The calculation proceeds as follows:
// 50*6-3*2
// = 50*(6-3)*2
// = (50*3)*2
// = 300
// Therefore, the prize money is 300.

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Ex078_ExpressionMaximization {
    public static void main(String[] args) {
        System.out.println(solution("100-200*300-500+20"));
        System.out.println(solution("50*6-3*2"));
    }

    public static long solution(String expression) {
        // 수식에 등장하는 연산자를 중복 없이 저장 # Store unique operators in the expression
        Set<Character> operators = new HashSet<>();

        // 수식을 순회하며 연산자를 찾음 # Iterate through the expression to find operators
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            if (ch == '-' || ch == '+' || ch == '*') {
                operators.add(ch);
            }
        }

        // 연산자 목록과 순열 탐색에 필요한 자료구조를 생성 # Create data structures for permutation generation
        List<Character> operatorList = new ArrayList<>(operators);
        boolean[] visited = new boolean[operatorList.size()];
        List<Character> priority = new ArrayList<>();

        // 가능한 모든 연산자 우선순위를 탐색 # Explore all possible operator precedence orders
        long max = permutation(expression, operatorList, visited, priority, 0);

        return max;
    }

    public static long permutation(String expression, List<Character> operatorList, boolean[] visited, List<Character> priority, int depth) {
        // 모든 연산자의 우선순위가 정해지면 수식을 계산 # Calculate the expression when all operator priorities are assigned
        if (depth == operatorList.size()) {
            long result = calculate(expression, priority);
            return Math.abs(result);
        }

        long max = 0;

        // 아직 선택하지 않은 연산자를 우선순위에 추가 # Add an operator that has not been selected yet
        for (int i = 0; i < operatorList.size(); i++) {
            if (!visited[i]) {
                visited[i] = true;
                priority.add(operatorList.get(i));

                // 다음 우선순위를 정하기 위해 재귀 호출 # Recursively determine the next priority
                long result = permutation(expression, operatorList, visited, priority, depth + 1);
                max = Math.max(max, result);

                // 다음 순열을 위해 선택 상태를 되돌림 # Restore the selection state for the next permutation
                visited[i] = false;
                priority.remove(priority.size() - 1);
            }
        }

        return max;
    }

    public static long calculate(String expression, List<Character> priority) {
        List<Long> numbers = new ArrayList<>();
        List<Character> ops = new ArrayList<>();
        long number = 0;

        // 수식에서 숫자와 연산자를 분리 # Separate numbers and operators from the expression
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            if (Character.isDigit(ch)) {
                // 여러 자리 숫자를 하나의 숫자로 만듦 # Build a multi-digit number
                number = number * 10 + (ch - '0');
            } else {
                numbers.add(number);
                ops.add(ch);
                number = 0;
            }
        }

        // 마지막 숫자를 저장 # Store the last number
        numbers.add(number);

        // 계산 과정에서 원본 목록이 변경되지 않도록 복사 # Copy the lists to preserve the original data
        List<Long> copyNumbers = new ArrayList<>(numbers);
        List<Character> copyOps = new ArrayList<>(ops);

        // 정해진 우선순위 순서대로 연산 수행 # Perform operations in the specified precedence order
        for (int i = 0; i < priority.size(); i++) {
            char op = priority.get(i);

            for (int j = 0; j < copyOps.size(); j++) {
                if (copyOps.get(j) == op) {
                    long left = copyNumbers.get(j);
                    long right = copyNumbers.get(j + 1);

                    long result = 0;

                    // 연산자에 맞는 계산 수행 # Perform the calculation for the current operator
                    switch (op) {
                        case '+' -> result = left + right;
                        case '-' -> result = left - right;
                        case '*' -> result = left * right;
                    }

                    // 계산 결과를 저장하고 사용한 숫자와 연산자를 제거 # Store the result and remove the used number and operator
                    copyNumbers.set(j, result);
                    copyNumbers.remove(j + 1);
                    copyOps.remove(j);

                    // 요소가 삭제되어 인덱스가 당겨졌으므로 다시 확인 # Recheck the index because the elements have shifted after removal
                    j--;
                }
            }
        }

        return copyNumbers.get(0);
    }
}