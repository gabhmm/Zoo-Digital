package br.edu.atitus.gabriel_magalhaes.zoo_digital.animais;

public class Vaca extends Mamifero{
    public Vaca(String nome, int idade, boolean temPelo) {
        super(nome, idade, temPelo);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + "Esta mugindo");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + "Esta comendo pasto");
    }
}