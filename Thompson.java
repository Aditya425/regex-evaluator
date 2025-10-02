public class Thompson {
    //this method adds a transition for a single symbol and returns a new NFA containing that transition
    //the NFA for symbol 'a' is  a
                            //qs---->qf
    //where qs and qf are start and final states
    public static NFA symbol(char c) {
        //create start and final states
        State s = new State();
        State a = new State();
        //add transition on c to state a
        s.addTransition(c, a);
        //mark 'a' as accepting
        a.accept = true;
        //return a new NFA containing these states
        return new NFA(s,a);
    }

    //performs concatenation of 2 NFAs according to thompson method
    //the method is: remove n1's final state as final state. Make n2's final state as the final state of the whole NFA. Then make an epsilon transition from n1 to n2
    public static NFA concatenation(NFA n1, NFA n2) {
        //make n1's final state as false
        n1.accept.accept = false;
        //add epsilon transition from n1's previous final state to n2's start
        n1.accept.addEpsilon(n2.start);
        //create a new NFA with n1 as initial and n2 as final state
        return new NFA(n1.start, n2.accept);
    }

    //performs union of 2 NFAs
    //the method is: make epsilon transitions to n1 and n2 and then make epsilon transitions from n1 and n2 to a final state
    public static NFA union(NFA n1, NFA n2) {
        //The start and accept states
        State start = new State();
        State accept = new State();
        //Add epsilon transition from start to n1 and n2's initial states
        start.addEpsilon(n1.start);
        start.addEpsilon(n2.start);
        //Before making accept as final state, remove the n1 and n2's final states as final state
        n1.accept.accept = false;
        n2.accept.accept = false;
        //make accept as final state by making epsilon transitions from n1 and n2's previous final states
        n1.accept.addEpsilon(accept);
        n2.accept.addEpsilon(accept);
        //make accept as final state
        accept.accept = true;
        //return a new NFA by start as initial and accept as final
        return new NFA(start, accept);
    }

    //performs a star of a NFA
    //The method is: create a new start state and accept state. From start add epsilon transition to n. Mark n's final state as non-accepting. Now add epsilon transition from n's prev final state to prev initial state. Make epsilon transition from n's prev final state to accept. Make epsilon transition from start to accept
    public static NFA kleeneStar(NFA n) {
        State start = new State();
        State accept = new State();
        //Epsilon from start to n's initial
        start.addEpsilon(n.start);
        //epsilon transition from start to accept
        start.addEpsilon(accept);
        //Mark n's final state as non-accepting
        n.accept.accept = false;
        //Make epsilon transition from n's prev final state to prev initial state
        n.accept.addEpsilon(n.start);
        //Epsilon transiton from n's prev final state to accept
        n.accept.addEpsilon(accept);
        //Make accept as final state
        accept.accept = true;
        //return new NFA containing start and accept
        return new NFA(start, accept);
    }

    //kleene's plus
    //There isn't a direct method of converting kleene's plus to NFA using Thompson's method. We can use this formula a^+ = a.a* or a concatenate kleene's star of a
    public static NFA kleenePlus(NFA n) {
        //the initial state of kleene's plus will be the current NFA itself so we need not do anything to that. we only need to generate star of current NFA and then concatenate with current NFA
        NFA nstar = kleeneStar(n);
        //Now nstar.n will be final state, n will be initial state
        NFA finalNfa = concatenation(n, nstar);
        //mark finalNfa's final state as accepting
        finalNfa.accept.accept = true;
        //now return the new finalNfa
        return finalNfa;
    }
}
