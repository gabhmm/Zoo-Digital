package br.edu.atitus.gabriel_magalhaes.zoo_digital.animais;

public class Coruja extends Ave{
    public Coruja(String nome, int idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + "Esta fazendo hu-huuu");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + "Esta comendo pequenos roedores");
    }
}
