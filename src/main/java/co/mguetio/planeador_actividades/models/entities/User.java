package co.mguetio.planeador_actividades.models.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "usuarios")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @NotBlank //Validar que el campo no sea vacío (String) @NotEmpty, ademas de @NotBlank que valida que no sea un espacio en blanco y oara los demoas tipos @NotNull
    @Size(min = 3, max = 20) // Tambien se puede agregar un numero minimo y maximo de caracteres del string
    @Column(name = "nombre")
    private String name;

    @NotBlank
    @Column(name = "apellido")
    private String lastname;

    @OneToMany(mappedBy = "user" , cascade = CascadeType.ALL, orphanRemoval = true) 
    @JsonManagedReference
    private List <Task> tasks;

    // Método para agregar una tarea y mantener la relación sincronizada
    public void addTask(Task task) {
        tasks.add(task);
        task.setUser(this);
    }

    // Método para eliminar una tarea y mantener la relación sincronizada
    public void removeTask(Task task) {
        tasks.remove(task);
        task.setUser(null);
    }
}
