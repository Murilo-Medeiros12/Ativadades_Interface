package Aula_Intgerface_Atividade;

public class Pc_classe implements Computador{
	
	@Override
	public void ligar () {
		System.out.println("Ligar computador");
	}
	@Override
	public void reiniciar () {
		System.out.println("Reiniciar o computador");
	}
	@Override 
	public void desligar (){
		System.out.println("Desligar o computador");
		}
	@Override
	public void carregandoSistema() {
		System.out.println("Carregando o Sistema");
	}
}
