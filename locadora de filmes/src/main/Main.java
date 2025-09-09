package main;

import model.Cliente;
import model.Filme;
import service.LocadoraService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LocadoraService service = new LocadoraService();
        Scanner sc = new Scanner(System.in);

        // Adiciona filmes famosos automaticamente
        String[] filmesFamosos = {
                "Crepúsculo",
                "Exterminador do furuoro",
                "5o tons de cinza",
                "De volta pro futuro",
                "O Poderoso Chefão",
                "Titanic",
                "Star Wars: Uma Nova Esperança",
                "Jurassic Park",
                "Matrix",
                "Vingadores: Ultimato",
                "Forrest Gump",
                "Clube da Luta",
                "Harry Potter e a Pedra Filosofal",
                "Senhor dos Anéis: A Sociedade do Anel",
                "De Volta para o Futuro",
                "O Rei Leão",
                "Pulp Fiction: Tempo de Violência",
                "Gladiador",
                "Avatar"
        };
        for (String titulo : filmesFamosos) {
            service.adicionarFilme(new Filme(titulo));
        }

        int opcao = 0;

        do {
            System.out.println("\n--- Locadora de Filmes ---");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Cadastrar Filme");
            System.out.println("3. Alugar Filme");
            System.out.println("4. Listar Clientes");
            System.out.println("5. Listar Filmes");
            System.out.println("6. Listar Locacoes");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do cliente: ");
                    String nomeCliente = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    service.adicionarCliente(new Cliente(nomeCliente, cpf, telefone, email));
                    break;
                case 2:
                    System.out.print("Título do filme: ");
                    String tituloFilme = sc.nextLine();
                    service.adicionarFilme(new Filme(tituloFilme));
                    break;
                case 3:
                    System.out.print("Nome do cliente: ");
                    String nome = sc.nextLine();
                    Cliente cliente = service.buscarClientePorNome(nome);
                    if (cliente == null) {
                        System.out.println("Cliente não encontrado.");
                        break;
                    }
                    System.out.print("Título do filme: ");
                    String titulo = sc.nextLine();
                    Filme filme = service.buscarFilmePorTitulo(titulo);
                    if (filme == null) {
                        System.out.println("Filme não encontrado.");
                        break;
                    }
                    service.alugarFilme(cliente, filme);
                    break;
                case 4:
                    service.listarClientes();
                    break;
                case 5:
                    service.listarFilmes();
                    break;
                case 6:



                    System.out.println("\n--- Lista de Locacoes ---");
                    service.listarLocacoes();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        sc.close();
    }
}
