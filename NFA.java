
//the NFA class contains start and accept state for simplicity. It's a wrapper class which represents a NFA
public class NFA {
    State start;
    State accept;

    NFA (State start, State accept) {
        this.start=start;
        this.accept=accept;
    }
}
