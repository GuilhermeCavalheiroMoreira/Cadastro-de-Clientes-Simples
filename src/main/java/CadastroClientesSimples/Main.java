package CadastroClientesSimples;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        CadastroCliente cadastro = new CadastroCliente();
        int opcao;

        do {
            System.out.println("\n Sistema de Cadastro de Clientes");
            System.out.println("1. Cadastrar cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("3. Buscar Clientes Por Nome");
            System.out.println("4. Remover Clientes");
            System.out.println("0. Sair");
            System.out.println("Escolha uma Opção");
            opcao = input.nextInt();
            input.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o nome do cliente: ");
                    String nome = input.nextLine();

                    System.out.println("Digite o email do cliente: ");
                    String email = input.nextLine();

                    System.out.println("Digite o telefone do cliente: ");
                    String telefone = input.nextLine();

                    Cliente novo = new Cliente(nome, email, telefone);
                    cadastro.adicionarCliente(novo);
                    break;

                case 2:
                    cadastro.listarClientes();
                    break;

                case 3:

                    System.out.println("Digite o nome do cliente para busca: ");
                    String busca = input.nextLine();
                    cadastro.buscarCliente(busca);
                    break;


                case 4:

                    System.out.println("Digite o nome do cliente para remover: ");
                    String nomeRemover = input.nextLine();
                    cadastro.removerCliente(nomeRemover);
                    break;


                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default: System.out.println("Opção Inválida tente novamente");
            }

        }
        while (opcao != 0);
        input.close();
    }
}