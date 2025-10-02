import static org.junit.Assert.*;

import org.junit.Test;

public class RegexEngine_Test {
    @Test
    public void testInput() {
        String regex = "(ab)*|c+";
        NFA nfa = NFABuilder.buildNFA(regex);
        String correctInput = "ab";
        String wrongInput = "abb";
        assertTrue(NFAParser.parse(nfa, correctInput));
        assertFalse(NFAParser.parse(nfa, wrongInput));
    }

    @Test
    public void testTransitionTable() {
        String transitionTable = "*q22: ε->q16, ε->q18q16: ε->q12, ε->q17q18: c->q19q12: a->q13q17: ε->q23(A)q19: ε->q18, ε->q21, ε->q20q13: ε->q14q23(A): q21: ε->q23(A)q20: ε->q18, ε->q21q14: b->q15q15: ε->q12, ε->q17";
        NFA nfa = NFABuilder.buildNFA("(ab)*|c+");
        System.out.println(NFAParser.printTransitionTable(nfa));
        assertEquals(transitionTable, NFAParser.printTransitionTable(nfa));;
    }

    @Test
    public void testException() {
        try {
            NFABuilder.buildNFA("*");
            fail("Failure! exception didn't occur");
        } catch (Exception e) {
            assertTrue(true);
        }
    }
}
