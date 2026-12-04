// 괄호 변환
// 카카오에 신입 개발자로 입사한 "콘"은 선배 개발자로부터 개발역량 강화를 위해
// 다른 개발자가 작성한 소스 코드를 분석하여 문제점을 발견하고 수정하라는 업무 과제를 받았습니다.
// 소스를 컴파일하여 로그를 보니 대부분 소스 코드 내 작성된 괄호가
// 개수는 맞지만 짝이 맞지 않은 형태로 작성되어 오류가 나는 것을 알게 되었습니다.
// 수정해야 할 소스 파일이 너무 많아서 고민하던 "콘"은
// 소스 코드에 작성된 모든 괄호를 뽑아서 올바른 순서대로 배치된 괄호 문자열을
// 알려주는 프로그램을 개발하려고 합니다.

// 용어의 정의
// '('와 ')'로만 이루어진 문자열이 있을 경우,
// '('의 개수와 ')'의 개수가 같다면 이를 "균형잡힌 괄호 문자열"이라고 합니다.
// 그리고 괄호의 짝도 모두 맞을 경우에는 이를 "올바른 괄호 문자열"이라고 합니다.
//
// 예를 들어, "(()))("는 균형잡힌 괄호 문자열이지만 올바른 괄호 문자열은 아닙니다.
// 반면에 "(())()"는 균형잡힌 괄호 문자열이면서 동시에 올바른 괄호 문자열입니다.
// 균형잡힌 괄호 문자열 w를 올바른 괄호 문자열로 변환하는 과정
// 1. 입력이 빈 문자열인 경우, 빈 문자열을 반환합니다.
// 2. 문자열 w를 두 균형잡힌 괄호 문자열 u, v로 분리합니다.
//    단, u는 균형잡힌 괄호 문자열로 더 이상 분리할 수 없어야 하며,
//    v는 빈 문자열이 될 수 있습니다.
// 3. 문자열 u가 올바른 괄호 문자열이라면,
//    문자열 v에 대해 1단계부터 다시 수행합니다.
//    3-1. 수행한 결과 문자열을 u에 이어 붙인 후 반환합니다.
// 4. 문자열 u가 올바른 괄호 문자열이 아니라면 다음 과정을 수행합니다.
//    4-1. 빈 문자열에 첫 번째 문자로 '('를 붙입니다.
//    4-2. 문자열 v에 대해 1단계부터 재귀적으로 수행한 결과를 이어 붙입니다.
//    4-3. ')'를 다시 붙입니다.
//    4-4. u의 첫 번째와 마지막 문자를 제거하고,
//         나머지 문자열의 괄호 방향을 뒤집어서 뒤에 붙입니다.
//    4-5. 생성된 문자열을 반환합니다.
// 균형잡힌 괄호 문자열 p가 매개변수로 주어집니다.
// 주어진 알고리즘을 수행하여 올바른 괄호 문자열로 변환한 결과를 반환하도록
// solution 함수를 완성해주세요.

// 제한사항
// - p는 '('와 ')'로만 이루어진 문자열입니다.
// - p의 길이는 2 이상 1,000 이하인 짝수입니다.
// - 문자열 p를 이루는 '('와 ')'의 개수는 항상 같습니다.
// - p가 이미 올바른 괄호 문자열이라면 그대로 반환하면 됩니다.

// 입출력 예시
//     p           result
// "(()())()"    "(()())()"
//    ")("          "()"
// "()))((()"    "()(())()"

// 입출력 예 설명
// 예제 1
// 이미 올바른 괄호 문자열이므로 그대로 반환합니다.
// 예제 2
// u와 v로 분리합니다.
// u = ")("
// v = ""
// u가 올바른 괄호 문자열이 아니므로 다음 과정을 수행합니다.
// v에 대해 재귀적으로 수행하면 빈 문자열이 반환됩니다.
// u의 첫 번째와 마지막 문자를 제거하고,
// 남은 문자열의 괄호 방향을 뒤집으면 빈 문자열이 됩니다.
// 최종 문자열은 다음과 같습니다.
// "(" + "" + ")" + ""
// 따라서 결과는 "()"입니다.
// 예제 3
// 처음 문자열을 다음과 같이 분리합니다.
// u = "()"
// v = "))( (()" 
// u가 올바른 괄호 문자열이므로 그대로 두고,
// v에 대해 재귀적으로 수행합니다.
// 다시 u와 v로 분리합니다.
// u = "))(("
// v = "()"
// u가 올바른 괄호 문자열이 아니므로 다음 과정을 수행합니다.
// v에 대해 재귀적으로 수행하면 "()"이 반환됩니다.
// u의 첫 번째와 마지막 문자를 제거하고,
// 남은 문자열의 괄호 방향을 뒤집으면 "()"이 됩니다.
// 최종 문자열은 다음과 같습니다.
// "(" + "()" + ")" + "()"
// 따라서 "(())()"를 반환합니다.
// 처음에 그대로 둔 u와 이어 붙이면 다음과 같습니다.
// "()" + "(())()" = "()(())()"
// 따라서 결과는 "()(())()"입니다.

// English Translation
// Parentheses Conversion
// "Con" has joined Kakao as a new developer.
// A senior developer assigns Con a task to analyze source code written by other developers,
// identify problems, and fix them to improve development skills.
// After compiling the source code and checking the logs,
// Con discovers that many errors are caused by parentheses
// that have the correct number of opening and closing parentheses
// but are not correctly matched.
// Since there are too many source files to fix manually,
// Con decides to develop a program that extracts all parentheses
// and rearranges them into a correctly ordered parentheses string.

