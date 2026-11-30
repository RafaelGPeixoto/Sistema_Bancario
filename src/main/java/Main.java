import model.Conta;
import model.ContaCorrente;
import model.ContaPoupanca;
import service.Banco;

public class Main {
    public static void main(String[] args) {

        Banco banco = new Banco();

        ContaCorrente cc = new ContaCorrente("001","Rafael");
        ContaPoupanca cp = new ContaPoupanca("002", "Maria");

        banco.adcionarContas(cc);
        banco.adcionarContas(cp);

        Conta contaRafael = banco.BuscarPorNumero("001");
        if (contaRafael != null){
            contaRafael.depositar(300.0);
            System.out.println("CC Encontrada");
        }

        Conta contaMaria = banco.BuscarPorNumero("002");
        if (contaRafael != null && contaMaria != null){
            contaRafael.transferir(100.0,contaMaria);
            System.out.println("CP Encontrada");
        }

        System.out.println("Saldo Rafael (CC) " + contaRafael.getSaldo());
        System.out.println("Saldo Maria (CP) " + contaMaria.getSaldo());


    }
}
