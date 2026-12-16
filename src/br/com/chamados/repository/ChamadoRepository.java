package br.com.chamados.repository;

import br.com.chamados.model.Chamado;

public interface ChamadoRepository {
    void salvar(Chamado chamado);
     Chamado[] listarTodos();
     Chamado buscarPorId(long id);
}
