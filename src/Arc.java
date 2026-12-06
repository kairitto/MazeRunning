public class Arc {
    private Node firstNode;
    private Node secondNode;
    private double arcLength;

    public Arc(Node firstNode, Node secondNode, double arcLength) {
        this.firstNode = firstNode;
        this.secondNode = secondNode;
        this.arcLength = arcLength;
    }

    public String toString() {
        return "First: " + firstNode.getId() + " Second: " + secondNode.getId() + " Length: " + arcLength;
    }
    
    public Node getFirstNode() {
        return firstNode;
    }
    
    public Node getSecondNode() {
        return secondNode;
    }

    public double getArcLength(){ return arcLength; }
    
}

