package ec.edu.uce.pa3.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa3.pedidos.domain.model.Asignatura;


public interface AsignaturaRepository {


    public void create (Asignatura asignatura) ; 
    public Optional <Asignatura > read(Integer id) ;
    public void update (Asignatura asignatura) ;
    public void delete (Integer id) ;
    public  List <Asignatura > readByNumer(Integer numero) ;
    public  List <Asignatura > readByNombre(String nombre) ;
    public List <Asignatura> readAll();

}
