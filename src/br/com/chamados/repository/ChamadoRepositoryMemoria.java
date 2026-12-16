package br.com.chamados.repository;

import br.com.chamados.model.Chamado;

public class ChamadoRepositoryMemoria implements ChamadoRepository {

    private Chamado[] chamados = new Chamado[10];
    private int contador = 0;

    @Override
    public void salvar(Chamado chamado) {
        if (contador < chamados.length) {
            chamados[contador] = chamado;
            contador++;
        }
    }

    @Override
    public Chamado[] listarTodos() {
        return this.chamados;
    }

    @Override
    public Chamado buscarPorId(long id) {
        for (Chamado chamado : chamados) {
            if (chamado != null && chamado.getId() == id) {
                return chamado;
            }
        }
        return null;
    }
}
