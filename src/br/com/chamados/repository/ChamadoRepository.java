package br.com.chamados.repository;

import br.com.chamados.model.Chamado;

import java.util.List;

public interface ChamadoRepository {
    void salvar(Chamado chamado);
     List<Chamado> listarTodos();
     Chamado buscarPorId(long id);
}
