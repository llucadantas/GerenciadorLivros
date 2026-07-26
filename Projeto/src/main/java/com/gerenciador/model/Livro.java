package com.gerenciador.model;

public class Livro {
    private int id;
    private String titulo;
    private boolean status;

    public Livro(){

    }
    public Livro(boolean status, String titulo) {
        this.status = status;
        this.titulo = titulo;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitulo() {return titulo;}

    public boolean getStatus() {return status;}

    @Override
    public String toString() {
        return "Livro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", status=" + status +
                '}';
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
