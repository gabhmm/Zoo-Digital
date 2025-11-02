package br.edu.atitus.gabriel_magalhaes.zoo_digital.animais;

import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.Predador;

public class Crocodilo extends Reptil implements Predador, Nadador, Corredor {
    public Crocodilo(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + "Esta rugindo");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + "Esta comendo");

    }

    @Override
    public void correr() {
        System.out.println(getNome() + "Esta correndo atras de uma presa");

    }

    @Override
    public void nadar() {
        System.out.println(getNome() + "Esta nadando para se esconder");

    }

    @Override
    public void cacar() {
        System.out.println(getNome() + "Esta caçando");

    }
}
