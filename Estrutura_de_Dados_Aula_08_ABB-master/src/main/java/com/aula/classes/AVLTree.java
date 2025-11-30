package com.aula.classes;

import java.util.Comparator;
import java.util.Objects;

public class AVLTree<T> {

    private TreeNode<T> root;
    private final Comparator<? super T> comparator;

    public AVLTree(Comparator<? super T> comparator) {
        this.comparator = Objects.requireNonNull(comparator, "Comparator não pode ser nulo!");
        this.root = null;
    }

    public void insert(T value) {
        root = insert(root, value);
    }

    public void remove(T value) {
        root = remove(root, value);
    }

    public boolean search(T value) {
        return search(root, value);
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void clear() {
        root = null;
    }

    public void printInOrder() {
        System.out.print("[");
        printInOrder(root);
        System.out.println("]");
    }

    public void printPreOrder() {
        System.out.print("[");
        printPreOrder(root);
        System.out.println("]");
    }

    public void printPostOrder() {
        System.out.print("[");
        printPostOrder(root);
        System.out.println("]");
    }

    public void printTree(){
        printTree(root, 0);
    }


    private int height(TreeNode<T> node) {
        return (node == null) ? 0 : node.getHeight();
    }

    private int balanceFactor(TreeNode<T> node) {
        if (node == null) return 0;
        return height(node.getLeft()) - height(node.getRight());
    }

    private void updateHeight(TreeNode<T> node) {
        node.setHeight(1 + Math.max(height(node.getLeft()), height(node.getRight())));
    }


    private TreeNode<T> rotateRight(TreeNode<T> y) {
        TreeNode<T> x = y.getLeft();
        TreeNode<T> T2 = x.getRight();

        x.setRight(y);
        y.setLeft(T2);

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    private TreeNode<T> rotateLeft(TreeNode<T> x) {

        TreeNode<T> y = x.getRight();
        TreeNode<T> T2 = y.getLeft();

        y.setLeft(x);
        x.setRight(T2);

        updateHeight(x);
        updateHeight(y);

        return y;
    }


    private TreeNode<T> insert(TreeNode<T> node, T value) {
        if (node == null) {
            return new TreeNode<>(value);
        }
        int cmp = comparator.compare(value, node.getValue());

        if (cmp < 0) {
            node.setLeft(insert(node.getLeft(), value));
        } else if (cmp > 0) {
            node.setRight(insert(node.getRight(), value));
        } else {
            return node;
        }

        updateHeight(node);

        int balance = balanceFactor(node);

        if (balance > 1 && comparator.compare(value, node.getLeft().getValue()) < 0) {
            return rotateRight(node);
        }

        if (balance < -1 && comparator.compare(value, node.getRight().getValue()) > 0) {
            return rotateLeft(node);
        }

        if (balance > 1 && comparator.compare(value, node.getLeft().getValue()) > 0) {
            node.setLeft(rotateLeft(node.getLeft()));
            return rotateRight(node);
        }

        if (balance < -1 && comparator.compare(value, node.getRight().getValue()) < 0) {
            node.setRight(rotateRight(node.getRight()));
            return rotateLeft(node);
        }

        return node;
    }

    private TreeNode<T> remove(TreeNode<T> node, T value) {
        if (node == null) {
            return null;
        }

        int cmp = comparator.compare(value, node.getValue());

        if (cmp < 0) {
            node.setLeft(remove(node.getLeft(), value));
        } else if (cmp > 0) {
            node.setRight(remove(node.getRight(), value));
        } else {
            if (node.getLeft() == null || node.getRight() == null) {
                TreeNode<T> temp = (node.getLeft() != null) ? node.getLeft() : node.getRight();

                if (temp == null) {
                    node = null;
                } else {
                    node = temp;
                }
            } else {
                TreeNode<T> sucessor = minValueNode(node.getRight());
                node.setValue(sucessor.getValue());
                node.setRight(remove(node.getRight(), sucessor.getValue()));
            }
        }

        if (node == null) {
            return null;
        }

        updateHeight(node);

        int balance = balanceFactor(node);

        if (balance > 1 && balanceFactor(node.getLeft()) >= 0) {
            return rotateRight(node);
        }

        if (balance > 1 && balanceFactor(node.getLeft()) < 0) {
            node.setLeft(rotateLeft(node.getLeft()));
            return rotateRight(node);
        }

        if (balance < -1 && balanceFactor(node.getRight()) <= 0) {
            return rotateLeft(node);
        }

        if (balance < -1 && balanceFactor(node.getRight()) > 0) {
            node.setRight(rotateRight(node.getRight()));
            return rotateLeft(node);
        }

        return node;
    }

    private TreeNode<T> minValueNode(TreeNode<T> node) {
        TreeNode<T> current = node;
        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return current;
    }

    private boolean search(TreeNode<T> node, T value) {
        if (node == null) return false;

        int cmp = comparator.compare(value, node.getValue());

        if (cmp == 0) {
            return true;
        } else if (cmp < 0) {
            return search(node.getLeft(), value);
        } else {
            return search(node.getRight(), value);
        }
    }

    private void printInOrder(TreeNode<T> node) {
        if (node == null) return;
        printInOrder(node.getLeft());
        System.out.print(node.getValue() + " ");
        printInOrder(node.getRight());
    }

    private void printPreOrder(TreeNode<T> node) {
        if (node == null) return;
        System.out.print(node.getValue() + " ");
        printPreOrder(node.getLeft());
        printPreOrder(node.getRight());
    }

    private void printPostOrder(TreeNode<T> node) {
        if (node == null) return;
        printPostOrder(node.getLeft());
        printPostOrder(node.getRight());
        System.out.print(node.getValue() + " ");
    }

    private void printTree(TreeNode<T> A, int nivel){
        if(A==null) return;
        printTree(A.getRight(), nivel+1);
        for(int i=0 ;i<nivel; ++i)
            System.out.print("\t");
        System.out.println(A.getValue());
        printTree(A.getLeft(), nivel+1);
    }
}