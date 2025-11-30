package com.aula.classes;

import java.util.*;
import java.util.function.Consumer;

public class BinarySearchTree<T> {

    private TreeNode<T> root;
    private int size;
    private final Comparator<? super T> cmp;

    public BinarySearchTree(){
        this(null);
    }

    public BinarySearchTree(Comparator<? super T> cmp){
        this.cmp = cmp;
    }

    public TreeNode<T> getRoot() {
        return root;
    }

    public void setRoot(TreeNode<T> root) {
        this.root = root;
    }

    public boolean add(T value){
        int anterior = size;
        root = insert(root, value);
        return size > anterior;
    }

    public boolean remove(T value){
        int anterior = size;
        root = delete(root, value);
        return size < anterior;
    }

    public int size() { return size; }
    public boolean isEmpty(){ return size == 0; }

    private TreeNode<T> insert(TreeNode<T> n, T value){
        if(n == null){
            size++;
            return new TreeNode<>(value);
        }
        int c = compare(value, n.getValue());
        if(c < 0){
            n.setLeft(insert(n.getLeft(),value));
        } else if(c > 0) {
            n.setRight(insert(n.getRight(),value));
        } else {
            return n;
        }
        return n;
    }

    private TreeNode<T> delete(TreeNode<T> n, T value){
        if(n==null) return null;

        int c = compare(value, n.getValue());
        if(c<0){
            n.setLeft(delete(n.getLeft(), value));
        }else if(c>0){
            n.setRight(delete(n.getRight(), value));
        }else{
            if (n.getLeft() == null && n.getRight() == null) {
                size--;
                return null;
            }else if(n.getLeft() == null || n.getRight() == null){
                size--;
                return n.getRight()!=null ? n.getRight() : n.getLeft();
            }else {
                TreeNode<T> succ = n.getRight();
                while (succ.getLeft() !=null) succ = succ.getLeft();
                n.setValue(succ.getValue());
                n.setRight(delete(n.getRight(), succ.getValue()));
            }
        }
        return n;
    }

    @SuppressWarnings("unchecked")
    private int compare(T a, T b) {
        if(cmp != null) return cmp.compare(a,b);
        return ((Comparable<? super T>)a).compareTo(b);
    }

    public void printTree(){
        imprime_estrutura(root, 0);
    }

    private void imprime_estrutura(TreeNode<T> A, int nivel){
        if(A==null) return;
        imprime_estrutura(A.getRight(), nivel+1);
        for(int i=0 ;i<nivel; ++i)
            System.out.print("\t");
        System.out.println(A.getValue());
        imprime_estrutura(A.getLeft(), nivel+1);
    }

    @Override
    public String toString(){
        return "BST size=" + size;
    }
}