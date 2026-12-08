public class NodeState{

public enum NodeState {
    UNVISITED,
    VISITED,
    ELIGIBLE,
    INELIGIBLE;

    private final String state; 

    NodeState() {
        this.state = this.name();
    }

    public String getState() {
        return state;
    }
    
    public String setState(NodeState newState) {
        return newState.getState();
    }
  }
}