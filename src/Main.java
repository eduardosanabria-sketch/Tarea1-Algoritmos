import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Coleccion coleccion = new Coleccion();
    coleccion.agregarInstrumentos();
    int op=0;
        Scanner entrada = new Scanner(System.in);
        Scanner entrada2 = new Scanner(System.in);
        do{
            System.out.println("-----------------Menu-----------------");
            System.out.println("1.Instrumentos de un autor");
            System.out.println("2.Instrumentos por tipo");
            System.out.println("3.Instrumentos por forma");
            System.out.println("4.Instrumentos por condicion");
            System.out.println("5.Instrumentos por validez y confiabilidad");
            System.out.println("6.Instrumentos ordenados por clave");
            System.out.println("7.Instrumentos por condicion y validez");
            System.out.println("8.Eliminar por clave");
            System.out.println("9.Salir");
            op = Integer.parseInt(entrada.nextLine());
            switch (op){
                case 1:
                    System.out.println("Ingresa el nombre del autor");
                    String nombre=entrada.nextLine();
                    List<Instrumento> listaAutor = coleccion.getListaAutor(nombre);
                    coleccion.mostrarLista(listaAutor);
                break;
                case 2:
                    int opTipo = 0;
                    List<Instrumento> listaTipo= null;
                    do{
                        System.out.println("1.Identificar");
                        System.out.println("2.Manejar");
                        System.out.println("3.Regresar");
                        opTipo = Integer.parseInt(entrada.nextLine());
                        if(opTipo==1){
                            listaTipo= coleccion.getListaTipo(Instrumento.Tipo.IDENTIFICAR);
                            coleccion.mostrarLista(listaTipo);
                        } else if (opTipo==2) {
                            listaTipo= coleccion.getListaTipo(Instrumento.Tipo.MANEJAR);
                            coleccion.mostrarLista(listaTipo);
                        }

                    }while(opTipo!=3);
                break;
                case 3:
                    int opForma = 0;
                    List<Instrumento> listaForma= null;
                    do{
                        System.out.println("1.Test");
                        System.out.println("2.Escala");
                        System.out.println("2.Cuestionario");
                        System.out.println("4.Regresar");
                        opForma = Integer.parseInt(entrada.nextLine());
                        if(opForma==1){
                            listaTipo= coleccion.getListaForma(Instrumento.Forma.TEST);
                            coleccion.mostrarLista(listaTipo);
                        } else if (opForma==2) {
                            listaTipo= coleccion.getListaForma(Instrumento.Forma.ESCALA);
                            coleccion.mostrarLista(listaTipo);
                        } else if (opForma==3) {
                            listaTipo= coleccion.getListaForma(Instrumento.Forma.CUESTIONARIO);
                            coleccion.mostrarLista(listaTipo);
                        }
                    }while(opForma!=4);
                break;
                case 4:
                    int opCon = 0;
                    List<Instrumento> listaCon= null;
                    do{
                        System.out.println("1.Ansiedad");
                        System.out.println("2.Estres");
                        System.out.println("3.Ambos");
                        System.out.println("4.Regresar");
                        opCon = Integer.parseInt(entrada.nextLine());
                        if(opCon==1){
                            listaCon= coleccion.getListaCondicion(Instrumento.Condicion.ANSIEDAD);
                            coleccion.mostrarLista(listaCon);
                        } else if (opCon==2) {
                            listaCon= coleccion.getListaCondicion(Instrumento.Condicion.ESTRES);
                            coleccion.mostrarLista(listaCon);
                        } else if (opCon==3) {
                            listaCon= coleccion.getListaCondicion(Instrumento.Condicion.AMBOS);
                            coleccion.mostrarLista(listaCon);
                        }
                    }while(opCon!=4);
                break;
                case 5:
                    List<Instrumento> listaVyC=coleccion.getListaValidezyConfiabilidad();
                    coleccion.mostrarLista(listaVyC);
                break;
                case 6:
                    coleccion.ordenarPorClave();
                break;
                case 7:
                    int opConV = 0;
                    List<Instrumento> listaConyVal= null;
                    do{
                        System.out.println("1.Ansiedad");
                        System.out.println("2.Estres");
                        System.out.println("3.Ambos");
                        System.out.println("4.Regresar");
                        opConV = Integer.parseInt(entrada.nextLine());
                        if(opConV==1){
                            listaConyVal= coleccion.getListaCondicionyValidez(Instrumento.Condicion.ANSIEDAD);
                            coleccion.mostrarLista(listaConyVal);
                        } else if (opConV==2) {
                            listaConyVal= coleccion.getListaCondicionyValidez(Instrumento.Condicion.ESTRES);
                            coleccion.mostrarLista(listaConyVal);
                        } else if (opConV==3) {
                            listaConyVal= coleccion.getListaCondicionyValidez(Instrumento.Condicion.AMBOS);
                            coleccion.mostrarLista(listaConyVal);
                        }
                    }while(opConV!=4);
                break;
                case 8:
                    int clave = 0;
                    System.out.println("Ingresa la clave del instrumento que se desea borrar");
                    clave = Integer.parseInt(entrada.nextLine());
                    coleccion.borrarInstrumentoClave(clave);
                break;
            }
        }while(op!=9);

    }
}
