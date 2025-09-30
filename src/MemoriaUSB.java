import java.util.ArrayList;
import java.util.List;

// Esta clase es genérica y usa el mismo parámetro de tipo <T> que la interfaz IAlmacenamiento
public class MemoriaUSB<T> implements IConectable, IAlmacenamiento<T> {

    // Se puede observar que utilizamos un List<T> para almacenar los datos
    private List<T> datosAlmacenados;

    public MemoriaUSB() {
        this.datosAlmacenados = new ArrayList<>();
    }

    // --- Implementación de IConectable ---
    @Override
    public void Conectar() {
        System.out.println("\nLa Memoria USB se ha conectado. Está lista para la transferencia de datos.\n");
    }

    @Override
    public void Desconectar() {
        System.out.println("\nLa Memoria USB se ha desconectado de forma segura.");
    }

    // --- Implementación de IAlmacenamiento<T> ---
    @Override
    public void Guardar(T dato) {
        datosAlmacenados.add(dato);
        System.out.println("Dato guardado: " + dato.toString());
    }

    @Override
    public List<T> LeerTodo() {
        System.out.println("\n Leyendo todos los datos del dispositivo...\n");
        return datosAlmacenados;
    }
}