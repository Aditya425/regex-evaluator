
//Builds an NFA from input regex

import java.util.*;

public class NFABuilder {
    //Add concatenation because for eg in input we type as 'ab' not 'a.b'
    private static String addConcatenation(String regex) {
        //use StringBuilder instead of string to reduce strings created in string pool
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < regex.length(); i++) {
            //the current char
            char c1 = regex.charAt(i);
            res.append(c1);
            if (i+1 < regex.length()) {
                char c2 = regex.charAt(i+1);
                //only put . if we're not before or after paranthesis. Also don't put a dot if we're before or after an operator
                if (c1 != '(' && c2 != ')' && c2 != '|' && c1 != '|' && c2 != '*' && c2 != '+')
                    res.append('.');
            }
        }
        return res.toString();
    }

    // Precedence of operators
    private static int precedence(char c) {
        switch (c) {
            case '*':
            case '+':
                return 3;
            case '.':
                return 2;
            case '|':
                return 1;
            default:
                return 0;
        }
}

    //convert to postfix to handle regex with precendence using Shunting Yard algo
    private static String postfix(String regex) {
        StringBuilder output = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        for (char c : regex.toCharArray()) {
            switch (c) {
                //( is lowest priority
                case '(': {
                    stack.push(c);
                    break;
                }
                //) is high priority so insert it only when there is a low priority char like (
                case ')': {
                    while (!stack.isEmpty() && stack.peek() != '(') {
                        output.append(stack.pop());
                    }
                    stack.pop(); // remove '('
                    break;
                }
                //for all the cases of *,|,+ or ., the code is same. A high priority ele can only be inserted onto a low priority ele, vice versa can't happen
                case '*':
                case '|':
                case '.':
                case '+':
                    // pop higher or equal precedence operators
                    while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(c)) {
                        output.append(stack.pop());
                    }
                    stack.push(c);
                    break;

                default:
                    output.append(c);
            }
        }
        //insert remaining stack elements onto output
        while (!stack.isEmpty()) 
            output.append(stack.pop());
        return output.toString();
    }

    //this is the main method to convert regex to an NFA using Thompson's method
    public static NFA buildNFA(String regex) {
        String dotString = addConcatenation(regex);
        String postfix = postfix(dotString);
        Stack<NFA> stack = new Stack<>();
        //the method works like this: for a symbol, it creates a nfa and adds it to list. For . where we need two nfas, we remove the last 2 nfas from the list. for * and +, just remove the last nfa.
        for (char c : postfix.toCharArray()) {
            switch (c) {
                case '*':
                    stack.push(Thompson.kleeneStar(stack.pop()));
                    break;

                case '.': {
                    NFA n2 = stack.pop();
                    NFA n1 = stack.pop();
                    stack.push(Thompson.concatenation(n1, n2));
                    break;
                }

                case '|': {
                    NFA n2 = stack.pop();
                    NFA n1 = stack.pop();
                    stack.push(Thompson.union(n1, n2));
                    break;
                }

                case '+':
                    stack.push(Thompson.kleenePlus(stack.pop()));
                    break;

                default:
                    stack.push(Thompson.symbol(c));
                    break;
            }
    }
        return stack.pop();
    }
}