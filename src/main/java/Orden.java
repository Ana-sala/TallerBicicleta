import java.util.ArrayList;

public class Orden {
    private int id;
    private int idBicicleta;
    private String descripcion;
    private EstadoOrden estado;
    private double manoObra;

    private ArrayList<Repuesto> repuestos = new ArrayList<>();

    public Orden(int id, int idBicicleta, String descripcion, double manoObra) {
        this.id = id;
        this.idBicicleta = idBicicleta;
        this.descripcion = descripcion;
        this.manoObra = manoObra;
        this.estado = EstadoOrden.RECIBIDA;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdBicicleta() {
        return idBicicleta;
    }

    public void setIdBicicleta(int idBicicleta) {
        this.idBicicleta = idBicicleta;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public EstadoOrden getEstado() {
        return estado;
    }

    public void setEstado(EstadoOrden estado) {
        this.estado = estado;
    }

    public double getManoObra() {
        return manoObra;
    }

    public void setManoObra(double manoObra) {
        this.manoObra = manoObra;
    }

    public ArrayList<Repuesto> getRepuestos() {
        return repuestos;
    }

    public void setRepuestos(ArrayList<Repuesto> repuestos) {
        this.repuestos = repuestos;
    }

    @Override
    public String toString() {
        return "Orden{" +
                "id=" + id +
                ", idBicicleta=" + idBicicleta +
                ", descripcion='" + descripcion + '\'' +
                ", estado=" + estado +
                ", manoObra=" + manoObra +
                ", repuestos=" + repuestos +
                '}';
    }

    public void agregarRepuesto(Repuesto r) {
        repuestos.add(r);
    }

    public double total() {
        double sumaRepuestos = 0;
        for (Repuesto r : repuestos) {
            sumaRepuestos += r.subtotal();
        }
        return manoObra + sumaRepuestos;
    }
}
}
