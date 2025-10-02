import java.util.Scanner;

public class RegexEngine {
    public static void main(String[] args) {
        //args array contains all command line arguments which you enter
        boolean verbose = false;
        //loop through args to check if '-v' is given from command line and make the verbose flag true
        for (String arg : args) {
            if (arg.equals("-v")) {
                verbose = true;
                break;
            }
        }
        Scanner scanner = new Scanner(System.in);
        String regex = scanner.nextLine();
        if (!isBalanced(regex)) {
            //wrong regex, exit with code 1
            System.out.println("Wrong regex");
            scanner.close();
            System.exit(1);
        }
        NFA nfa = null;
        try {
            nfa = NFABuilder.buildNFA(regex);
        } catch (Exception e) {
            System.out.println("Wrong regex");
            scanner.close();
            System.exit(1);
        }
        if (verbose) {
            String transitionTable = NFAParser.printTransitionTable(nfa);
            System.out.println(transitionTable);
            //storing the input so that we can process it together as the user input comes
            String input = "";
            while (true) {
                try {
                    nfa = NFABuilder.buildNFA(regex);
                    //if temp is empty then reset the input
                    String temp = scanner.nextLine();
                    if (temp.isBlank()) {
                        input = "";
                        System.out.println(NFAParser.parse(nfa, input));
                    } else {
                        //if not then concatenate with input and parse it as whole
                        input += temp;
                        System.out.println(NFAParser.parse(nfa, input));
                    }
                } catch (Exception e) {
                    System.out.println("Wrong input");
                    scanner.close();
                    System.exit(1);
                    break;
                }
            }
        } else {
            //normal mode
            while (true) {
                //use try-catch for catching wrong regex
                try {
                    nfa = NFABuilder.buildNFA(regex);
                    String input = scanner.nextLine();
                    boolean output = NFAParser.parse(nfa, input);
                    System.out.println(output);
                } catch (Exception e) {
                    System.out.println("Wrong input");
                    scanner.close();
                    System.exit(1);
                    break;
                }
            }
        }
    }
    //code to check if paranthesis is balanced
    private static boolean isBalanced(String regex) {
        int balanced = 0;
        //for every '(' we'll increment balanced, for every ')' we'll decrement balanced. At the end balanced must be 0, if it's not then regex is invalid
        for (char c : regex.toCharArray()) {
            if (c == '(') {
                balanced++;
            } else if (c == ')') {
                balanced--;
            }
            //our program only allows single opening and closing paranthesis. If there are more than one then balanced will be more than 1 or less than 0. In that case return false
            if (balanced > 1 || balanced < 0) {
                return false;
            }
        }
        return balanced == 0;
    }
}