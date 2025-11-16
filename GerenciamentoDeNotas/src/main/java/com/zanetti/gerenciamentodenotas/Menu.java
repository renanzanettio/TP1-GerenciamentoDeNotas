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
public class Menu {

    private Aluno aluno = new Aluno();

    public void iniciar() {
        int opcao = 0;

        while (opcao != 4) {
            opcao = Integer.parseInt(JOptionPane.showInputDialog(
                    "*** MENU ***\n"
                    + "1 - Cadastrar Aluno\n"
                    + "2 - Lançar Notas\n"
                    + "3 - Avaliação de Desempenho\n"
                    + "4 - Sair\n\n"
                    + "Escolha uma opção:"
            ));

            switch (opcao) {
                case 1:
                    aluno.cadastrarAluno();
                    break;

                case 2:
                    aluno.lancarNotas();
                    break;

                case 3:
                    exibirResultado();
                    break;

                case 4:
                    JOptionPane.showMessageDialog(null, "Fechando.");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção invalida!");
            }
        }
    }

    private void exibirResultado() {
        String mensagem = "Aluno: " + aluno.getNome() + "\nMédia: " + aluno.calcularMedia() + "\nStatus: " + aluno.avaliarDesempenho();
        JOptionPane.showMessageDialog(null, mensagem);
    }
}
