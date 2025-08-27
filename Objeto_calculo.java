package Aula_Intgerface_Atividade;

public class Objeto_calculo {
    public static void main(String[] args) {
        Calculo_Classe calculos = new Calculo_Classe(10, 5);

        System.out.println("Soma: " + calculos.soma());
        System.out.println("Subtração: " + calculos.sub());
        System.out.println("Multiplicação: " + calculos.mult());
        System.out.println("Divisão: " + calculos.div());
        System.out.println("Exponenciação: " + calculos.exp());
    }
}