public class Instrumento {
    enum Forma{
        TEST,ESCALA,CUESTIONARIO
    }
    enum Condicion{
        ESTRES,ANSIEDAD,AMBOS
    }
    enum Tipo{
        IDENTIFICAR,MANEJAR
    }
    private String autor;
    private Tipo tipo;
    private String nombre;
    private Boolean validez;
    private Boolean confiabilidad;
    private int cita;
    private int clave;
    private Forma forma;
    private Condicion condicion;

    public Instrumento(String autor,Tipo tipo, String nombre, Boolean validez, Boolean confiabilidad, int cita, int clave, Forma forma, Condicion condicion) {
        this.autor = autor;
        this.tipo = tipo;
        this.nombre = nombre;
        this.validez = validez;
        this.confiabilidad = confiabilidad;
        this.cita = cita;
        this.clave = clave;
        this.forma = forma;
        this.condicion = condicion;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public Tipo getTipo() {
        return tipo;
    }
    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Boolean getValidez() {
        return validez;
    }
    public void setValidez(Boolean validez) {
        this.validez = validez;
    }
    public Boolean getConfiabilidad() {
        return confiabilidad;
    }
    public void setConfiabilidad(Boolean confiabilidad) {
        this.confiabilidad = confiabilidad;
    }
    public int getCita() {
        return cita;
    }
    public void setCita(int cita) {
        this.cita = cita;
    }
    public int getClave() {
        return clave;
    }
    public void setClave(int clave) {
        this.clave = clave;
    }
    public Forma getForma() {
        return forma;
    }
    public void setForma(Forma forma) {
        this.forma = forma;
    }
    public Condicion getCondicion() {
        return condicion;
    }
    public void setCondicion(Condicion condicion) {
        this.condicion = condicion;
    }

    public String toString(){
        return "Autor: "+autor+" Tipo: "+tipo+" Nombre: "+nombre+" Validez: "+validez+" Confiabilidad: "+confiabilidad+" Cita: "+cita+" Clave: "+clave+" Forma: "+forma+" Condicion: "+condicion ;
    }
}

