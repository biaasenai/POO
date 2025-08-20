package atividade3;
import java.util.Scanner;
public class ObjetoAviao {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		
		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();
		Aviao aviao3 = new Aviao();
		Aviao aviao4 = new Aviao();
		
		System.out.println("Informe o modelo do aviao 1: ");
		aviao1.setModelo(ler.next());
		System.out.println("Informe a agencia do aviao 1: ");
		aviao1.setAgencia(ler.next());
		System.out.println("Informe a potencia do aviao 1: ");
		aviao1.setPotencia(ler.nextInt());
		System.out.println("Informe o ano do aviao 1: ");
		aviao1.setAno(ler.nextInt());
		
		System.out.println();
		
		System.out.println("Informe o modelo do aviao 2: ");
		aviao2.setModelo(ler.next());
		System.out.println("Informe a agencia do aviao 2: ");
		aviao2.setAgencia(ler.next());
		System.out.println("Informe a potencia do aviao 2: ");
		aviao2.setPotencia(ler.nextInt());
		System.out.println("Informe o ano do aviao 2: ");
		aviao2.setAno(ler.nextInt());
		
		System.out.println();
		
		System.out.println("Informe o modelo do aviao 3: ");
		aviao3.setModelo(ler.next());
		System.out.println("Informe a agencia do aviao 3: ");
		aviao3.setAgencia(ler.next());
		System.out.println("Informe a potencia do aviao 3: ");
		aviao3.setPotencia(ler.nextInt());
		System.out.println("Informe o ano do aviao 3: ");
		aviao3.setAno(ler.nextInt());
		
		System.out.println();
		
		System.out.println("Informe o modelo do aviao 4: ");
		aviao4.setModelo(ler.next());
		System.out.println("Informe a agencia do aviao 4: ");
		aviao4.setAgencia(ler.next());
		System.out.println("Informe a potencia do aviao 4: ");
		aviao4.setPotencia(ler.nextInt());
		System.out.println("Informe o ano do aviao 4: ");
		aviao4.setAno(ler.nextInt());
		
		System.out.println(aviao1.getModelo());
		System.out.println(aviao1.getAgencia());
		System.out.println(aviao1.getPotencia());
		System.out.println(aviao1.getAno());
		
		System.out.println();
		
		System.out.println(aviao2.getModelo());
		System.out.println(aviao2.getAgencia());
		System.out.println(aviao2.getPotencia());
		System.out.println(aviao2.getAno());
		
		System.out.println();
		
		System.out.println(aviao3.getModelo());
		System.out.println(aviao3.getAgencia());
		System.out.println(aviao3.getPotencia());
		System.out.println(aviao3.getAno());
		
		System.out.println();
		
		System.out.println(aviao4.getModelo());
		System.out.println(aviao4.getAgencia());
		System.out.println(aviao4.getPotencia());
		System.out.println(aviao4.getAno());
		
		System.out.println();
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
