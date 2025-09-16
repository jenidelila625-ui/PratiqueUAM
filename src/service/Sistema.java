package service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.*;

import modelo.Evento;
import modelo.Usuario;
import modelo.CategoriaEvento;

public class Sistema {

    private List<Evento> eventos;
    private List<Usuario> usuarios;

    public Sistema() {
        eventos = new ArrayList<>();
        usuarios = new ArrayList<>();

    }

    // métodos para genrenciar usuários
    public void cadastrarUsuario(Scanner input) {

        System.out.println("Digite o nome do usuário");
        String nome = input.nextLine();

        System.out.println("Digite o e-mail do usuário");
        String email = input.nextLine();

        System.out.println("Digite a Data de Nascimento do usuário (dd/MM/yyyy)");
        String dataInput = input.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dataDeNascimento = LocalDate.parse(dataInput, formatter);

        System.out.println("Digite o Telefone do usuário");
        String telefoneCelular = input.nextLine();

        Usuario usuario = new Usuario(nome, email, dataDeNascimento, telefoneCelular);

        usuarios.add(usuario);

        System.out.println("Usuário cadastrado com sucesso!");

    }

    // métodos para gerenciar eventos
    public void cadastrarEventos(Scanner input) {

        System.out.println("Digite o nome do evento pretendido");
        String nome = input.nextLine();

        System.out.println("Digite o endereço do evento");
        String endereco = input.nextLine();

        CategoriaEvento categoria = null;
        while (categoria == null) {
            try {
                System.out.println("Digite a categoria do evento - SHOW, FESTA, ESPORTE, TEATRO, OUTROS:");
                String categoriaInput = input.nextLine().toUpperCase();
                categoria = CategoriaEvento.valueOf(categoriaInput);
            } catch (IllegalArgumentException e) {
                System.out.println("Categoria inválida! Tente novamente.");
            }
        }

        System.out.println("Digite a data e hora do evento (dd/MM/yyyy HH:mm)");
        String dataHoraInput = input.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime horario = LocalDateTime.parse(dataHoraInput, formatter);

        System.out.println(" Digite a descrição do evento");
        String descricao = input.nextLine();

        Evento evento = new Evento(nome, endereco, categoria, horario, descricao);
        eventos.add(evento);

        System.out.println("Evento cadastrado com sucesso!");
    }
       public void listaEventos (){
           if (eventos.isEmpty()) {
               System.out.println("Nenhum evento cadastrado.");
               return;
           }

           // Ordena usando Collections.sort (sem lambda)
           java.util.Collections.sort(eventos, new java.util.Comparator<Evento>() {
               @Override
               public int compare(Evento e1, Evento e2) {
                   return e1.getHorario().compareTo(e2.getHorario());
               }
           });

           System.out.println("\n--- Lista de Eventos ---");
           for (Evento e : eventos) {
               System.out.println(e); // vai chamar o toString() de Evento
           }
       }
    public void confirmarParticipacao(Usuario usuario, Evento evento) {
        usuario.confirmarEvento(evento);
        System.out.println("Participação confirmada!");
    }

    public void cancelarParticipacao(Usuario usuario, Evento evento) {
        usuario.cancelarEvento(evento);
        System.out.println("Participação cancelada!");
    }
    public void listarEventosAtuais() {
        LocalDateTime agora = LocalDateTime.now();
        for (Evento e : eventos) {
            if (e.getHorario().isBefore(agora) && e.getHorario().plusHours(3).isAfter(agora)) {
                System.out.println("Evento acontecendo agora:\n" + e);
            }
        }
    }
    public void salvarEventos(String arquivo) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(arquivo))) {
            for (Evento e : eventos) {
                // Salva os dados separados por ";"
                pw.println(e.getNome() + ";" + e.getEndereco() + ";" + e.getCategoria() + ";" +
                        e.getHorario() + ";" + e.getDescricao());
            }
            System.out.println("Eventos salvos com sucesso!");
        } catch (IOException ex) {
            System.out.println("Erro ao salvar eventos: " + ex.getMessage());
        }
    }
    public void carregarEventos(String arquivo) {
        try (Scanner sc = new Scanner(new File(arquivo))) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
            while (sc.hasNextLine()) {
                String[] dados = sc.nextLine().split(";");
                String nome = dados[0];
                String endereco = dados[1];
                CategoriaEvento categoria = CategoriaEvento.valueOf(dados[2]);
                LocalDateTime horario = LocalDateTime.parse(dados[3], formatter);
                String descricao = dados[4];
                eventos.add(new Evento(nome, endereco, categoria, horario, descricao));
            }
            System.out.println("Eventos carregados com sucesso!");
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo de eventos não encontrado. Um novo arquivo será criado ao salvar.");
        }
    }
}


