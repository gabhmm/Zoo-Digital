package br.edu.atitus.gabriel_magalhaes.zoo_digital.animais;


public class Gato extends Mamifero {

    public Gato(String nome, int idade, boolean temPelo) {
        super(nome, idade, temPelo);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + "Esta miando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + "Esta comendo racao");
    }
}
