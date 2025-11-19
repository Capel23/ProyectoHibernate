package refugio.service;

import refugio.dao.AnimalDAO;
import refugio.model.Animal;
import refugio.model.EstadoAnimal;

import java.util.List;

public class AnimalService {
    private final AnimalDAO animalDAO = new AnimalDAO();

    public void registrarAnimal(Animal animal) {
        animalDAO.save(animal);
    }

    public List<Animal> buscarPorEspecie(String especie) {
        return animalDAO.findByEspecie(especie);
    }

    public void actualizarEstado(Long id, String nuevoEstado) {
        Animal animal = animalDAO.findById(id);
        if (animal != null) {
            try {
                EstadoAnimal estado = EstadoAnimal.valueOf(nuevoEstado.toUpperCase());
                animal.setEstado(estado);
                animalDAO.update(animal);
                System.out.println("✅ Estado actualizado a: " + estado);
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Estado no válido. Usa: RECIEN_ABANDONADO, TIEMPO_EN_REFUGIO o PROXIMAMENTE_EN_ACOGIDA");
            }
        } else {
            System.out.println("❌ Animal con ID " + id + " no encontrado.");
        }
    }

    public void eliminarAnimal(Long id) {
        Animal animal = animalDAO.findById(id);
        if (animal != null) {
            animalDAO.delete(animal);
            System.out.println("✅ Animal eliminado: " + animal.getNombre());
        } else {
            System.out.println("❌ Animal con ID " + id + " no encontrado.");
        }
    }

    public List<Animal> listarTodos() {
        return animalDAO.findAll();
    }
}