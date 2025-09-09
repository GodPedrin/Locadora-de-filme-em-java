package service;

import model.Cliente;
import model.Filme;
import model.Locacao;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LocadoraService {
    private List<Filme> filmes = new ArrayList<>();
    private List<Cliente> clientes = new ArrayList<>();
    private List<Locacao> locacoes = new ArrayList<>();

    public void adicionarFilme(Filme filme) {
        filmes.add(filme);
    }

    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public Locacao alugarFilme(Cliente cliente, Filme filme) {
        if (filme.isDisponivel()) {
            filme.setDisponivel(false);
            Locacao locacao = new Locacao(cliente, filme, LocalDate.now(), LocalDate.now().plusDays(3));
            locacoes.add(locacao);
            return locacao;
        } else {
            System.out.println("O filme '" + filme.getTitulo() + "' já está alugado.");
            return null;
        }
    }

    public Cliente buscarClientePorNome(String nome) {
        for (Cliente c : clientes) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        return null;
    }

    public Filme buscarFilmePorTitulo(String titulo) {
        for (Filme f : filmes) {
            if (f.getTitulo().equalsIgnoreCase(titulo)) {
                return f;
            }
        }
        return null;
    }

    public void listarFilmes() {
        for (Filme f : filmes) {
            System.out.println(f);
        }
    }

    public void listarClientes() {
        for (Cliente c : clientes) {
            System.out.println(c);
        }
    }

    public void listarLocacoes() {
        for (Locacao l : locacoes) {
            System.out.println(l);
        }
    }
}

