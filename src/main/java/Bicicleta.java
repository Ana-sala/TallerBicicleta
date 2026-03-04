public class Bicicleta {
    private int id;
    private String marca;
    private String serial;
    private int idCliente; // dueño

    public Bicicleta(int id, String marca, String serial, int idCliente) {
        this.id = id;
        this.marca = marca;
        this.serial = serial;
        this.idCliente = idCliente;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    @Override
    public String toString() {
        return "Bicicleta{" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", serial='" + serial + '\'' +
                ", idCliente=" + idCliente +
                '}';
    }
}
