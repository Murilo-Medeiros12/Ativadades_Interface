package Aula_Intgerface_Atividade;

public class PC_Objeto {

	public static void main(String[] args) {
		Pc_classe pc_gamer = new Pc_classe();
		Pc_classe pc_home =new Pc_classe();
		
		System.out.println("---------------Pc Gamer 1--------------");
		pc_gamer.ligar();
		pc_gamer.carregandoSistema();
		
		System.out.println("");
		System.out.println("---------------Pc Gamer 2--------------");
		pc_gamer.reiniciar();
		
		System.out.println("");
		System.out.println("---------------Pc Gamer 3--------------");
		pc_gamer.desligar();
		
		System.out.println("");
		System.out.println("---------------Pc Home 1---------------");
		pc_home.ligar();
		pc_home.carregandoSistema();
		
		System.out.println("");
		System.out.println("---------------Pc Home 2---------------");
		pc_home.reiniciar();
		
		System.out.println("");
		System.out.println("---------------Pc Home 3---------------");
		pc_home.desligar();

	}

}
