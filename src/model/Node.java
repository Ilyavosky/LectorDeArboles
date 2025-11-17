package model;

import java.util.*;

public class Node<T> {
    private T value;
    private List<Node<T>> children;
    private Node<T> parent;

    public Node(T value) {
        this.value = value;
        this.children = new ArrayList<>();
    }

    public void addChild(Node<T> child){
        this.children.add(child);
        child.setParent(this);
    }

    public T getValue() {
        return value;
    }

    public List<Node<T>> getChildren() {
        return children;
    }

    public Node<T> getParent() {
        return parent;
    }

    public void setParent(Node<T> parent) {
        this.parent = parent;
    }


}
