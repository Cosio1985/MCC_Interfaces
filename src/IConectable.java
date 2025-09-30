/**
 * Interfaz IConectable
 * 
 * Define el contrato para dispositivos que pueden establecer y terminar conexiones.
 * Esta interfaz proporciona una abstracción común para cualquier dispositivo
 * que requiera operaciones de conexión y desconexión, como dispositivos USB para este ejemplo
 * 
 * Objetivo:
 * - Establecer un protocolo estándar para la gestión de conexiones
 * - Permitir el polimorfismo entre diferentes tipos de dispositivos conectables
 * - Garantizar que todos los dispositivos implementen las operaciones básicas de conexión
 * 
 * @author Sistema de Almacenamiento
 * @version 1.0
 */
public interface IConectable {
    
    void Conectar();
    
   
    void Desconectar();
}