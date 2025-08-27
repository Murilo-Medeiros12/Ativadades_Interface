package Aula_Intgerface_Atividade;

public class Calculo_Classe implements Calculo {

    double a =10;
    double b=5;

    // Construtor
    public Calculo_Classe(double a, double b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public double soma() {
        return a + b;
    }

    @Override
    public double sub() {
        return a - b;
    }

    @Override
    public double mult() {
        return a * b;
    }

    @Override
    public double div(){
        if (b == 0) {
            throw new ArithmeticException("Divisão por zero!");
        }
        return a / b;
    }

    @Override
    public double exp() {
        return Math.pow(a, b);
    }
}
