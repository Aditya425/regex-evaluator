import java.util.*;

public class NFAParser {
    //make all epsilon transitions and reach wherever it takes us to
    private static Set<State> epsilonClosure(Set<State> states) {
        //1 stack is created, 'stack' is for maintaining the states which can be visited from current state
        //closure set is used for adding the epsilon closure
        Stack<State> stack = new Stack<>();
        Set<State> closure = new HashSet<>(states);
        stack.addAll(states);

        while (!stack.isEmpty()) {
            //pop current state
            State s = stack.pop();
            //get all the epsilon transitions from current state
            for (State nxt : s.epsilon) {
                if (!closure.contains(nxt)) {
                    //if current state isn't present in closure then add it
                    closure.add(nxt);
                    //add the next state, so we can explore it after current state
                    stack.push(nxt);
                }
            }
        }
        return closure;
    }

    //this method finds all the transitions which can be made for a symbol c
    private static Set<State> symbolTransition(Set<State> states, char c) {
        Set<State> result = new HashSet<>();
        //loop through all states
        for (State s : states) {
            //if a state contains a transition on the current symbol, then add all those reachable states into result
            if (s.transitions.containsKey(c)) {
                result.addAll(s.transitions.get(c));
            }
        }
        return result;
    }
    //this is the main method which takes in a NFA and a input the returns true if NFA is accepting
    public static boolean parse(NFA nfa, String input) {
        //get the epsilon closure for the stare state so that we can process those states on a char input
        Set<State> current = epsilonClosure(Set.of(nfa.start));
        for (char c : input.toCharArray()) {
            //since we got the epsilon closure, now reach all the states from the eClosure on the input char.
            //after reaching those states, again make an eClosure so that we can explore those states
            current = epsilonClosure(symbolTransition(current, c));
            //after this loop ends, we basically would have all the states which are reachable from all the chars of the input
        }
        //check current set if while looping we reached the accept state of the NFA or not
        return current.stream().anyMatch(s -> s.accept);
    }

    public static String printTransitionTable(NFA nfa) {
        Set<State> visited = new HashSet<>();
        Queue<State> queue = new LinkedList<>();
        queue.add(nfa.start);
        visited.add(nfa.start);

        StringBuilder line = new StringBuilder();
        while (!queue.isEmpty()) {
            State s = queue.poll();

            // Build state label
            if (s == nfa.start) line.append("*");   // mark start state
            line.append("q").append(s.id);
            if (s.accept) line.append("(A)");
            line.append(": ");

            List<String> transitions = new ArrayList<>();

            // Normal transitions
            for (Map.Entry<Character, List<State>> entry : s.transitions.entrySet()) {
                char symbol = entry.getKey();
                for (State next : entry.getValue()) {
                    String target = "q" + next.id + (next.accept ? "(A)" : "");
                    transitions.add(symbol + "->" + target);
                    if (!visited.contains(next)) {
                        visited.add(next);
                        queue.add(next);
                    }
                }
            }

            // Epsilon transitions
            for (State next : s.epsilon) {
                String target = "q" + next.id + (next.accept ? "(A)" : "");
                transitions.add("ε->" + target);
                if (!visited.contains(next)) {
                    visited.add(next);
                    queue.add(next);
                }
            }

            // Join transitions nicely
            line.append(String.join(", ", transitions));
        }
        return line.toString();
}


}
