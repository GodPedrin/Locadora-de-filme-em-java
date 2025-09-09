package model;

import java.time.LocalDate;

public class Locacao {
    private Cliente cliente;
    private Filme filme;
    private LocalDate dataLocacao;
    private LocalDate dataDevolucao;

    public Locacao(Cliente cliente, Filme filme, LocalDate dataLocacao, LocalDate dataDevolucao) {
        this.cliente = cliente;
        this.filme = filme;
        this.dataLocacao = dataLocacao;
        this.dataDevolucao = dataDevolucao;
    }

    @Override
    public String toString() {
        return "Locacao: " + cliente.getNome() + " alugou '" + filme.getTitulo() +
               "' em " + dataLocacao + " até " + dataDevolucao;
    }
}

