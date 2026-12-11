package ec.edu.uce.pa3.pedidos.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table ( name = "asignaturas")
public class Asignatura {

    @Id
    @SequenceGenerator(name ="asignatura_seq" , sequenceName = "asignatura_seq_db" , allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE , generator = "asignatura_seq" )
    @Column(name = "asig_id")
    private Integer id ;
    @Column(name = "asig_codigo")
    private String codigo ;
    @Column(name = "asig_nombre")
    private String nombre ;
    @Column(name = "asig_nivel")
    private Integer nivel ;
    @Column(name = "asig_creditos")
    private Integer creditos ;
    @Column(name = "asig_fecha")
    private LocalDate fecha ;


     public Asignatura(Integer id, String codigo, String nombre, Integer nivel, Integer creditos, LocalDate fecha) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.nivel = nivel;
        this.creditos = creditos;
        this.fecha = fecha;
    }
    public Asignatura() {
    }
    
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Integer getNivel() {
        return nivel;
    }
    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }
    public Integer getCreditos() {
        return creditos;
    }
    public void setCreditos(Integer creditos) {
        this.creditos = creditos;
    }
   
    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    @Override
    public String toString() {
        return "Asignatura [id=" + id + ", codigo=" + codigo + ", nombre=" + nombre + ", nivel=" + nivel + ", creditos="
                + creditos + ", fecha=" + fecha + "]";
    }

}
