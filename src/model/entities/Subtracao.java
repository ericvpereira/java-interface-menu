package model.entities;

public class Subtracao implements Operacao{

    @Override
    public double executar(double a, double b) {
        return a-b;
    }
}
