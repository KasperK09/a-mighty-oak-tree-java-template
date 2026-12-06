package org.example;

class Squirrel {

    private String name;

    public Squirrel(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Node {

    private Squirrel squirrel;
    private Node left;
    private Node right;

    public Node(Squirrel squirrel) {
        this.squirrel = squirrel;
        left = null;
        right = null;
    }

    public void setLeft(Node node) {
        left = node;
    }

    public void setRight(Node node) {
        right = node;
    }

    public Node left() {
        return left;
    }

    public Node right() {
        return right;
    }

    public Squirrel getSquirrel() {
        return squirrel;
    }
}

//now it should be .java