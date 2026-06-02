import java.time.LocalTime;

public class Funcionario {
    private String rut;
    private String nombre;
    private LocalTime hora;

    public Funcionario(String rut, String nombre, LocalTime hora){
        this.nombre= nombre;
        this.rut= rut;
        this.hora= hora;
    }

    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalTime getHora() {
        return hora;
    }
}
