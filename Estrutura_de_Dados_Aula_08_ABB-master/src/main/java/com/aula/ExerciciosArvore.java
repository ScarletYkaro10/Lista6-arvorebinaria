package com.aula;

import com.aula.classes.TreeNode;
import java.util.*;

public class ExerciciosArvore {

    public static void exibirFolhas(TreeNode<Integer> node) {
        if (node == null) return;
        exibirFolhas(node.getLeft());
        if (node.getLeft() == null && node.getRight() == null) {
            System.out.print(node.getValue() + " ");
        }
        exibirFolhas(node.getRight());
    }

    public static int contarUmFilho(TreeNode<Integer> node) {
        if (node == null) return 0;
        int count = 0;
        if ((node.getLeft() == null && node.getRight() != null) ||
                (node.getLeft() != null && node.getRight() == null)) {
            count = 1;
        }
        return count + contarUmFilho(node.getLeft()) + contarUmFilho(node.getRight());
    }

    public static void imprimirNivel(TreeNode<Integer> node, int k) {
        if (node == null) return;
        if (k == 0) {
            System.out.print(node.getValue() + " ");
        } else {
            imprimirNivel(node.getLeft(), k - 1);
            imprimirNivel(node.getRight(), k - 1);
        }
    }

    public static int altura(TreeNode<?> node) {
        if (node == null) return -1;
        return 1 + Math.max(altura(node.getLeft()), altura(node.getRight()));
    }

    public static boolean estritamenteBinaria(TreeNode<?> node) {
        if (node == null) return true;
        if (node.getLeft() == null && node.getRight() == null) return true;
        if (node.getLeft() != null && node.getRight() != null) {
            return estritamenteBinaria(node.getLeft()) && estritamenteBinaria(node.getRight());
        }
        return false;
    }

    public static boolean ehCompleta(TreeNode<?> root) {
        if (root == null) return true;
        Queue<TreeNode<?>> fila = new LinkedList<>();
        fila.add(root);
        boolean flagNull = false;
        while (!fila.isEmpty()) {
            TreeNode<?> atual = fila.poll();
            if (atual == null) {
                flagNull = true;
            } else {
                if (flagNull) return false;
                fila.add(atual.getLeft());
                fila.add(atual.getRight());
            }
        }
        return true;
    }

    public static <T> void espelhar(TreeNode<T> node) {
        if (node == null) return;

        TreeNode<T> temp = node.getLeft();
        node.setLeft(node.getRight());
        node.setRight(temp);
        espelhar(node.getLeft());
        espelhar(node.getRight());
    }

    public static void imprimirCentral(TreeNode<?> node) {
        if (node == null) return;
        imprimirCentral(node.getLeft());
        System.out.print(node.getValue() + " ");
        imprimirCentral(node.getRight());
    }

    public static int somaTotal(TreeNode<Integer> node) {
        if (node == null) return 0;
        return node.getValue() + somaTotal(node.getLeft()) + somaTotal(node.getRight());
    }

    public static int somaFolhas(TreeNode<Integer> node) {
        if (node == null) return 0;
        if (node.getLeft() == null && node.getRight() == null) return node.getValue();
        return somaFolhas(node.getLeft()) + somaFolhas(node.getRight());
    }

    public static int diferencaSubarvores(TreeNode<Integer> root) {
        if (root == null) return 0;
        return somaTotal(root.getLeft()) - somaTotal(root.getRight());
    }

    public static TreeNode<Integer> reconstruirArvore(int[] pre, int[] in) {
        if (pre.length == 0 || in.length == 0) return null;
        int raizVal = pre[0];
        TreeNode<Integer> raiz = new TreeNode<>(raizVal);
        int raizIndex = -1;
        for (int i = 0; i < in.length; i++) {
            if (in[i] == raizVal) {
                raizIndex = i;
                break;
            }
        }

        if (raizIndex == -1) return null;

        int[] inEsq = Arrays.copyOfRange(in, 0, raizIndex);
        int[] inDir = Arrays.copyOfRange(in, raizIndex + 1, in.length);
        int[] preEsq = Arrays.copyOfRange(pre, 1, 1 + inEsq.length);
        int[] preDir = Arrays.copyOfRange(pre, 1 + inEsq.length, pre.length);

        raiz.setLeft(reconstruirArvore(preEsq, inEsq));
        raiz.setRight(reconstruirArvore(preDir, inDir));
        return raiz;
    }

    public static void imprimirPosOrdem(TreeNode<?> node) {
        if (node == null) return;
        imprimirPosOrdem(node.getLeft());
        imprimirPosOrdem(node.getRight());
        System.out.print(node.getValue() + " ");
    }

    public static TreeNode<String> montarArvoreExpressao(String expr) {
        expr = expr.trim();

        if (!expr.contains("(") && !expr.contains(")")) {
            return new TreeNode<>(expr);
        }

        if (expr.charAt(0) == '(' && expr.charAt(expr.length() - 1) == ')') {
            int parenteses = 0;
            int opIndex = -1;
            int menorPrecedencia = Integer.MAX_VALUE;

            for (int i = 0; i < expr.length() - 1; i++) { // -1 para ignorar o ultimo )
                char c = expr.charAt(i);
                if (c == '(') parenteses++;
                else if (c == ')') parenteses--;
                else if (parenteses == 1 && "+-*/".indexOf(c) != -1) {
                    int precedencia = (c == '+' || c == '-') ? 1 : 2;
                    if (precedencia <= menorPrecedencia) {
                        menorPrecedencia = precedencia;
                        opIndex = i;
                    }
                }
            }

            if(opIndex != -1) {
                String leftStr = expr.substring(1, opIndex);
                String rightStr = expr.substring(opIndex + 1, expr.length() - 1);
                TreeNode<String> node = new TreeNode<>(String.valueOf(expr.charAt(opIndex)));
                node.setLeft(montarArvoreExpressao(leftStr));
                node.setRight(montarArvoreExpressao(rightStr));
                return node;
            } else {
                if(expr.length() > 2)
                    return montarArvoreExpressao(expr.substring(1, expr.length()-1));
            }
        }
        return new TreeNode<>(expr);
    }

    public static void exibirCentralExpressao(TreeNode<String> node) {
        if (node == null) return;
        if (node.getLeft() != null) System.out.print("(");
        exibirCentralExpressao(node.getLeft());
        System.out.print(node.getValue());
        exibirCentralExpressao(node.getRight());
        if (node.getRight() != null) System.out.print(")");
    }

    public static int calcularExpressao(TreeNode<String> node) {
        if (node.getLeft() == null && node.getRight() == null) {
            try {
                return Integer.parseInt(node.getValue());
            } catch (NumberFormatException e) {
                return 0;
            }
        }
        int esq = calcularExpressao(node.getLeft());
        int dir = calcularExpressao(node.getRight());
        switch (node.getValue()) {
            case "+": return esq + dir;
            case "-": return esq - dir;
            case "*": return esq * dir;
            case "/": return (dir != 0) ? esq / dir : 0;
        }
        return 0;
    }

    public static int verificarIdenticas(TreeNode<?> a, TreeNode<?> b) {
        if (a == null && b == null) return 1;
        if (a == null || b == null) return 0;
        if (!a.getValue().equals(b.getValue())) return 0;
        return (verificarIdenticas(a.getLeft(), b.getLeft()) == 1 &&
                verificarIdenticas(a.getRight(), b.getRight()) == 1) ? 1 : 0;
    }
}