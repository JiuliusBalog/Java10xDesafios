package POO;

public class Uchiha extends Ninja{
    String specialSkill = "Chidori";

    public void mostrarSpecialSkill(){
        System.out.println("AAAAAAAH " + specialSkill);
    }

    public void mostrarInformacoes(){
        System.out.println("Nome: " + nome + "\nIdade: " + idade + "\nMissão: " + missao + "\nNível de Dificuldade: " + nivelDificuldade + "\nStatus da missão: " + statusMissao + "\nHabilidade Especial: " + specialSkill);
    }
}
