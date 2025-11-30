package com.aula;

import com.aula.classes.BinarySearchTree;
import com.aula.classes.TreeNode;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== LISTA 06: Árvores Binárias ===");

        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.add(10);
        bst.add(5);
        bst.add(15);
        bst.add(3);
        bst.add(7);
        bst.add(18);

        System.out.println("\n--- 1. Funções Adicionais ---");
        System.out.print("Folhas (Crescente): ");
        ExerciciosArvore.exibirFolhas(bst.getRoot());
        System.out.println();

        System.out.println("Qtd nós com 1 filho: " + ExerciciosArvore.contarUmFilho(bst.getRoot()));

        System.out.print("Nós no nível 1: ");
        ExerciciosArvore.imprimirNivel(bst.getRoot(), 1);
        System.out.println();

        System.out.println("\n--- 2. Propriedades ---");
        System.out.println("Altura recursiva: " + ExerciciosArvore.altura(bst.getRoot()));
        System.out.println("Estritamente Binária? " + ExerciciosArvore.estritamenteBinaria(bst.getRoot()));
        System.out.println("Completa? " + ExerciciosArvore.ehCompleta(bst.getRoot()));

        System.out.println("\n--- 3. Espelho ---");
        System.out.print("Antes: ");
        ExerciciosArvore.imprimirCentral(bst.getRoot());
        System.out.println();

        ExerciciosArvore.espelhar(bst.getRoot());

        System.out.print("Depois (Espelho): ");
        ExerciciosArvore.imprimirCentral(bst.getRoot());
        System.out.println();

        ExerciciosArvore.espelhar(bst.getRoot());

        System.out.println("\n--- 4. Cálculos ---");
        System.out.println("Soma Total: " + ExerciciosArvore.somaTotal(bst.getRoot()));
        System.out.println("Soma Folhas: " + ExerciciosArvore.somaFolhas(bst.getRoot()));
        System.out.println("Dif Esq - Dir: " + ExerciciosArvore.diferencaSubarvores(bst.getRoot()));

        System.out.println("\n--- 5. Reconstrução ---");
        int[] pre = {10, 5, 3, 7, 15, 18};
        int[] in = {3, 5, 7, 10, 15, 18};
        TreeNode<Integer> reconstruida = ExerciciosArvore.reconstruirArvore(pre, in);
        System.out.print("Pos-fixado da reconstruída: ");
        ExerciciosArvore.imprimirPosOrdem(reconstruida);
        System.out.println();

        System.out.println("\n--- 6. Expressão Aritmética ---");
        String expr = "((5+3)*(2-1))";
        TreeNode<String> arvExpr = ExerciciosArvore.montarArvoreExpressao(expr);
        System.out.print("Central: ");
        ExerciciosArvore.exibirCentralExpressao(arvExpr);
        System.out.println();
        System.out.println("Resultado: " + ExerciciosArvore.calcularExpressao(arvExpr));

        System.out.println("\n--- 7. Idênticas ---");
        System.out.println("BST original e Reconstruida são idênticas? " +
                ExerciciosArvore.verificarIdenticas(bst.getRoot(), reconstruida));
    }
}