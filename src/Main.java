import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

        static String nombreArchivo(String tipo) {
            LocalDate hoy = LocalDate.now();
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd_MM_yyyy");
            return tipo + "_Empleados_Fecha_" + hoy.format(fmt) + ".txt";
        }

        static void escribirArchivo(List<Funcionario> lista, String tipo) throws FileNotFoundException {
            String archivo = nombreArchivo(tipo);
            PrintStream ps = new PrintStream(new File(archivo));

            for (Funcionario f : lista) {
                String horaStr = f.getHora().format(DateTimeFormatter.ofPattern("HH:mm"));
                String linea = "Rut: " + f.getRut()
                        + " | Nombre: " + f.getNombre()
                        + " | Hora de " + tipo.toLowerCase() + ": " + horaStr;

                if (tipo.equals("Ingreso")) {
                    LocalTime limite = LocalTime.of(8, 30);
                    if (f.getHora().isAfter(limite)) {
                        linea += " [ATRASO]";
                    }
                }
                if (tipo.equals("Salida")) {
                    LocalTime limite = LocalTime.of(17, 0);
                    if (f.getHora().isAfter(limite)) {
                        long minutosTotales = Duration.between(limite, f.getHora()).toMinutes();
                        long horas   = minutosTotales / 60;
                        long minutos = minutosTotales % 60;
                        linea += " [TIEMPO EXTRA: " + horas + "h " + minutos + "m]";
                    }
                }

                ps.println(linea);
            }
            ps.close();
            System.out.println("Archivo guardado: " + archivo);
        }

        static void leerArchivo(String tipo) throws FileNotFoundException {
            String archivo = nombreArchivo(tipo);
            File file = new File(archivo);

            if (!file.exists()) {
                System.out.println("No existe el archivo: " + archivo);
                return;
            }

            System.out.println("\n--- Contenido de " + archivo + " ---");
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            sc.close();
        }

        public static void main(String[] args) {
            Scanner teclado = new Scanner(System.in);

            System.out.print("¿Cuántos funcionarios desea registrar? ");
            int n = Integer.parseInt(teclado.nextLine().trim());

            List<Funcionario> ingresos = new ArrayList<>();
            List<Funcionario> salidas  = new ArrayList<>();

            DateTimeFormatter fmtHora = DateTimeFormatter.ofPattern("HH:mm");

            for (int i = 1; i <= n; i++) {
                System.out.println("\n--- Funcionario " + i + " ---");

                System.out.print("RUT (ej: 12.345.678-9): ");
                String rut = teclado.nextLine().trim();

                System.out.print("Nombre completo: ");
                String nombre = teclado.nextLine().trim();

                System.out.print("Hora de ingreso (HH:mm): ");
                LocalTime horaIngreso = LocalTime.parse(teclado.nextLine().trim(), fmtHora);

                System.out.print("Hora de salida  (HH:mm): ");
                LocalTime horaSalida = LocalTime.parse(teclado.nextLine().trim(), fmtHora);

                ingresos.add(new Funcionario(rut, nombre, horaIngreso));
                salidas.add(new Funcionario(rut, nombre, horaSalida));
            }
            try {
                escribirArchivo(ingresos, "Ingreso");
                escribirArchivo(salidas,  "Salida");

                leerArchivo("Ingreso");
                leerArchivo("Salida");

            } catch (FileNotFoundException e) {
                System.out.println("Error al manejar el archivo: " + e.getMessage());
            }

            teclado.close();
        }

}