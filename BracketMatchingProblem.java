import java.util.Stack;

public class BracketMatchingProblem {

    public boolean checkBracket(String bracket){

        Stack<Character> stack = new Stack<>();

        char[] charArray = bracket.toCharArray();

        for(char c: charArray){

            if(c == '[' || c == '{' || c == '('){
                stack.push(c);
            }
            else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((c == ']' && top != '[') || (c == '}' && top != '{') || (c == ')' && top != '(')) {
                    return false;
                }
            }


        }
              return stack.isEmpty();
    }

    public static void main(String[] args) {

        BracketMatchingProblem bp = new BracketMatchingProblem();
        System.out.println("Bracket matching is: "+bp.checkBracket("(){}[]"));

    }
}
