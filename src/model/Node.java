package model;

import java.util.ArrayList;
import java.util.List;

public class Node<T> {
    private T value;
    private List<Node<T>> children;
    private Node<T> parent;

    public Node(T value) {
        this.value = value;
        this.children = new ArrayList<>();
    }

    public void addChild(Node<T> child) {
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

    public int getSize() {
        int size = 1;
        for (Node<T> child : children) {
            size += child.getSize();
        }
        return size;
    }

    public int getDegree() {
        int maxDegree = this.children.size();
        for (Node<T> child : children) {
            maxDegree = Math.max(maxDegree, child.getDegree());
        }
        return maxDegree;
    }

    public int getHeight() {
        if (this.children.isEmpty()) {
            return 0;
        } else {
            int maxHeight = 0;
            for (Node<T> child : children) {
                maxHeight = Math.max(maxHeight, child.getHeight());
            }
            return 1 + maxHeight;
        }
    }
}