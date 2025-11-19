package refugio.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "animales")
public class Animal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String nombre;
    @Column(nullable = false, length = 50)
    private String especie;
    @Column(nullable = false)
    private int edad;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private EstadoAnimal estado;
    @Column(columnDefinition = "TEXT")
    private String descripcionPerdida;
    @ManyToMany
    @JoinTable(
            name = "animal_clasificacion",
            joinColumns = @JoinColumn(name = "animal_id"),
            inverseJoinColumns = @JoinColumn(name = "clasificacion_id")
    )
    private Set<Clasificacion> clasificaciones = new HashSet<>();
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "persona_id")
    private Persona dueño;

    public Animal() {}
    public Animal(String nombre, String especie, int edad, String descripcionPerdida) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.descripcionPerdida = descripcionPerdida;
        this.estado = EstadoAnimal.RECIEN_ABANDONADO;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public EstadoAnimal getEstado() { return estado; }
    public void setEstado(EstadoAnimal estado) { this.estado = estado; }
    public String getDescripcionPerdida() { return descripcionPerdida; }
    public void setDescripcionPerdida(String descripcionPerdida) { this.descripcionPerdida = descripcionPerdida; }
    public Set<Clasificacion> getClasificaciones() { return clasificaciones; }
    public void setClasificaciones(Set<Clasificacion> clasificaciones) { this.clasificaciones = clasificaciones; }
    public Persona getDueño() { return dueño; }
    public void setDueño(Persona dueño) { this.dueño = dueño; }

    @Override
    public String toString() {
        return String.format("%s (%s) | Edad: %d | Estado: %s",
                nombre, especie, edad,
                estado.toString().replace("_", " ").toLowerCase()
        );
    }
}