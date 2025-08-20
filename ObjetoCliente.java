package atividade5;
import java.util.Scanner;
public class ObjetoCliente {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		
		Cliente cliente1 = new Cliente();
		Cliente cliente2 = new Cliente();
		
		System.out.println("Informe o ID do cliente 1: ");
		cliente1.setId(ler.nextInt());
		System.out.println("Informe o nome do cliente 1: ");
		cliente1.setNome(ler.next());
		System.out.println("Informe o CPF do cliente 1: ");
		cliente1.setCpf(ler.next());
		System.out.println("Informe o telefone do cliente 1: ");
		cliente1.setTelefone(ler.next());
		System.out.println("Informe a idade do cliente 1: ");
		cliente1.setIdade(ler.nextInt());
		System.out.println("Informe o endereco do cliente 1: ");
		cliente1.setEndereco(ler.next());
		System.out.println("Informe o genero do cliente 1: ");
		cliente1.setGenero(ler.next());
		System.out.println("Informe o email do cliente 1: ");
		cliente1.setEmail(ler.next());
		System.out.println("Informe o RG do cliente 1: ");
		cliente1.setRg(ler.next());
		
		System.out.println();
		
		System.out.println("Informe o ID do cliente 2: ");
		cliente2.setId(ler.nextInt());
		System.out.println("Informe o nome do cliente 2: ");
		cliente2.setNome(ler.next());
		System.out.println("Informe o CPF do cliente 2: ");
		cliente2.setCpf(ler.next());
		System.out.println("Informe o telefone do cliente 2: ");
		cliente2.setTelefone(ler.next());
		System.out.println("Informe a idade do cliente 2: ");
		cliente2.setIdade(ler.nextInt());
		System.out.println("Informe o endereco do cliente 2: ");
		cliente2.setEndereco(ler.next());
		System.out.println("Informe o genero do cliente 2: ");
		cliente2.setGenero(ler.next());
		System.out.println("Informe o email do cliente 2: ");
		cliente2.setEmail(ler.next());
		System.out.println("Informe o RG do cliente 2: ");
		cliente2.setRg(ler.next());
		
	  System.out.println();
		
		System.out.println("Cliente 1: ");
		System.out.println(cliente1.getId());
		System.out.println(cliente1.getNome());
		System.out.println(cliente1.getTelefone());
		System.out.println(cliente1.getRg());
		System.out.println(cliente1.getEmail());
		System.out.println(cliente1.getEndereco());
		System.out.println(cliente1.getCpf());
		System.out.println(cliente1.getGenero());
		
		System.out.println();
		
		System.out.println("Cliente 2: ");
		System.out.println(cliente2.getId());
		System.out.println(cliente2.getNome());
		System.out.println(cliente2.getTelefone());
		System.out.println(cliente2.getRg());
		System.out.println(cliente2.getEmail());
		System.out.println(cliente2.getEndereco());
		System.out.println(cliente2.getCpf());
		System.out.println(cliente2.getGenero());
	}

		
		
		
		

	}


