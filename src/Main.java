import entities.Champion;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner in = new Scanner(System.in);

        // Lutador 1
        System.out.println("Digite os dados do primeiro campeão:");
        System.out.print("Nome: ");
        String nome1 = in.nextLine();
        System.out.print("Vidal inicial: ");
        int vida1 = in.nextInt();
        System.out.print("Ataque: ");
        int ataque1 = in.nextInt();
        System.out.print("Aarmadura: ");
        int armadura1 = in.nextInt();
        in.nextLine();

        Champion c1 = new Champion(nome1, vida1, ataque1, armadura1);

        // Lutador 2
        System.out.println("\nDigite os dados do segundo campeão:");
        System.out.print("Nome: ");
        String nome2 = in.nextLine();
        System.out.print("Vidal inicial: ");
        int vida2 = in.nextInt();
        System.out.print("Ataque: ");
        int ataque2 = in.nextInt();
        System.out.print("Armadura: ");
        int armadura2 = in.nextInt();

        Champion c2 = new Champion(nome2, vida2, ataque2, armadura2);

        System.out.print("\nQuantos turnos você deseja executar? : ");
        int resp = in.nextInt();

        for (int i = 0; i < resp; i++) {
            System.out.println("\nResultado do turno " + (i + 1) + ":");
            c1.takeDamage(c2);
            c2.takeDamage(c1);
            System.out.println(c1);
            System.out.println(c2);
        }

        System.out.println("\nFIM DO COMBATE");

    }
}