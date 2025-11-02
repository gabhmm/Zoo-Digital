package br.edu.atitus.gabriel_magalhaes.zoo_digital.animais;

import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.Predador;

public class DragaoComodo extends Reptil implements Predador, Corredor, Nadador {
    public DragaoComodo(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + "Esta rugindo");

    }

    @Override
    public void comer() {
        System.out.println(getNome() + "Esta comendo um veado");

    }

    @Override
    public void correr() {
        System.out.println(getNome() + "Esta correndo de um cacador");

    }

    @Override
    public void nadar() {
        System.out.println(getNome() + "Esta nadando para pegar uma presa");

    }

    @Override
    public void cacar() {
        System.out.println(getNome() + "Esta cacando um veado");

    }
}
