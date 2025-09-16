package main;
import java.util.Scanner;
import java.time.LocalDateTime;
import service.Sistema;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Sistema sistema = new Sistema();

        sistema.carregarEventos("events.data");
        boolean sair = false;

        while (!sair) {
            System.out.println("\n=== Sistema de Eventos ===");
            System.out.println("1. Cadastrar usuário");
            System.out.println("2. Cadastrar evento");
            System.out.println("3. Listar eventos");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1:
                    sistema.cadastrarUsuario(scanner);
                    break;
                case 2:
                    sistema.cadastrarEventos(scanner);
                    sistema.salvarEventos("events.data");
                    break;
                case 3:
                    sistema.listaEventos();
                    break;
                case 4:
                    System.out.println("Saindo do sistema...");
                    sistema.salvarEventos("events.data");
                    sair = true;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }

}