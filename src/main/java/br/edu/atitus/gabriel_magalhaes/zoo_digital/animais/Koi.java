package br.edu.atitus.gabriel_magalhaes.zoo_digital.animais;

public class Koi extends Peixe{
    public Koi(String nome, int idade, String tipoAgua) {
        super(nome, idade, tipoAgua);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + "Esta grunhindo");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + "Esta comendo algas");
    }
}
