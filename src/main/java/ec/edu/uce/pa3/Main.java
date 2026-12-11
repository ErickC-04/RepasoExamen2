package ec.edu.uce.pa3;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa3.pedidos.application.AsignaturaService;
import ec.edu.uce.pa3.pedidos.application.EstudianteService;
import ec.edu.uce.pa3.pedidos.domain.model.Asignatura;
import ec.edu.uce.pa3.pedidos.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private AsignaturaService asignaturaService;

    @Inject
    private EstudianteService estudianteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        Asignatura asignatura1 = new Asignatura();
        asignatura1.setCodigo("ASIG-001");
        asignatura1.setNombre("Programacion Avanzada");
        asignatura1.setNivel(4);
        asignatura1.setCreditos(4);
        asignatura1.setFecha(LocalDate.now());

        this.asignaturaService.crear(asignatura1);

        Asignatura asignatura2 = new Asignatura();
        asignatura2.setCodigo("ASIG-002");
        asignatura2.setNombre("Programacion Basica");
        asignatura2.setNivel(2);
        asignatura2.setCreditos(3);
        asignatura2.setFecha(LocalDate.now());

        this.asignaturaService.crear(asignatura2);

        Asignatura asignatura3 = new Asignatura();
        asignatura3.setCodigo("ASIG-003");
        asignatura3.setNombre("Base de Datos");
        asignatura3.setNivel(4);
        asignatura3.setCreditos(4);
        asignatura3.setFecha(LocalDate.now());

        this.asignaturaService.crear(asignatura3);

        Optional<Asignatura> encontrada =
                this.asignaturaService.leer(asignatura1.getId());

        if (encontrada.isPresent()) {
            System.out.println("Asignatura encontrada: " + encontrada.get());

            encontrada.get().setCreditos(5);

            this.asignaturaService.actualizar(encontrada.get());

            System.out.println("Asignatura actualizada: " + encontrada.get());
        }

        System.out.println("CONSULTA 1: ASIGNATURAS POR NIVEL");

        List<Asignatura> nivel =
                this.asignaturaService.buscarPorNivel(4);

        for (Asignatura a : nivel) {
            System.out.println(a);
        }

        System.out.println("CONSULTA 2: ASIGNATURAS POR NOMBRE");

        List<Asignatura> nombre =
                this.asignaturaService.buscarPorNombre("Programacion");

        for (Asignatura a : nombre) {
            System.out.println(a);
        }

        System.out.println("CONSULTA 3: TOTAL DE ASIGNATURAS");

        List<Asignatura> todas =
                this.asignaturaService.BuscarPorTodo();

        System.out.println("Total de asignaturas: " + todas.size());

        this.asignaturaService.eliminar(asignatura3.getId());

        System.out.println("Asignatura eliminada correctamente");


        System.out.println("AUDITORIA 1: CREAR ESTUDIANTE");

        Estudiante estudiante = new Estudiante();
        estudiante.setNombre("Erick");
        estudiante.setApellido("Capa");

        this.estudianteService.crear(estudiante);

        System.out.println("Estudiante creado: " + estudiante);


        System.out.println("AUDITORIA 2: ACTUALIZAR ESTUDIANTE");

        estudiante.setNombre("Erick Adrian");

        this.estudianteService.actualizar(estudiante);

        System.out.println("Estudiante actualizado: " + estudiante);


        System.out.println("AUDITORIA 3: ELIMINAR ESTUDIANTE");

        this.estudianteService.eliminar(estudiante.getId());

        System.out.println("Estudiante eliminado correctamente");

        return 0;
    }
}