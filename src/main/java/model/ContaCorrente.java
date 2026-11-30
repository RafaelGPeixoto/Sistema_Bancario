package model;

public class ContaCorrente extends Conta{

    public ContaCorrente(String numero, String titular) {
        super(numero, titular);
    }

    @Override
    public boolean sacar(double valor) {
        return super.sacar(valor + 2.50);
    }
}
