
package br.com.helpdesk.repository;

import br.com.helpdesk.model.Chamado;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Stateless
public class ChamadoRepository {

    @PersistenceContext(unitName = "HelpDeskPU")
    private EntityManager entityManager;

    // Cadastrar um chamado
    public Chamado salvar(Chamado chamado) {
        entityManager.persist(chamado);
        return chamado;
    }

    // Listar todos os chamados
    public List<Chamado> listarTodos() {
        return entityManager.createQuery(
                "SELECT c FROM Chamado c ORDER BY c.dataAbertura DESC",
                Chamado.class
        ).getResultList();
    }

    // Buscar chamado pelo ID
    public Chamado buscarPorId(Long id) {
        return entityManager.find(Chamado.class, id);
    }

    // Atualizar um chamado
    public Chamado atualizar(Chamado chamado) {
        return entityManager.merge(chamado);
    }

    // Excluir um chamado
    public void excluir(Long id) {
        Chamado chamado = buscarPorId(id);

        if (chamado != null) {
            entityManager.remove(chamado);
        }
    }
}
