package com.gerenciador;

import com.gerenciador.model.Livro;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import static com.gerenciador.repository.LivroRepository.*;

public class Main {
    public static void main(String[] args) {
        try {
            reloadLivros();
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco:");
            throw new RuntimeException(e);
        }
        Scanner sc = new Scanner(System.in);

        boolean executando = true;

        while (executando) {
            System.out.println("\n=== SEJA BEM-VINDO AO SEU SISTEMA GERENCIADOR DE LIVROS ===");
            System.out.println("O que deseja?");
            System.out.println("--------------");
            System.out.println("1 - Inserir Livro");
            System.out.println("2 - Editar Livro");
            System.out.println("3 - Excluir Livro");
            System.out.println("4 - Listar Livros");
            System.out.println("5 - Encerrar");
            System.out.print("Opção: ");

            String opcao = sc.nextLine();

            try {
                switch (opcao) {
                    case "1":
                        System.out.println("\n--- INSERIR LIVRO ---");
                        System.out.print("Digite o nome do livro: ");
                        String nome = sc.nextLine();
                        System.out.print("Já terminou de ler? [S/N]: ");
                        String statusInput = sc.nextLine();
                        boolean lido = statusInput.equalsIgnoreCase("S");

                        Livro novoLivro = new Livro(lido, nome);
                        inserirLivro(novoLivro);
                        System.out.println("Livro cadastrado com sucesso!");
                        break;

                    case "2":
                        System.out.println("\n--- EDITAR LIVRO ---");
                        System.out.print("Digite o ID do livro que deseja editar: ");
                        int idEditar = Integer.parseInt(sc.nextLine());

                        System.out.print("Digite o novo nome do livro: ");
                        String novoNome = sc.nextLine();
                        System.out.print("Já terminou de ler? [S/N]: ");
                        boolean novoLido = sc.nextLine().equalsIgnoreCase("S");

                        Livro livroAtualizado = new Livro(novoLido, novoNome);
                        updateLivro(livroAtualizado, idEditar);
                        System.out.println("Livro atualizado com sucesso!");
                        break;

                    case "3":
                        System.out.println("\n--- EXCLUIR LIVRO ---");
                        System.out.print("Digite o ID do livro que deseja excluir: ");
                        int idExcluir = Integer.parseInt(sc.nextLine());

                        deleteLivro(idExcluir); // Ou deletarPorId(idExcluir)
                        System.out.println("Livro removido com sucesso!");
                        break;

                    case "4":
                        System.out.println("\n--- LISTA DE LIVROS ---");
                        List<Livro> livros = reloadLivros(); // Ou buscarTodos()

                        if (livros.isEmpty()) {
                            System.out.println("Nenhum livro cadastrado.");
                        } else {
                            for (Livro l : livros) {
                                System.out.println(l.toString());
                            }
                        }
                        break;

                    case "5":
                        System.out.println("Encerrando o sistema... Até logo!");
                        executando = false;
                        break;

                    default:
                        System.out.println("Opção inválida! Tente novamente.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Erro: Por favor, digite um número válido para o ID.");
            }catch (SQLException e) {
                System.err.println("Erro SQL: " + e.getMessage());
            }
        }

        sc.close();
    }
}