package atividade1;
import java.util.Scanner;
public class ObjetoPessoa {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		

		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa();
		
		System.out.println("Informe o nome da Pessoa 1: ");
		pessoa1.setNome(ler.next());
		System.out.println("Informe a idade da Pessoa 1: ");
		pessoa1.setIdade(ler.nextInt());
		System.out.println("Informe o endereço da Pessoa 1: ");
		pessoa1.setEndereco(ler.next());
		System.out.println("Informe a profissao da Pessoa 1: ");
		pessoa1.setProfissao(ler.next());
		System.out.println("Informe o Cpf da Pessoa 1: ");
		pessoa1.setCpf(ler.next());
		System.out.println("Informe o Rg da Pessoa 1: ");
		pessoa1.setRg(ler.next());
	
		
		
		
		System.out.println("Informe o nome da Pessoa 2: ");
		pessoa2.setNome(ler.next());
		System.out.println("Informe a idade da Pessoa 2: ");
		pessoa2.setIdade(ler.nextInt());
		System.out.println("Informe o endereço da Pessoa 2: ");
		pessoa2.setEndereco(ler.next());
		System.out.println("Informe a profissao da Pessoa 2: ");
		pessoa2.setProfissao(ler.next());
		System.out.println("Informe o Cpf da Pessoa 2: ");
		pessoa2.setCpf(ler.next());
		System.out.println("Informe o Rg da Pessoa 2: ");
		pessoa2.setRg(ler.next());
		
		System.out.println(pessoa1.getNome());
		System.out.println(pessoa1.getIdade());
		System.out.println(pessoa1.getEndereco());
		System.out.println(pessoa1.getProfissao());
		System.out.println(pessoa1.getCpf());
		System.out.println(pessoa1.getRg());
		
		System.out.println();
		
		System.out.println(pessoa2.getNome());
		System.out.println(pessoa2.getIdade());
		System.out.println(pessoa2.getEndereco());
		System.out.println(pessoa2.getProfissao());
		System.out.println(pessoa2.getCpf());
		System.out.println(pessoa2.getRg());
		
	
		

		
		
		
		

	}



	}


