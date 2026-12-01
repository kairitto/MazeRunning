public class Node {
    public int nodeID; 
    public int x; 
    public int y; 
    public String type; //Start, end or neither
    public NodeState state;

    public Node(int id, int x, int y, String Type) {
        this.nodeID = id;
        this.x = x;
        this.y = y;
        this.type = Type;
        this.state = NodeState.UNVISITED;
    }

    public int getnodeID(){
        return nodeID;
    }
    public String getType(){
        return type;
    }
    public NodeState getState(){
        return state;
    }
    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }
// May be repetitive, saved for now, delete later?
    /* public void setState(NodeState newState){
        this.state = newState;
    }
      */ 
    public void setType(String newType){
        this.type = newType;
    }

//Methods for deciding if start/end node or not, unfinished
    /*
    public void determineNodeType(){
        if (this.type == "start"){
            this.type = "start";
        }
        else if (this.type == "end"){
            this.type = "end";
        }
        else{
            this.type = "neither";
        }
    }
        
     public boolean isStartNode(){
        if (this.type == "start"){
            return true;
        }
        else{
            return false;
        }
        public boolean isEndNode(){
            if (this.type == "end"){
                return true;
            }
            else{
                return false;
            }
        }
     */
}
