public class Arc {
    Node firstNode;
    Node secondNode;
    double arcLength;

    public Arc(Node firstNode, Node secondNode, double arcLength) {
        this.firstNode = firstNode;
        this.secondNode = secondNode;
        this.arcLength = arcLength;
    }

    public String toString() {
        return "First: " + firstNode + " Second: " + secondNode + " Length: " + arcLength;
    }
    
    public Node getFirstNode() {
        return firstNode;
    }
    
    public Node getSecondNode() {
        return secondNode;
    }
    
}

