public class Street {
    String name;
    double length;
    Intersection startNode;
    Intersection endNode;

    public Street(String name,double length,Intersection startNode,Intersection endNode){
        this.endNode=endNode;
        this.startNode=startNode;
        this.length=length;
        this.name=name;
    }
    public String getName(){
        return this.name;
    }
    public double getLength(){
        return this.length;
    }
    public Intersection getStartNode(){
        return this.startNode;
    }
    public Intersection getEndNode(){
        return this.endNode;
    }
    @Override
    public String toString(){
        return "Name "+this.name+"Length "+this.length+"Start Node "+this.startNode+"End Node "+this.endNode;
    }
}
