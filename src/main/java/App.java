import refugio.dao.ClasificacionDAO;
import refugio.model.Animal;
import refugio.model.Clasificacion;
import refugio.service.AnimalService;
import refugio.util.HibernateUtil;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AnimalService animalService = new AnimalService();
        ClasificacionDAO clasificacionDAO = new ClasificacionDAO();

        if (clasificacionDAO.findAll().isEmpty()) {
            clasificacionDAO.save(new Clasificacion("MAM", "Mamífero"));
            clasificacionDAO.save(new Clasificacion("CAR", "Carnívoro"));
            clasificacionDAO.save(new Clasificacion("HER", "Herbívoro"));
        }

        int opcion;
        do {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("REFUGIO MUNICIPAL");
            System.out.println("=".repeat(50));
            System.out.println("   1.Registrar nuevo animal");
            System.out.println("   2.Buscar por especie");
            System.out.println("   3.Actualizar estado");
            System.out.println("   4.Listar todos los animales");
            System.out.println("   5.Eliminar un animal");
            System.out.println("   0. Salir");
            System.out.print(" Elige una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Especie: ");
                    String especie = scanner.nextLine();
                    System.out.print("Edad: ");
                    int edad = 0;
                    try { edad = Integer.parseInt(scanner.nextLine()); } catch (Exception ignored) {}
                    System.out.print("Descripción de cómo se perdió: ");
                    String desc = scanner.nextLine();
                    Animal nuevo = new Animal(nombre, especie, edad, desc);
                    animalService.registrarAnimal(nuevo);
                    System.out.println("Animal registrado con ID: " + nuevo.getId());
                    break;

                case 2:
                    System.out.print("Especie a buscar: ");
                    String especieBuscada = scanner.nextLine();
                    var resultados = animalService.buscarPorEspecie(especieBuscada);
                    if (resultados.isEmpty()) {
                        System.out.println("No se encontraron animales de especie '" + especieBuscada + "'");
                    } else {
                        System.out.println("Encontrados " + resultados.size() + " animal(es):");
                        resultados.forEach(System.out::println);
                    }
                    break;

                case 3:
                    System.out.print("ID del animal: ");
                    try {
                        Long id = Long.parseLong(scanner.nextLine());
                        System.out.print("Nuevo estado: ");
                        String estadoStr = scanner.nextLine();
                        animalService.actualizarEstado(id, estadoStr);
                    } catch (Exception e) {
                        System.out.println("ID inválido.");
                    }
                    break;

                case 4:
                    var todos = animalService.listarTodos();
                    if (todos.isEmpty()) {
                        System.out.println("El refugio está vacío.");
                    } else {
                        System.out.println("Animales en el refugio (" + todos.size() + "):");
                        todos.forEach(System.out::println);
                    }
                    break;

                case 5:
                    System.out.print("ID del animal a eliminar: ");
                    try {
                        Long id = Long.parseLong(scanner.nextLine());
                        animalService.eliminarAnimal(id);
                    } catch (Exception e) {
                        System.out.println("ID inválido.");
                    }
                    break;

                case 0:
                    System.out.println("¡Gracias por ayudar a los animales!");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        HibernateUtil.shutdown();
        scanner.close();
    }
}