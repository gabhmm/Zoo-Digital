package br.edu.atitus.gabriel_magalhaes.zoo_digital.animais;

import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.Predador;

public class Cachorro extends Mamifero implements Nadador, Corredor, Predador {


    public Cachorro(String nome, int idade) {
        super(nome, idade, true);
    }


    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está latindo");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo sua ração");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo atrás da bolinha");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando estilo cachorrinho");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + "Esta correndo atras de um gatinho");
    }
}