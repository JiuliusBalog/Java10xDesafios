package POO;

public class Main {
    public static void main(String[] args) {
        Uchiha Sasuke = new Uchiha();

        Sasuke.nome = "Sasuke Uchiha";
        Sasuke.idade = 13;
        Sasuke.missao = "Vingar o clã Uchiha";
        Sasuke.nivelDificuldade = "Rank S";
        Sasuke.statusMissao = "Em execução";
        Sasuke.specialSkill = "Chidori";

        Sasuke.mostrarInformacoes();
        Sasuke.specialSkill = Sasuke.specialSkill.toUpperCase();
        Sasuke.mostrarSpecialSkill();
    }
}
