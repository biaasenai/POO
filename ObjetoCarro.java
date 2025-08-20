package atividade2;
import java.util.Scanner;
public class ObjetoCarro {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		
		Carro carro1 = new Carro();
		Carro carro2 = new Carro();
		Carro carro3 = new Carro();
		Carro carro4 = new Carro();
		
		System.out.println("Informe a marca do carro 1: ");
		carro1.setMarca(ler.next());
		System.out.println("Informe a cor do carro 1: ");
		carro1.setCor(ler.next());
		System.out.println("Informe o modelo do carro 1: ");
		carro1.setModelo(ler.next());
		System.out.println("Informe o ano do carro 1: ");
		carro1.setAno(ler.nextInt());
		
		
		System.out.println("Informe a marca do carro 2: ");
		carro2.setMarca(ler.next());
		System.out.println("Informe a cor do carro 2: ");
		carro2.setCor(ler.next());
		System.out.println("Informe o modelo do carro 2: ");
		carro2.setModelo(ler.next());
		System.out.println("Informe o ano do carro 2: ");
		carro2.setAno(ler.nextInt());
		
		
		System.out.println("Informe a marca do carro 3: ");
		carro3.setMarca(ler.next());
		System.out.println("Informe a cor do carro 3: ");
		carro3.setCor(ler.next());
		System.out.println("Informe o modelo do carro 3: ");
		carro3.setModelo(ler.next());
		System.out.println("Informe o ano do carro 3: ");
		carro3.setAno(ler.nextInt());
		
		System.out.println("Informe a marca do carro 4: ");
		carro4.setMarca(ler.next());
		System.out.println("Informe a cor do carro 4: ");
		carro4.setCor(ler.next());
		System.out.println("Informe o modelo do carro 4: ");
		carro4.setModelo(ler.next());
		System.out.println("Informe o ano do carro 4: ");
		carro4.setAno(ler.nextInt());
		
		
		
		System.out.println(carro1.getMarca());
		System.out.println(carro1.getCor());
		System.out.println(carro1.getModelo());
		System.out.println(carro1.getAno());
		
		System.out.println();
		
		System.out.println(carro2.getMarca());
		System.out.println(carro2.getCor());
		System.out.println(carro2.getModelo());
		System.out.println(carro2.getAno());
		
		System.out.println();
		
		System.out.println(carro3.getMarca());
		System.out.println(carro3.getCor());
		System.out.println(carro3.getModelo());
		System.out.println(carro3.getAno());
		
		System.out.println();
		
		System.out.println(carro4.getMarca());
		System.out.println(carro4.getCor());
		System.out.println(carro4.getModelo());
		System.out.println(carro4.getAno());
		
	
		
		
		
		
		
		
		
		

	}

}
