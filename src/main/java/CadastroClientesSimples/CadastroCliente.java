package CadastroClientesSimples;

import java.util.ArrayList;

public class CadastroCliente {

    private ArrayList<Cliente> clientes = new ArrayList<>();

    public void adicionarCliente(Cliente cliente){
        clientes.add(cliente);
        System.out.println("Cliente adicionado com sucesso!");
    }

    public void listarClientes(){
        if(clientes.isEmpty()){
            System.out.println("Nenhum cliente cadastrado");
        } else{
            System.out.println("\n Lista de Clientes:");
            for (Cliente c : clientes) {
                System.out.println(c);
            }
        }

    }

    public void buscarCliente(String nome) {
        for (Cliente c : clientes) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                System.out.println("Cliente encontrado " + c);
                return;
            }
        }
        System.out.println("Nenhum cliente cadastrado");
    }



    public void removerCliente(String nome){
        boolean removido = clientes.removeIf(c -> c.getNome().equalsIgnoreCase(nome));
        if (removido){
            System.out.println("Cliente removido com sucesso!");
        } else {
            System.out.println("Cliente nao encontrado");
        }
    }

}
