import java.util.*;
//this class contains all the transitions present in our NFA after reading the regex
public class State {
    //this id will help us in numbering the states (used for printing transition table)
    int id = 0;
    //this static variable will be independent of the class and will help us in assigning the id with a number
    private static int inc = 0;
    //this hashmap contains all the transitions from the current character
    Map<Character, List<State>> transitions = new HashMap<>();
    //this contains all epsilon transitions
    List<State> epsilon = new ArrayList<>();
    //this tells whether current state is final state or not. By default every state isn't a final state
    boolean accept = false;

    //whenever a new state is created, increment inc and assign it to id. The inc var will not get reset because it's a static var
    State() {
        this.id = inc++;
    }

    void addTransition(char c, State nextChar) {
        //if c is already there then add a transition
        if (transitions.containsKey(c) || transitions.get(c) != null) {
            transitions.get(c).add(nextChar);
        } else {
            transitions.put(c, new ArrayList<>());
            transitions.get(c).add(nextChar);
        }
    }

    //add epsilon transition to epsilon list
    void addEpsilon(State nextChar) {
        epsilon.add(nextChar);
    }

    @Override
    public String toString() {
        String res = "q"+id; //will return states like q1,q2 etc.. depending on id
        if (accept) {
            res += "(A)"; //if it's a final state then we denote it with 'q{id}(A)'
        }
        return res;
    }
}