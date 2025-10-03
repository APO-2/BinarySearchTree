package structures;

public class Node<T extends Comparable<T>> {

    private T value;

    private Node<T> parent;

    private Node<T> leftChild;
    private Node<T> RightChild;

    public Node(T value) {
        this.value = value;
    }

    public Node<T> getParent() {
        return parent;
    }

    public Node<T> getLeftChild() {
        return leftChild;
    }

    public Node<T> getRightChild() {
        return RightChild;
    }

    public void setParent(Node<T> parent) {
        this.parent = parent;
    }

    public void setLeftChild(Node<T> leftChild) {
        this.leftChild = leftChild;
    }

    public void setRightChild(Node<T> rightChild) {
        RightChild = rightChild;
    }

    public T getValue() {
        return value;
    }
}
