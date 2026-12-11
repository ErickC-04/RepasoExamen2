package ec.edu.uce.pa3.pedidos.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.pa3.pedidos.domain.model.Estudiante;
import ec.edu.uce.pa3.pedidos.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class EstudianteRepositoryImpl implements EstudianteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Estudiante estudiante) {
        this.entityManager.persist(estudiante);
    }

    @Override
    public Optional<Estudiante> read(Integer id) {
        return Optional.ofNullable(
                this.entityManager.find(Estudiante.class, id));
    }

    @Override
    public void update(Estudiante estudiante) {
        this.entityManager.merge(estudiante);
    }

    @Override
    public void delete(Integer id) {
        Optional<Estudiante> estudiante = this.read(id);
        estudiante.ifPresent(this.entityManager::remove);
    }
}