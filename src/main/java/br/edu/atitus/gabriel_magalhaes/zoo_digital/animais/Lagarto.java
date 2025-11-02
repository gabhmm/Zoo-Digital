package br.edu.atitus.gabriel_magalhaes.zoo_digital.animais;

import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.Predador;

public class Lagarto extends Reptil implements Predador {
    public Lagarto(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + "Esta fazendo barulhos");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + "Esta comendo");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + "esta caçando");
    }
}
