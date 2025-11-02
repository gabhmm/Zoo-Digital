package br.edu.atitus.gabriel_magalhaes.zoo_digital.animais;

import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.Nadador;

public class Iguana extends Reptil implements Nadador, Corredor {

    public Iguana(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + "Esta fazendo sons");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + "Esta comendo bixinhos");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + "Esta correndo para se proteger");

    }

    @Override
    public void nadar() {
        System.out.println(getNome() + "Esta nadando rapido");

    }
}