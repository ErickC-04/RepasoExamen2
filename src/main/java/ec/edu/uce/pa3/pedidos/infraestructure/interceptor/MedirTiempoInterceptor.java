package ec.edu.uce.pa3.pedidos.infraestructure.interceptor;

import java.time.LocalDateTime;
import java.util.Arrays;

import ec.edu.uce.pa3.pedidos.domain.model.Auditoria;
import ec.edu.uce.pa3.pedidos.domain.repository.AuditoriaRepository;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@MedirTiempo
@Priority(Interceptor.Priority.APPLICATION)
public class MedirTiempoInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {

        LocalDateTime fecha = LocalDateTime.now();

        String argumentos = Arrays.toString(context.getParameters());

        long inicio = System.currentTimeMillis();

        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();

        Auditoria auditoria = new Auditoria();

        String nombreMetodo = context.getMethod().getName();

        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setArgumentos(argumentos);
        auditoria.setFechaHoraEjecucion(fecha);
        auditoria.setTiempoEjecucionMs(fin - inicio);

        this.auditoriaRepository.create(auditoria);

        System.out.println("Metodo: " + nombreMetodo);
        System.out.println("Argumentos: " + argumentos);
        System.out.println("Fecha: " + fecha);
        System.out.println("Tiempo de ejecucion: " + (fin - inicio) + " ms");

        return resultado;
    }
}