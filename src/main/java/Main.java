import model.Conta;
import model.ContaCorrente;
import model.ContaPoupanca;

public class Main {
    static void main(String[] args) {

        ContaCorrente cc = new ContaCorrente("001","Rafael");
        ContaPoupanca cp = new ContaPoupanca("002", "Maria");

        cc.depositar(200.0);

        boolean sucesso = cc.transferir(100.0,cp);

        System.out.println("Transferencia Realizada? " + sucesso);
        System.out.println("Saldo Rafael (CC) " + cc.getSaldo());
        System.out.println("Saldo Maria (CP) " + cp.getSaldo());


    }
}
