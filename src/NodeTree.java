import org.w3c.dom.Node;

public class NodeTree<T extends Comparable> {

    private T leftValue;
    private T middleValue;
    private T rightValue;
    private NodeTree<T> leftSon;
    private NodeTree<T> middleLeftSon;
    private NodeTree<T> middleRightSon;
    private NodeTree<T> rightSon;
    private NodeTree<T> fatherSon;

    NodeTree(T insertionValue) {
        this.leftValue = insertionValue;
    }

    public T getLeftValue() {
        return leftValue;
    }

    public T getMiddleValue() {
        return middleValue;
    }

    public T getRightValue() {
        return rightValue;
    }

    public void setLeftValue(T leftValue) {
        this.leftValue = leftValue;
    }

    public void setMiddleValue(T middleValue) {
        this.middleValue = middleValue;
    }

    public void setRightValue(T rightValue) {
        this.rightValue = rightValue;
    }

    public NodeTree<T> getLeftSon() {
        return leftSon;
    }

    public NodeTree<T> getMiddleLeftSon() {
        return middleLeftSon;
    }

    public NodeTree<T> getMiddleRightSon() {
        return middleRightSon;
    }

    public NodeTree<T> getRightSon() {
        return rightSon;
    }

    public NodeTree<T> getFatherSon() {
        return fatherSon;
    }

    public void setLeftSon(NodeTree<T> leftSon) {
        this.leftSon = leftSon;
    }

    public void setMiddleLeftSon(NodeTree<T> middleLeftSon) {
        this.middleLeftSon = middleLeftSon;
    }

    public void setMiddleRightSon(NodeTree<T> middleRightSon) {
        this.middleRightSon = middleRightSon;
    }

    public void setRightSon(NodeTree<T> rightSon) {
        this.rightSon = rightSon;
    }

    public void setFatherSon(NodeTree<T> fatherSon) {
        this.fatherSon = fatherSon;
    }

}
