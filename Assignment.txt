You’ll be given a regular expression and an input. You’ve to check whether the regex matches the input or not. To evaluate, you must use finite state automata (FSA) like DFA (deterministic finite automata), NFA (non deterministic finite automata), ε-NFA (epsilon non deterministic finite automata).
Basic steps to do this:
1. Convert regex to NFA using the method called Thompson's construction
2. Run the input string on the NFA
3. check if the input state ends in an accepting state in the NFA

Thompson's construction:
Thompson's construction is a straightforward method for converting regex to NFA. It basically defines the NFA for four operations which are alternation (union), concatenation, kleene's star and kleene's plus. After drawing this for individual operations in the regex, you just have to connect it using the concatenation

Thompson's construction in java:
1. first define classes called State and NFA. The State class contains all the transitions and the NFA class contains the initial and final state.
2. Define a class called Thompson. This class contains methodology to make a transition for each of the operations (eg: alternation, concatenation etc)
3. Create a class called NFABuilder. This class contains the following methods:
    a. method for adding concatenation operator into the input regex string. While inputting we do it like this "ab|c+" which actually should be interpreted as "a.b|c+". This method does that
    b. We convert the input regex to postfix expression. This is done so that we can know the predence of each operator and also know what to do with current operands. Eg: (a|b)*.a.b.b, it's very difficult to parse this as we won't know what to do with 'a' after reading it and also we won't know whether to do * on b or both a and b. Instead we write it in postfix: ab|*a.b.b., now it's simple i.e read 'a' (cuz it's an operand), read 'b' (operand), do | with a and b (it's an operator). We use the algorithm "shunting yard" (algo used for converting infix to postfix)
    c. Build an NFA from the postfix expression discussed in point b.
4. Create a class called NFAParser which will parse through a given nfa and return whether a given input string passes through the nfa or not. It contains the following methods:
    a. epsilonClosure(List<States>): return the epsilon closure from the start state of the given list of states
    b. symbolTransition(List<State>, char symbol): make all transitions on a symbol 'symbol' and return all the states it can be reached
    c. parse(NFA, regex): run the regex through the NFA and return whether it passes it or not
5. Create a class called RegexEngine.java for the input and output.

Printing transition table:
1. Go to State class and given an id. This will help us in numbering the states while printing. Also add a toString() for printing the state
2. Go to NFAParser class and add the method `printTransitionTable` which prints the transition table.