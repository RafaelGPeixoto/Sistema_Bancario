package model;

public class ContaPoupanca extends Conta{

    public ContaPoupanca(String numero, String titular) {
        super(numero, titular);
    }

    public void renderJuros(double taxaPercentual){
        if(taxaPercentual > 0){
        double rendimento = getSaldo() * (taxaPercentual / 100 );
        depositar(rendimento);
        }
    }

}
