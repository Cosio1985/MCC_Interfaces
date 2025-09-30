import java.util.ArrayList;
import java.util.List;


public class DiscoDuro<T> implements IConectable, IAlmacenamiento<T> {

    // Lista para almacenar los datos (simula el espacio del disco duro)
    private List<T> datosAlmacenados;
    
    // Estado de conexión del disco
    private boolean conectado;

    /**
     * Constructor del disco duro con capacidad por defecto
     */
    public DiscoDuro(int capacidad) {
        this.datosAlmacenados = new ArrayList<>();
        this.conectado = false;
    }

    // --- Implementación de IConectable ---
    
    @Override
    public void Conectar() {
        if (!conectado) {
            conectado = true;
            System.out.println("Disco Duro conectado y montado en el sistema.");
        } else {
            System.out.println(" El disco duro ya está conectado.");
        }
    }

    @Override
    public void Desconectar() {
        if (conectado) {
            conectado = false;
            System.out.println(" Disco Duro desmontado de forma segura.");
        } else {
            System.out.println(" El disco duro ya está desconectado.");
        }
    }

    // --- Implementación de IAlmacenamiento<T> ---
    
    @Override
    public void Guardar(T dato) {
        if (!conectado) {
            System.out.println(" Error: El disco duro no está conectado. Conecte primero el dispositivo.");
            return;
        }
        
        datosAlmacenados.add(dato);
        System.out.println(" Archivo guardado en disco duro: " + dato.toString());
    }

    @Override
    public List<T> LeerTodo() {
        if (!conectado) {
            System.out.println(" Error: El disco duro no está conectado.");
            return new ArrayList<>();
        }
        
        System.out.println("\n Leyendo archivos del disco duro...");
        return new ArrayList<>(datosAlmacenados); // Retorna una copia para proteger los datos originales
    }

    // --- Métodos adicionales específicos del disco duro ---
    
    /**
     * Verifica si el disco duro está conectado
     * @return true si está conectado, false en caso contrario
     */
    public boolean estaConectado() {
        return conectado;
    }

}