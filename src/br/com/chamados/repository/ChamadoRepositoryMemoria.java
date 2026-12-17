package br.com.chamados.repository;

import br.com.chamados.exception.ChamadoNaoEncontradoException;
import br.com.chamados.model.Chamado;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class ChamadoRepositoryMemoria implements ChamadoRepository {

    private LinkedHashMap<Long, Chamado> chamados = new LinkedHashMap<>();

    @Override
    public void salvar(Chamado chamado) {
        chamados.put(chamado.getId(), chamado);
    }

    @Override
    public List<Chamado> listarTodos() {
        return new ArrayList<>(chamados.values());
    }

    @Override
    public Chamado buscarPorId(long id) {
        Chamado chamado = chamados.get(id);

        if (chamado == null) {
            throw new ChamadoNaoEncontradoException("Chamado com ID " + id + " não encontrado.");
        }
        return chamado;
    }
}
