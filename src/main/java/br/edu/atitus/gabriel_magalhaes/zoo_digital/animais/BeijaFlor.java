package br.edu.atitus.gabriel_magalhaes.zoo_digital.animais;

public class BeijaFlor extends Ave {
    public BeijaFlor(String nome, int idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + "Getnome Esta cantando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + "Esta comendo flores");
    }
}