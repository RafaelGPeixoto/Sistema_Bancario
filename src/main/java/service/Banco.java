package service;

import model.Conta;

import java.util.ArrayList;
import java.util.List;

public class Banco {

    private List<Conta> contas;

    public Banco(){
        this.contas = new ArrayList<>();
    }

    public void adcionarContas(Conta conta){
        this.contas.add(conta);
    }

    public Conta BuscarPorNumero(String numero){
        for (Conta c : this.contas){
            if (c.getNumero().equals(numero)){
                return c;
            }
        };
        return null;
    }

}
