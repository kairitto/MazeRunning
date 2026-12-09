public class NodeState{

    public enum NodeState {VISITED, NOT_VISITED };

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
