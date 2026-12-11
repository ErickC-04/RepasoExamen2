package ec.edu.uce.pa3.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa3.pedidos.domain.model.Asignatura;
import ec.edu.uce.pa3.pedidos.domain.repository.AsignaturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class AsignaturaRepositoryImpl implements AsignaturaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Asignatura asignatura) {
        this.entityManager.persist(asignatura);
    }

    @Override
    public Optional<Asignatura> read(Integer id) {
        Asignatura asignatura = this.entityManager.find(Asignatura.class, id);
        return Optional.ofNullable(asignatura);
    }

    @Override
    public void update(Asignatura asignatura) {
        this.entityManager.merge(asignatura);
    }

    @Override
    public void delete(Integer id) {
        Optional<Asignatura> asignatura = this.read(id);
        asignatura.ifPresent(this.entityManager::remove);
    }

    @Override
    public List<Asignatura> readByNumer(Integer nivel) {

        TypedQuery<Asignatura> query = this.entityManager
                .createQuery("SELECT a FROM Asignatura a WHERE a.nivel = :nivel", Asignatura.class);
        query.setParameter("nivel", nivel);
        return query.getResultList();
    }

    @Override
    public List<Asignatura> readByNombre(String nombre) {
        CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Asignatura> miQuery = miBuilder.createQuery(Asignatura.class);
        Root<Asignatura> entidad = miQuery.from(Asignatura.class);
        Predicate condicion = miBuilder.like(entidad.get("nombre"), "%" + nombre + "%");
        miQuery.select(entidad).where(condicion);
        TypedQuery<Asignatura> query = this.entityManager.createQuery(miQuery);
        return query.getResultList();
    }

    @Override
    public List<Asignatura> readAll() {
        TypedQuery<Asignatura> query = this.entityManager.createQuery(
                "SELECT a FROM Asignatura a",
                Asignatura.class);

        return query.getResultList();
    }

}
