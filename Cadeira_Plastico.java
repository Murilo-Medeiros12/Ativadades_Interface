package Aula_Intgerface_Atividade;

public class Cadeira_Plastico implements Cadeira{

	@Override
	public void mover() {
		System.out.println("Mover a cadeira");
	}
	@Override
	public void sentar() {
		System.out.println("Sentar na cadeira");
	}
	@Override
	public void levantar() {
		System.out.println("Levantar da cadeira");
	}
	@Override
	public void virar() {
		System.out.println("Virar a cadeira");
	}
}
