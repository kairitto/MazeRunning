public class NDState {

    public enum NodeState {VISITED, NOT_VISITED}

    private NodeState state;

    public NDState() {
        this.state = NodeState.NOT_VISITED;
    }

    public NodeState getState() {
        return state;
    }

    public void setState(NodeState newState) {
        this.state = newState;
    }
}
