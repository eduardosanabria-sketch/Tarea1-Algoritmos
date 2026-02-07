import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Coleccion {
    private ArrayList<Instrumento> coleccion;
    public Coleccion() {
        coleccion = new ArrayList<>();
    }
    public void agregarInstrumento(Instrumento instrumento) {
        coleccion.add(instrumento);
    }


    public List<Instrumento> getListaAutor(String autor){
        List<Instrumento> getListaAutor = coleccion.stream().filter(instrumento -> instrumento.getAutor().equalsIgnoreCase(autor)).toList();
        return getListaAutor;
    }

    public List<Instrumento> getListaTipo(Instrumento.Tipo tipo){
        List<Instrumento> getListaTipo = coleccion.stream().filter(instrumento -> instrumento.getTipo()==tipo).toList();
        return getListaTipo;
    }

    public List<Instrumento> getListaForma(Instrumento.Forma forma){
        List<Instrumento> getListaForma = coleccion.stream().filter(instrumento -> instrumento.getForma()==forma).toList();
        return getListaForma;
    }
    public List<Instrumento> getListaCondicion(Instrumento.Condicion condicion){
        List<Instrumento> getListaCondicion = coleccion.stream().filter(instrumento -> instrumento.getCondicion()==condicion).toList();
        return getListaCondicion;
    }

    public List<Instrumento> getListaValidezyConfiabilidad(){
        List<Instrumento> getListaVyC = coleccion.stream().filter(instrumento -> instrumento.getConfiabilidad() && instrumento.getValidez()).toList();
        return getListaVyC;
    }
    //consulta macabra para tarea: *Instrumentos de acuerdo a la condicion y si estan validados
    public List<Instrumento> getListaCondicionyValidez(Instrumento.Condicion condicion){
        List<Instrumento> getListaCyV = coleccion.stream().filter(instrumento -> instrumento.getCondicion()==condicion && instrumento.getValidez()).toList();
        return getListaCyV;
    }

    public void ordenarPorClave(){
        coleccion.stream().sorted(Comparator.comparingInt(Instrumento::getClave)).toList();
        mostrarLista(coleccion);
    }

    public void borrarInstrumentoClave(int clave){
        coleccion.removeIf(instrumento -> instrumento.getClave()==clave);
    }

    public void agregarInstrumentos(){
        coleccion.add(new Instrumento("Jose",Instrumento.Tipo.IDENTIFICAR,"Inventario ansiedad",true,false,2021,115,Instrumento.Forma.CUESTIONARIO,Instrumento.Condicion.ANSIEDAD));
        coleccion.add(new Instrumento("Antonio",Instrumento.Tipo.MANEJAR,"Inventario estres",true,true,2016,123,Instrumento.Forma.ESCALA,Instrumento.Condicion.ESTRES));
        coleccion.add(new Instrumento("Luis", Instrumento.Tipo.IDENTIFICAR, "Cuestionario Global", false, true, 2022, 103, Instrumento.Forma.CUESTIONARIO, Instrumento.Condicion.AMBOS));
        coleccion.add(new Instrumento("Ana", Instrumento.Tipo.MANEJAR, "Test Rápido", true, true, 2020, 104, Instrumento.Forma.TEST, Instrumento.Condicion.ANSIEDAD));
        coleccion.add(new Instrumento("Jose", Instrumento.Tipo.IDENTIFICAR, "Escala Laboral", false, false, 2023, 105, Instrumento.Forma.ESCALA, Instrumento.Condicion.ESTRES));
    }

    public void mostrarLista(List<Instrumento> lista){
        if(lista.isEmpty()){
            System.out.println("Lista Vacia");
        }else{
            lista.forEach(System.out::println);
        }
    }

}
