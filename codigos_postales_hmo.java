import java.io.BufferedReader;  // Lee archivos línea por línea.
import java.io.FileReader;      // Lee archivos en forma de texto.
import java.io.IOException;     // El programa continúa con mensajes de error (si hay alguno) sin terminar el programa de forma abrupta.
import java.util.TreeMap;       // Almacena en pares la clave-valor, en este caso sería código postal - asentamiento.
import java.util.Map;           // Define cómo funciona el mapa.

public class codigos_postales_hmo {
    public static void main(String[] args) {
        String archivo = "C:/Users/angel/Downloads/codigos_postales_hmo.csv"; // archivo que se va a leer se guarda como variable string para
                                                                              // poder ser procesado.

        Map<String, Integer> contadorAsentamientos = new TreeMap<>();         // El TreeMap guarda el código postal y asentamiento, y lo imprime
                                                                              // en orden ascendente.

        String linea;   // Esta variable guarda cada línea que se procesa
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {  // El Try usa las excepciones y cierra el archivo 
                                                                                 // cuando el programa termine, FileReader para abrir el archivo 
                                                                                 // en modo lectura y BufferedReader para maximizar al FileReader.

            while ((linea = br.readLine()) != null) {  // Con BufferedReader es posible usar readline, y se inserta en un bucle While, 
                                                       // el !=null significa que se acaba hasta cuando no encuentre líneas.

                String[] columnas = linea.split(",");  // Para procesar cada línea se usa el split para separarlas.

                String codigoPostal = columnas[0].trim();    // Se recortan los espacios de la columna donde se encuentran los códigos postales, 
                                                             // la cual es la columna 0.

                contadorAsentamientos.put(codigoPostal, contadorAsentamientos.getOrDefault(codigoPostal, 0) + 1);
            }
        } catch (IOException e) {
            System.err.println("Error al abrir el archivo: " + e.getMessage());   // Al momento de ocurrir algún problema al abrir el 
                                                                                  // archivo, se reportará en la consola

        }
        for (Map.Entry<String, Integer> entry : contadorAsentamientos.entrySet()) {  //En el mapa se devuelven todos los clave - valor
            System.out.println("Código postal: " +entry.getKey() + " - Número de asentamientos: " + entry.getValue()); // Imprime los valores que 
                                                                                                                       // se tenían como postal y 
                                                                                                                       // asentamientos en forma de 
                                                                                                                       // lista.
        }
    }       
// Antes de comenzar el proyecto, se realizó una estimación del tiempo necesario para cada etapa. Se consideró que la lectura y comprensión 
// del conjunto de datos tomaría aproximadamente 30 minutos, ya que era necesario identificar cómo estaban organizadas las columnas del archivo CSV.
// Para la investigación sobre cómo leer archivos en Java y el uso de estructuras como TreeMap, se estimó alrededor de 1 hora. La codificación del 
// programa se estimó en 2 horas, mientras que las pruebas, correcciones y ajustes finales tomarían aproximadamente 1 hora. En total, el tiempo 
// estimado para completar el proyecto fue de alrededor de 4 horas y 30 minutos.

// Uno de los principales desafíos del proyecto fue comprender cómo leer y procesar archivos CSV en Java, ya que no se tenía experiencia previa 
// trabajando con lectura de archivos. Otro reto importante fue el uso de estructuras de datos como HashMap y Map para almacenar y contar los 
// códigos postales, debido a que solo se había trabajado anteriormente con estructuras más básicas. También representó una dificultad inicial 
// entender cómo recorrer el mapa para mostrar los resultados de manera ordenada y clara. Además, fue necesario tener cuidado con el formato del 
// archivo CSV para evitar errores al separar los datos.
}
