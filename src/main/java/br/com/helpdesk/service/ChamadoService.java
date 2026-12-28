
package br.com.helpdesk.service;

import br.com.helpdesk.model.Chamado;
import br.com.helpdesk.repository.ChamadoRepository;
import jakarta.ejb.Stateless;
import jakarta.ejb.EJB;

import java.util.List;

@Stateless
public class ChamadoService {

    @EJB
    private ChamadoRepository chamadoRepository;

    // Cadastrar um chamado
    public Chamado cadastrar(Chamado chamado) {

        validarChamado(chamado);

        chamado.setStatus("ABERTO");

        return chamadoRepository.salvar(chamado);
    }

    // Listar todos os chamados
    public List<Chamado> listarTodos() {
        return chamadoRepository.listarTodos();
    }

    // Buscar chamado pelo ID
    public Chamado buscarPorId(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }

        return chamadoRepository.buscarPorId(id);
    }

    // Atualizar um chamado
    public Chamado atualizar(Long id, Chamado dadosAtualizados) {

        Chamado chamadoExistente = buscarPorId(id);

        if (chamadoExistente == null) {
            return null;
        }

        validarChamado(dadosAtualizados);

        chamadoExistente.setTitulo(dadosAtualizados.getTitulo());
        chamadoExistente.setDescricao(dadosAtualizados.getDescricao());
        chamadoExistente.setSolicitante(dadosAtualizados.getSolicitante());

        return chamadoRepository.atualizar(chamadoExistente);
    }

    // Atualizar status
    public Chamado atualizarStatus(Long id, String novoStatus) {

        Chamado chamado = buscarPorId(id);

        if (chamado == null) {
            return null;
        }

        if (!List.of("ABERTO", "EM_ANDAMENTO", "CONCLUIDO")
                .contains(novoStatus)) {
            throw new IllegalArgumentException("Status inválido.");
        }

        chamado.setStatus(novoStatus);

        return chamadoRepository.atualizar(chamado);
    }

    // Excluir um chamado
    public boolean excluir(Long id) {

        Chamado chamado = buscarPorId(id);

        if (chamado == null) {
            return false;
        }

        chamadoRepository.excluir(id);

        return true;
    }

    // Validar os dados do chamado
    private void validarChamado(Chamado chamado) {

        if (chamado == null) {
            throw new IllegalArgumentException("Chamado não informado.");
        }

        if (chamado.getTitulo() == null ||
                chamado.getTitulo().isBlank()) {
            throw new IllegalArgumentException("O título é obrigatório.");
        }

        if (chamado.getTitulo().length() > 150) {
            throw new IllegalArgumentException("O título deve ter no máximo 150 caracteres.");
        }

        if (chamado.getDescricao() == null ||
                chamado.getDescricao().isBlank()) {
            throw new IllegalArgumentException("A descrição é obrigatória.");
        }

        if (chamado.getSolicitante() == null ||
                chamado.getSolicitante().isBlank()) {
            throw new IllegalArgumentException("O solicitante é obrigatório.");
        }

        if (chamado.getSolicitante().length() > 100) {
            throw new IllegalArgumentException("O solicitante deve ter no máximo 100 caracteres.");
        }
    }
}
