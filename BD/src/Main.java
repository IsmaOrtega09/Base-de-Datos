import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.sql.*;
import java.util.*;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

public class Main {

    private static final String ARCHIVO = "estudiantes.json";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private static final Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);

    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        int opcion;
        do {
            mostrarMenu();
            opcion = leerInt();
            switch (opcion) {
                case 1 -> crear();
                case 2 -> leerTodos();
                case 3 -> actualizar();
                case 4 -> eliminar();
                case 5 -> guardarEnDB();
                case 6 -> verDesdeDB();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opcion invalida. Intenta de nuevo.");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n========================================");
        System.out.println("   CRUD de Estudiantes - Archivo JSON   ");
        System.out.println("========================================");
        System.out.println("  Archivo: " + Path.of(ARCHIVO).toAbsolutePath());
        System.out.println("  1. Crear estudiante");
        System.out.println("  2. Ver todos los estudiantes");
        System.out.println("  3. Actualizar estudiante");
        System.out.println("  4. Eliminar estudiante");
        System.out.println("  ----------------------------------------");
        System.out.println("  5. Guardar archivo en base de datos");
        System.out.println("  6. Ver estudiantes desde base de datos");
        System.out.println("  ----------------------------------------");
        System.out.println("  0. Salir");
        System.out.println("========================================");
        System.out.print("Selecciona una opcion: ");
    }


    private static List<Estudiante> cargarArchivo() {
        try {
            if (!Files.exists(Path.of(ARCHIVO))) return new ArrayList<>();
            String json = Files.readString(Path.of(ARCHIVO));
            Type tipo = new TypeToken<List<Estudiante>>() {}.getType();
            List<Estudiante> lista = gson.fromJson(json, tipo);
            return lista != null ? lista : new ArrayList<>();
        } catch (Exception e) {
            System.out.println("Error al leer el archivo.");
            return new ArrayList<>();
        }
    }

    private static void guardarArchivo(List<Estudiante> lista) {
        try {
            Files.writeString(Path.of(ARCHIVO), gson.toJson(lista));
        } catch (Exception e) {
            System.out.println("Error al guardar el archivo.");
        }
    }

    // ─── CRUD ─────────────────────────────────────────────────────────────────

    private static void crear() {
        List<Estudiante> lista = cargarArchivo();

        System.out.print("ID (Enter para auto-generar): ");
        String idStr = sc.nextLine().trim();
        int id;
        if (idStr.isEmpty()) {
            id = lista.stream().mapToInt(Estudiante::getId).max().orElse(0) + 1;
            System.out.println("ID generado: " + id);
        } else {
            try {
                id = Integer.parseInt(idStr);
            } catch (NumberFormatException ex) {
                System.out.println("ID invalido. Debe ser un numero entero.");
                return;
            }
            for (Estudiante e : lista) {
                if (e.getId() == id) {
                    System.out.println("Ya existe un estudiante con ID " + id + ".");
                    return;
                }
            }
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Carrera: ");
        String carrera = sc.nextLine();
        System.out.print("Facultad: ");
        String facultad = sc.nextLine();
        System.out.print("Indice academico: ");
        double indice = leerDouble();
        System.out.print("Fecha de nacimiento (DD/MM/AAAA): ");
        String fechaNac = sc.nextLine();
        System.out.print("Fecha de ingreso (DD/MM/AAAA): ");
        String fechaIng = sc.nextLine();
        System.out.print("Sexo (M/F): ");
        String sexo = sc.nextLine();

        lista.add(new Estudiante(id, nombre, carrera, facultad, indice, fechaNac, fechaIng, sexo));
        guardarArchivo(lista);
        System.out.println("Estudiante creado correctamente.");
    }

    private static void leerTodos() {
        List<Estudiante> lista = cargarArchivo();
        if (lista.isEmpty()) {
            System.out.println("No hay estudiantes en el archivo.");
            return;
        }
        System.out.println("\n--- Estudiantes en archivo (" + lista.size() + ") ---");
        for (Estudiante e : lista) {
            imprimirEstudiante(e);
        }
    }

    private static void actualizar() {
        List<Estudiante> lista = cargarArchivo();

        System.out.print("ID del estudiante a actualizar: ");
        int id = leerInt();

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == id) {
                Estudiante viejo = lista.get(i);
                System.out.println("Deja en blanco para mantener el valor actual.");

                System.out.print("Nombre [" + viejo.getNombre() + "]: ");
                String nombre = sc.nextLine();

                System.out.print("Carrera [" + viejo.getCarrera() + "]: ");
                String carrera = sc.nextLine();

                System.out.print("Facultad [" + viejo.getFacultad() + "]: ");
                String facultad = sc.nextLine();

                System.out.print("Indice [" + viejo.getIndice() + "]: ");
                String indiceStr = sc.nextLine();

                System.out.print("Fecha nacimiento [" + viejo.getFechanacimiento() + "]: ");
                String fechaNac = sc.nextLine();

                System.out.print("Fecha ingreso [" + viejo.getFechaingreso() + "]: ");
                String fechaIng = sc.nextLine();

                System.out.print("Sexo [" + viejo.getSexo() + "]: ");
                String sexo = sc.nextLine();

                lista.set(i, new Estudiante(
                        id,
                        nombre.isEmpty()    ? viejo.getNombre()          : nombre,
                        carrera.isEmpty()   ? viejo.getCarrera()          : carrera,
                        facultad.isEmpty()  ? viejo.getFacultad()         : facultad,
                        indiceStr.isEmpty() ? viejo.getIndice()           : Double.parseDouble(indiceStr),
                        fechaNac.isEmpty()  ? viejo.getFechanacimiento()  : fechaNac,
                        fechaIng.isEmpty()  ? viejo.getFechaingreso()     : fechaIng,
                        sexo.isEmpty()      ? viejo.getSexo()             : sexo
                ));
                guardarArchivo(lista);
                System.out.println("Estudiante actualizado correctamente.");
                return;
            }
        }
        System.out.println("No se encontro estudiante con ID " + id + ".");
    }

    private static void eliminar() {
        List<Estudiante> lista = cargarArchivo();

        System.out.print("ID del estudiante a eliminar: ");
        int id = leerInt();

        boolean eliminado = lista.removeIf(e -> e.getId() == id);
        if (eliminado) {
            guardarArchivo(lista);
            System.out.println("Estudiante eliminado correctamente.");
        } else {
            System.out.println("No se encontro estudiante con ID " + id + ".");
        }
    }

    // ─── Base de datos ────────────────────────────────────────────────────────

    private static void guardarEnDB() {
        List<Estudiante> lista = cargarArchivo();
        if (lista.isEmpty()) {
            System.out.println("No hay estudiantes en el archivo para guardar.");
            return;
        }

        Connection conn = ConexionDB.conectar();
        if (conn == null) return;

        String sql = "INSERT INTO estudiante (id, nombre, carrera, facultad, indice, fechanacimiento, fechaingreso, sexo) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?) "
                   + "ON DUPLICATE KEY UPDATE "
                   + "nombre=VALUES(nombre), carrera=VALUES(carrera), facultad=VALUES(facultad), "
                   + "indice=VALUES(indice), fechanacimiento=VALUES(fechanacimiento), "
                   + "fechaingreso=VALUES(fechaingreso), sexo=VALUES(sexo)";

        try (conn; var ps = conn.prepareStatement(sql)) {
            for (Estudiante e : lista) {
                ps.setInt(1, e.getId());
                ps.setString(2, e.getNombre());
                ps.setString(3, e.getCarrera());
                ps.setString(4, e.getFacultad());
                ps.setDouble(5, e.getIndice());
                ps.setString(6, convertirFecha(e.getFechanacimiento()));
                ps.setString(7, convertirFecha(e.getFechaingreso()));
                ps.setString(8, e.getSexo());
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println(lista.size() + " estudiante(s) guardados en la base de datos.");
        } catch (Exception e) {
            System.out.println("Error al guardar en la base de datos.");
            e.printStackTrace();
        }
    }

    private static void verDesdeDB() {
        Connection conn = ConexionDB.conectar();
        if (conn == null) return;

        try (conn;
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM estudiante")) {

            boolean hayDatos = false;
            System.out.println("\n--- Estudiantes en base de datos ---");
            while (rs.next()) {
                hayDatos = true;
                imprimirEstudiante(new Estudiante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("carrera"),
                        rs.getString("facultad"),
                        rs.getDouble("indice"),
                        rs.getString("fechanacimiento"),
                        rs.getString("fechaingreso"),
                        rs.getString("sexo")
                ));
            }
            if (!hayDatos) System.out.println("La base de datos no tiene estudiantes.");
        } catch (Exception e) {
            System.out.println("Error al consultar la base de datos.");
            e.printStackTrace();
        }
    }

    // ─── Utilidades ───────────────────────────────────────────────────────────

    private static void imprimirEstudiante(Estudiante e) {
        System.out.println("----------------------------------");
        System.out.printf("ID:               %d%n",    e.getId());
        System.out.printf("Nombre:           %s%n",    e.getNombre());
        System.out.printf("Carrera:          %s%n",    e.getCarrera());
        System.out.printf("Facultad:         %s%n",    e.getFacultad());
        System.out.printf("Indice:           %.2f%n",  e.getIndice());
        System.out.printf("Fecha nacimiento: %s%n",    e.getFechanacimiento());
        System.out.printf("Fecha ingreso:    %s%n",    e.getFechaingreso());
        System.out.printf("Sexo:             %s%n",    e.getSexo());
    }

    private static String convertirFecha(String fecha) {
        if (fecha == null || !fecha.matches("\\d{2}/\\d{2}/\\d{4}")) return fecha;
        String[] partes = fecha.split("/");
        return partes[2] + "-" + partes[1] + "-" + partes[0];
    }

    private static int leerInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Ingresa un numero entero valido: ");
            }
        }
    }

    private static double leerDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Ingresa un numero decimal valido (usa punto): ");
            }
        }
    }
}
