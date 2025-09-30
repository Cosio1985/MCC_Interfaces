import java.util.List;

public class AlmacenamientoApp {
    public static void main(String[] args) {
        System.out.println("\n\r--- SAG : SISTEMA DE ALMACENAMIENTO GENERICO ---");

        // vamos a crear una instancia de MemoriaUSB que almacene archivos de tipo String.
        // es importante que definamos el tipo en la instanciación: <String>.
        MemoriaUSB<String> usbAlmacenamiento = new MemoriaUSB<>();

        // Con las siguientes dos líneas se observa que se usan las interfaces como tipos de referencia para demostrar desacoplamiento
        IConectable dispositivoConectable = usbAlmacenamiento;
        IAlmacenamiento<String> almacenamientoGenerico = usbAlmacenamiento;
        
        // llamado para conectar el dispositivo.
        dispositivoConectable.Conectar();

        // Podemos guardar varios archivos 
        almacenamientoGenerico.Guardar("MiDocumentoNuevo.pdf");
        almacenamientoGenerico.Guardar("Foto_Graduacion.jpg");
        almacenamientoGenerico.Guardar("Reporte_Clientes.xlsx");

        // En esta sección se aplica la lectura y visualización de todos archivos.
        List<String> archivos = almacenamientoGenerico.LeerTodo();
        for (String archivo : archivos) {
            System.out.println("---> Archivo: " + archivo);
        }
        
        // Finalmente se desconecta el dispositivo.
        dispositivoConectable.Desconectar();
        
        System.out.println("\n============================================================");
        System.out.println("           PROBANDO DISCO DURO");
        System.out.println("============================================================");
        
        // Crear una instancia de DiscoDuro con capacidad personalizada
        DiscoDuro<String> discoDuro = new DiscoDuro<String>(50);
        
        // Usar las interfaces para demostrar polimorfismo
        IConectable dispositivoDisco = discoDuro;
        IAlmacenamiento<String> almacenamientoDisco = discoDuro;
        
        // Conectar el disco duro
        dispositivoDisco.Conectar();
        
        // Guardar archivos en el disco duro
        System.out.println("\n--- Guardando archivos en disco duro --- \n");
        almacenamientoDisco.Guardar("Sistema_Operativo.iso");
        almacenamientoDisco.Guardar("Base_Datos_Mysql.sql");
        almacenamientoDisco.Guardar("Video_Conferencia.mp4");
        almacenamientoDisco.Guardar("Respaldo_Sistema.zip");
        
        // Mostrar información del disco duro
        System.out.println("\n--- Información del disco duro ---");
     
        // Leer todos los archivos del disco duro
        System.out.println("\n--- Archivos en disco duro ---");
        List<String> archivosDisco = almacenamientoDisco.LeerTodo();
        for (String archivo : archivosDisco) {
            System.out.println("Archivo: " + archivo);
        }
        
        // Desconectar el disco duro
        dispositivoDisco.Desconectar();
 
        System.out.println("\n--- LA SIMULACIÓN HA FINALIZADO ---\n");
    }
}