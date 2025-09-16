package modelo;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Usuario {


    private String nome;
    private String email;
    private LocalDate dataDeNascimento;
    private String telefoneCelular;
    private List<Evento> eventosConfirmados;


    public Usuario(String nome, String email, LocalDate dataDeNascimento, String telefoneCelular) {
        this.nome = nome;
        this.email = email;
        this.dataDeNascimento = dataDeNascimento;
        this.telefoneCelular = telefoneCelular;
        this.eventosConfirmados = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDataDeNascimento() {
        return dataDeNascimento;
    }

    public void setDataDeNascimento(LocalDate dataDeNascimento) {
        this.dataDeNascimento = dataDeNascimento;
    }

    public String getTelefoneCelular() {
        return telefoneCelular;
    }

    public void setTelefoneCelular(String telefoneCelular) {
        this.telefoneCelular = telefoneCelular;
    }

    public List<Evento> getEventosConfirmados() {
        return eventosConfirmados;
    }

    public void confirmarEvento(Evento evento) {
        eventosConfirmados.add(evento);
    }

    public void cancelarEvento(Evento evento) {
        eventosConfirmados.remove(evento);
    }

    @Override
    public String toString() {
        return "Nome: " + nome + "\n" +
                "Email: " + email + "\n" +
                "Data de Nascimento: " + dataDeNascimento + "\n" +
                "Telefone: " + telefoneCelular + "\n" +
        "Eventos confirmados: " + eventosConfirmados.size();
    }

}
