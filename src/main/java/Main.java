import model.Fine;
import repository.FinesRepositoryImpl;
import service.FinesService;
import service.FinesServiceImpl;
import storage.FinesStorageImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Creamos el servicio de multas inyectando sus dependencias: repositorio y almacenamiento
        FinesService service = new FinesServiceImpl(
                new FinesStorageImpl(),
                new FinesRepositoryImpl()
        );

        // Importar las multas desde un CSV
        service.importFromFile("data/fines.csv");

        // All the fines
        List<Fine> fines = service.findAll();
        fines.forEach(System.out::println);


        // 1.1. Dado un año y un mes facilitado por un usuario, informar del número de multas existentes en dicha fecha.

        // 1.2. Dado un año, indicar el número de multas totales existentes.
        // 1.3. Indicar cuál es el año que tiene más multas, y cuántas multas tiene ese año.
        // 1.4. Dado un mes, indicar en qué año se han realizado más multas.


    }
}
