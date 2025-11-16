/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.zanetti.gerenciamentodenotas;

import javax.swing.JOptionPane;

/**
 *
 * @author Renan
 */
public class Aluno {

    private String nome;
    private double[] notas = new double[3];

    public void cadastrarAluno() {
        nome = JOptionPane.showInputDialog("Digite o nome completo do aluno:");
    }

    public void lancarNotas() {
        for (int i = 0; i < 3; i++) {
            double valor = 11.0;

            while (valor < 0 || valor > 10) {
                String n = JOptionPane.showInputDialog("Digite a nota TP" + (i + 1) + " (0 a 10):");
                valor = Double.parseDouble(n);
            }

            notas[i] = valor;
        }
    }

    public double calcularMedia() {
        double soma = 0;

        for (int i = 0; i < 3; i++) {
            soma += notas[i];
        }

        return soma / 3.0;
    }

    public String avaliarDesempenho() {
        double media = calcularMedia();

        if (media < 6.0) {
            return "Reprovado";
        } else if (media <= 9.0) {
            return "Aprovado";
        } else {
            return "Ótimo Aproveitamento";
        }
    }

    public String getNome() {
        return nome;
    }
}
