package Aula_Intgerface_Atividade;

public class Veiculo_Classe implements Veiculo {
	
	@Override
	public void ligar () {
		System.out.println("Ligar o carro");
	}
	@Override
	public void  desligar () {
		System.out.println("Desligar o carro");
	}
	public void manobrar() {
		System.out.println("manobre o carro");
	}
	public void engatar() {
		System.out.println("engateo carro");
	}
	public void acelerar () {
		System.out.println("engate o carro");
	}
	public void frear () {
		System.out.println("Freie o carro");
	}
	

}
