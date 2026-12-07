import model.Conta;
import model.ContaCorrente;
import model.ContaPoupanca;
import service.Banco;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcao = 0;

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


        while (opcao != 6){
            System.out.println("\n=== Menu Bancário");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir");
            System.out.println("5 - Consultar Saldo");
            System.out.println("6 - Sair");
            System.out.println("Escolha uma Opção");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Opção Criar Conta selecionada");
                    break;
                case 2:
                    System.out.println("Opção Depositar selecionada");
                    break;
                case 3:
                    System.out.println("Opção Sacar selecionada");
                    break;
                case 4:
                    System.out.println("Opção Transferir selecionada");
                    break;
                case 5:
                    System.out.println("Opção Consultar Saldo selecionada");
                    System.out.println("Digite o Número da Conta: ");
                    String numConsulta = sc.nextLine();

                    Conta contaConsulta = banco.BuscarPorNumero(numConsulta);
                    if (contaConsulta != null){
                        System.out.println("Titular: " + contaConsulta.getTitular());
                        System.out.println("Saldo atual: R$ " + contaConsulta.getSaldo());
                    } else {
                        System.out.println("Conta não encontrada");
                    }
                    break;
                case 6:
                    System.out.println("Encerrando Operação...");
                    break;
            }
        }

        sc.close();

        System.out.println("Saldo Rafael (CC) " + contaRafael.getSaldo());
        System.out.println("Saldo Maria (CP) " + contaMaria.getSaldo());


    }
}
