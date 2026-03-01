import java.util.Scanner;

public class teste {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int opc = 0;

        System.out.println("Insira o tamanho do Array: ");
        int TamanhoArray = input.nextInt();

        String ninja[] = new String[TamanhoArray];

        while(opc != 9){

            System.out.println("----------SIGESHIN - Sistema de Gerenciamento Shinobi---------- \n1. Cadastrar novo Shinobi. \n2. Listar novo Shinobi. \n9. Fechar programa.");
            opc = input.nextInt();
            switch (opc){
                case 1: ninja = CadastroNinja(ninja);
                break;
                case 2: ListagemNinja(ninja);
                break;
                case 9: System.exit(0);
                break;
                default: System.err.println("Erro. Insira uma opção válida");
            }
        }
    }
    public static String [] CadastroNinja(String [] ninja){
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < ninja.length; i++) {
            System.out.println("Insira o nome do ninja a ser cadastrado: ");
            ninja[i] = input.nextLine();
        }

        return ninja;
    }

    public static void ListagemNinja(String [] ninja){
        System.out.println("----------Lista dos Ninjas cadastrados.----------");
        for (int i = 0; i < ninja.length; i++) {
            System.out.println(ninja[i]);
        }
    }
}


