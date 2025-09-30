import java.util.List;

/**
 * Define el contrato básico para dispositivos de almacenamiento que pueden
 * guardar y recuperar datos de cualquier tipo. 
 * 
 * El objetivo principal es establecer una abstracción común para diferentes tipos de
 * dispositivos de almacenamiento (USB, disco duro, memoria, etc.) que
 * puedan manejar cualquier tipo de dato.
 */
public interface IAlmacenamiento<T> {
    void Guardar(T dato);
    List<T> LeerTodo();
}