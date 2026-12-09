public class Arc {
    private Node firstNode;
    private Node secondNode;
    private double arcLength;

    public Arc(Node node1, Node node2, double length) {
        firstNode = node1;
        secondNode = node2;
        arcLength = length;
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

    public double getArcLength(){
        return arcLength;
    }
    
}