// Definitions
// A string consisting only of '(' and ')' is called a "balanced parentheses string"
// if the number of '(' characters is equal to the number of ')' characters.
// If all parentheses are also correctly matched,
// the string is called a "correct parentheses string".
// For example, "(()))(" is balanced but not correct.
// On the other hand, "(())()" is both balanced and correct.

// Conversion Process
// A balanced parentheses string w can be converted into a correct parentheses string
// by following these steps:
// 1. If the input is an empty string, return an empty string.
// 2. Split the string w into two balanced parentheses strings u and v.
//    u must be the smallest possible non-empty balanced parentheses string,
//    and v may be an empty string.
// 3. If u is a correct parentheses string,
//    recursively process v starting from step 1.
//    3-1. Append the resulting string to u and return it.
// 4. If u is not a correct parentheses string, perform the following steps.
//    4-1. Start with an empty string and append '(' as the first character.
//    4-2. Recursively process v starting from step 1 and append the result.
//    4-3. Append ')'.
//    4-4. Remove the first and last characters of u,
//         reverse the direction of the remaining parentheses,
//         and append them to the end.
//    4-5. Return the resulting string.
// Given a balanced parentheses string p,
// complete the solution function to convert it into a correct parentheses string
// by following the given algorithm and return the result.

// Constraints
// - p consists only of '(' and ')'.
// - The length of p is an even number between 2 and 1,000.
// - The number of '(' characters is always equal to the number of ')' characters.
// - If p is already a correct parentheses string, return it unchanged.

// Input/Output Examples
//     p           result
// "(()())()"    "(()())()"
//    ")("          "()"
// "()))((()"    "()(())()"

// Example Explanations
// Example 1
// The input is already a correct parentheses string.
// Therefore, return it unchanged.
// Example 2
// Split the string into u and v.
// u = ")("
// v = ""
// Since u is not a correct parentheses string,
// process it using step 4.
// Recursively processing v returns an empty string.
// Remove the first and last characters of u.
// Reversing the remaining parentheses also produces an empty string.
// The resulting string is:
// "(" + "" + ")" + ""
// Therefore, the answer is "()".
// Example 3
// First, split the string into u and v.
// u = "()"
// v = "))( (()"
// Since u is a correct parentheses string,
// keep it unchanged and recursively process v.
// Split v again into u and v.
// u = "))(("
// v = "()"

// Since u is not a correct parentheses string,
// process it using step 4.
// Recursively processing v returns "()".
// Remove the first and last characters of u.
// Reverse the direction of the remaining parentheses to obtain "()".
//
// The resulting string is:
// "(" + "()" + ")" + "()"
// Therefore, the result is "(())()".
//
// Append this result to the first u that was kept unchanged.
// "()" + "(())()" = "()(())()"
// Therefore, the final answer is "()(())()".

public class Ex079_ParenthesesConversion {
    public static void main(String[] args) {
        System.out.println(solution("(()())()"));
        System.out.println(solution(")("));
        System.out.println(solution("()))((()"));
    }

    // 균형잡힌 괄호 문자열을 올바른 괄호 문자열로 변환합니다. # Converts a balanced parentheses string into a correct parentheses string.
    public static String solution(String p) {
        return convert(p);
    }

    // 주어진 문자열을 u와 v로 분리하고 재귀적으로 변환합니다. # Splits the given string into u and v, then converts them recursively.
    private static String convert(String w) {
        // 입력이 빈 문자열이면 빈 문자열을 반환합니다. # Returns an empty string if the input is empty.
        if (w.isEmpty()) {
            return "";
        }

        int openCount = 0;
        int closeCount = 0;
        boolean isCorrect = true;
        StringBuilder sb = new StringBuilder();

        // 괄호 개수를 세면서 가장 짧은 균형잡힌 문자열 u를 찾습니다. # Counts parentheses to find the shortest balanced substring u.
        for (int i = 0; i < w.length(); i++) {
            char ch = w.charAt(i);

            if (ch == '(') {
                openCount++;
                sb.append(ch);
            } else {
                closeCount++;
                sb.append(ch);
            }

            // 닫는 괄호가 여는 괄호보다 많아지면 올바른 괄호 문자열이 아닙니다. # Marks the string as incorrect if closing parentheses outnumber opening parentheses.
            if (closeCount > openCount) {
                isCorrect = false;
            }

            // 여는 괄호와 닫는 괄호의 개수가 같아지면 u와 v로 분리합니다. # Splits the string into u and v when the counts become equal.
            if (openCount == closeCount) {
                String u = sb.toString();
                String v = w.substring(i + 1);

                // u가 올바른 괄호 문자열이면 변환한 v를 이어 붙입니다. # If u is correct, appends the recursively converted v.
                if (isCorrect) {
                    return u + convert(v);
                } else {
                    StringBuilder result = new StringBuilder();

                    // 새로운 문자열에 여는 괄호를 추가합니다. # Appends an opening parenthesis to the new string.
                    result.append("(");

                    // v를 재귀적으로 변환하여 추가합니다. # Recursively converts v and appends the result.
                    result.append(convert(v));

                    // 닫는 괄호를 추가합니다. # Appends a closing parenthesis.
                    result.append(")");

                    // u의 첫 번째 문자와 마지막 문자를 제거합니다. # Removes the first and last characters of u.
                    u = u.substring(1, u.length() - 1);

                    // 남은 괄호의 방향을 각각 반대로 바꿉니다. # Reverses the direction of each remaining parenthesis.
                    for (int j = 0; j < u.length(); j++) {
                        char chU = u.charAt(j);

                        if (chU == '(') {
                            result.append(')');
                        } else {
                            result.append('(');
                        }
                    }

                    // 변환이 완료된 문자열을 반환합니다. # Returns the converted string.
                    return result.toString();
                }
            }
        }

        return "";
    }
}