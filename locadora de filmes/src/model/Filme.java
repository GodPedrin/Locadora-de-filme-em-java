package model;

public class Filme {
    private String titulo;
    private boolean disponivel = true;

    public Filme(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "Filme: " + titulo + " | Disponível: " + disponivel;
    }
}