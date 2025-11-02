package br.edu.atitus.gabriel_magalhaes.zoo_digital.app;
import br.edu.atitus.gabriel_magalhaes.zoo_digital.animais.*;
import br.edu.atitus.gabriel_magalhaes.zoo_digital.comportamentos.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ZooDigitalApp {
    private static final List<Animal> animais = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = Input.scanInt("Escolha uma opção: ", scanner);

            switch (opcao) {
                case 1 -> cadastrarAnimal();
                case 2 -> listarTodosAnimais();
                case 3 -> listarAnimaisCorredores();
                case 4 -> listarAnimaisNadadores();
                case 5 -> listarAnimaisVoadores();
                case 6 -> listarAnimaisPredadores();
                case 7 -> exibirTotalAnimais();
                case 0 -> System.out.println("Saindo do sistema...");
                default -> System.out.println("Opção inválida!");
            }

            if (opcao != 0) {
                System.out.println("\nPressione ENTER para continuar");
                scanner.nextLine();
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=== ZOO DIGITAL ===");
        System.out.println("1 - Cadastrar Animal");
        System.out.println("2 - Listar Todos os Animais");
        System.out.println("3 - Listar Animais Corredores");
        System.out.println("4 - Listar Animais Nadadores");
        System.out.println("5 - Listar Animais Voadores");
        System.out.println("6 - Listar Animais Predadores");
        System.out.println("7 - Exibir Total de Animais");
        System.out.println("0 - Sair");
    }

    private static void cadastrarAnimal() {
        System.out.println("\n=== CADASTRAR ANIMAL ===");
        System.out.println("Escolha o tipo do animal:");
        System.out.println("1 - Mamífero");
        System.out.println("2 - Ave");
        System.out.println("3 - Réptil");
        System.out.println("4 - Peixe");

        int tipo = Input.scanInt("Tipo: ", scanner);
        String nome = Input.scanString("Nome: ", scanner);
        int idade = Input.scanInt("Idade: ", scanner);

        Animal animal;

        switch (tipo) {
            case 1 -> animal = criarMamifero(nome, idade);
            case 2 -> animal = criarAve(nome, idade);
            case 3 -> animal = criarReptil(nome, idade);
            case 4 -> animal = criarPeixe(nome, idade);
            default -> {
                System.out.println("Tipo inválido!");
                return;
            }
        }

        if (animal != null) {
            animais.add(animal);
            System.out.println("Animal cadastrado com sucesso!");
        } else {
            System.out.println("Animal não cadastrado.");
        }
    }

    private static Animal criarMamifero(String nome, int idade) {
        System.out.println("\nEscolha a espécie:");
        System.out.println("1 - Cachorro");
        System.out.println("2 - Gato");
        System.out.println("3 - Vaca");
        System.out.println("4 - Golfinho");

        int especie = Input.scanInt("Espécie: ", scanner);

        boolean temPelo = Input.scanString("Tem pelo? (S/N): ", scanner).equalsIgnoreCase("S");

        return switch (especie) {
            case 1 -> new Cachorro(nome, idade);
            case 2 -> new Gato(nome, idade, temPelo);
            case 3 -> new Vaca(nome, idade, temPelo);
            case 4 -> new Golfinho(nome, idade);
            default -> {
                System.out.println("Espécie inválida!");
                yield null;
            }
        };
    }

    private static Animal criarAve(String nome, int idade) {
        System.out.println("\nEscolha a espécie:");
        System.out.println("1 - BeijaFlor");
        System.out.println("2 - Coruja");
        System.out.println("3 - Pato");
        System.out.println("4 - Pinguim");

        int especie = Input.scanInt("Espécie: ", scanner);

        String corPenas = Input.scanString("Cor das penas: ", scanner);

        return switch (especie) {
            case 1 -> new BeijaFlor(nome, idade, corPenas);
            case 2 -> new Coruja(nome, idade, corPenas);
            case 3 -> new Pato(nome, idade, corPenas);
            case 4 -> new Pinguim(nome, idade, corPenas);
            default -> {
                System.out.println("Espécie inválida!");
                yield null;
            }
        };
    }

    private static Animal criarReptil(String nome, int idade) {
        System.out.println("\nEscolha a espécie:");
        System.out.println("1 - Crocodilo");
        System.out.println("2 - Dragão de Komodo");
        System.out.println("3 - Iguana");
        System.out.println("4 - Lagarto");

        int especie = Input.scanInt("Espécie: ", scanner);

        return switch (especie) {
            case 1 -> new Crocodilo(nome, idade);
            case 2 -> new DragaoComodo(nome, idade);
            case 3 -> new Iguana(nome, idade);
            case 4 -> new Lagarto(nome, idade);
            default -> {
                System.out.println("Espécie inválida!");
                yield null;
            }
        };
    }

    private static Animal criarPeixe(String nome, int idade) {
        System.out.println("\nEscolha a espécie:");
        System.out.println("1 - Koi");
        System.out.println("2 - Salmão");
        System.out.println("3 - Traira");
        System.out.println("4 - Peixe Morcego");

        int especie = Input.scanInt("Espécie: ", scanner);

        String tipoAgua = Input.scanString("Tipo de água (doce/salgada): ", scanner);

        return switch (especie) {
            case 1 -> new Koi(nome, idade, tipoAgua);
            case 2 -> new Salmao(nome, idade, tipoAgua);
            case 3 -> new Traira(nome, idade);
            case 4 -> new PeixeMorcego(nome, idade);
            default -> {
                System.out.println("Espécie inválida!");
                yield null;
            }
        };
    }

    private static void listarTodosAnimais() {
        System.out.println("\n=== TODOS OS ANIMAIS ===");
        if (animais.isEmpty()) {
            System.out.println("Nenhum animal cadastrado.");
            return;
        }

        for (Animal animal : animais) {
            exibirDadosAnimal(animal);
            animal.emitirSom();
            animal.comer();
            System.out.println("---");
        }
    }

    private static void listarAnimaisCorredores() {
        System.out.println("\n=== ANIMAIS CORREDORES ===");
        boolean encontrou = false;

        for (Animal animal : animais) {
            if (animal instanceof Corredor) {
                encontrou = true;
                exibirDadosAnimal(animal);
                ((Corredor) animal).correr();
                System.out.println("---");
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum animal corredor encontrado.");
        }
    }

    private static void listarAnimaisNadadores() {
        System.out.println("\n=== ANIMAIS NADADORES ===");
        boolean encontrou = false;

        for (Animal animal : animais) {
            if (animal instanceof Nadador) {
                encontrou = true;
                exibirDadosAnimal(animal);
                ((Nadador) animal).nadar();
                System.out.println("---");
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum animal nadador encontrado.");
        }
    }

    private static void listarAnimaisVoadores() {
        System.out.println("\n=== ANIMAIS VOADORES ===");
        boolean encontrou = false;

        for (Animal animal : animais) {
            if (animal instanceof Voador) {
                encontrou = true;
                exibirDadosAnimal(animal);
                ((Voador) animal).voar();
                System.out.println("---");
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum animal voador encontrado.");
        }
    }

    private static void listarAnimaisPredadores() {
        System.out.println("\n=== ANIMAIS PREDADORES ===");
        boolean encontrou = false;

        for (Animal animal : animais) {
            if (animal instanceof Predador) {
                encontrou = true;
                exibirDadosAnimal(animal);
                ((Predador) animal).cacar();
                System.out.println("---");
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum animal predador encontrado.");
        }
    }

    private static void exibirTotalAnimais() {
        System.out.println("\n=== TOTAL DE ANIMAIS ===");
        System.out.println("Total de animais no zoológico: " + Animal.getContador());
    }

    private static void exibirDadosAnimal(Animal animal) {
        System.out.println("Nome: " + animal.getNome());
        System.out.println("Idade: " + animal.getIdade() + " anos");
        System.out.println("Espécie: " + animal.getEspecie());
        System.out.println("Tipo: " + animal.getClass().getSimpleName());

        if (animal instanceof Mamifero mamifero) {
            System.out.println("Tem pelo: " + (mamifero.isTemPelo() ? "Sim" : "Não"));
        }
        if (animal instanceof Ave ave) {
            System.out.println("Cor das penas: " + ave.getCorPenas());
        }
        if (animal instanceof Peixe peixe) {
            System.out.println("Tipo de água: " + peixe.getTipoAgua());
        }
    }
}