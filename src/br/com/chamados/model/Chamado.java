package br.com.chamados.model;

import java.time.LocalDateTime;

public class Chamado {
    private long id;
    private String titulo;
    private String descricao;
    private StatusChamado status;
    private Usuario solicitante;
    private LocalDateTime dataAbertura;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public StatusChamado getStatus() {
        return status;
    }

    public void setStatus(StatusChamado status) {
        this.status = status;
    }

    public Usuario getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Usuario solicitante) {
        this.solicitante = solicitante;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDateTime dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public Chamado(long id, String titulo, String descricao, Usuario solicitante) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.solicitante = solicitante;
        this.status = StatusChamado.ABERTO;
        this.dataAbertura = LocalDateTime.now();
    }

    public boolean iniciarAtendimento() {
        if (this.status == StatusChamado.ABERTO) {
            this.status = StatusChamado.EM_ATENDIMENTO;
            return true;
        }
        else {
            System.out.println("\nChamado não esta aberto");
            return false;
        }
    }

    public boolean concluir() {
        if (this.status == StatusChamado.EM_ATENDIMENTO) {
            this.status = StatusChamado.CONCLUIDO;
            return true;
        }
        else {
            System.out.println("\nChamado não esta em atendimento");
            return false;
        }
    }

    @Override
    public String toString() {
        return "Chamado:" +
                "\nsolicitante = " + solicitante.getName() +
                "\n    id = " + id +
                "\n    titulo =' " + titulo + '\'' +
                "\n    dataAbertura = " + dataAbertura +
                "\n    status = " + status +
                "\n    descricao =' " + descricao + '\'';
    }
}