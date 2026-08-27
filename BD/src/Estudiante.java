public class Estudiante {

    private int id;
    private String nombre;
    private String carrera;
    private String facultad;
    private double indice;
    private String fechanacimiento;
    private String fechaingreso;
    private String sexo;

    public Estudiante(int id, String nombre, String carrera,
                      String facultad, double indice,
                      String fechanacimiento,
                      String fechaingreso,
                      String sexo) {

        this.id = id;
        this.nombre = nombre;
        this.carrera = carrera;
        this.facultad = facultad;
        this.indice = indice;
        this.fechanacimiento = fechanacimiento;
        this.fechaingreso = fechaingreso;
        this.sexo = sexo;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    public String getFacultad() {
        return facultad;
    }

    public double getIndice() {
        return indice;
    }

    public String getFechanacimiento() {
        return fechanacimiento;
    }

    public String getFechaingreso() {
        return fechaingreso;
    }

    public String getSexo() {
        return sexo;
    }
}