package com.aula.classes;

public class TreeNode<T> {
    private T value;
    private TreeNode<T> left;
    private TreeNode<T> right;
    private int height;

    public TreeNode(T value) {
        this.value = value;
        this.height = 1;
        this.left = null;
        this.right = null;
    }

    public T getValue() { return value; }
    public void setValue(T value) { this.value = value; }

    public TreeNode<T> getLeft() { return left; }
    public void setLeft(TreeNode<T> left) { this.left = left; }

    public TreeNode<T> getRight() { return right; }
    public void setRight(TreeNode<T> right) { this.right = right; }

    public int getHeight() { return height; }
    public void setHeight(int height) { this.height = height; }

    @Override
    public String toString(){
        return String.valueOf(value);
    }
}