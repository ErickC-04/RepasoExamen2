package ec.edu.uce.pa3.pedidos.application;

import java.util.Optional;

import ec.edu.uce.pa3.pedidos.domain.model.Estudiante;
import ec.edu.uce.pa3.pedidos.domain.repository.EstudianteRepository;
import ec.edu.uce.pa3.pedidos.infraestructure.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    @MedirTiempo
    public void crear(Estudiante estudiante) {
        this.estudianteRepository.create(estudiante);
    }

    public Optional<Estudiante> buscarPorId(Integer id) {
        return this.estudianteRepository.read(id);
    }

    @MedirTiempo
    public void actualizar(Estudiante estudiante) {
        this.estudianteRepository.update(estudiante);
    }

    @MedirTiempo
    public void eliminar(Integer id) {
        this.estudianteRepository.delete(id);
    }
}