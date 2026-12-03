import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class Repositorio<T> {
    private List<T> listaT = new ArrayList<>();

    public void adicionar(T item){
        listaT.add(item);
    }

    public List<T> listar(){
        return listaT;
    }
    public T obter(int indice){
        return listaT.get(indice);
    }

    //interfaces funcionais
    public List<T> buscar(Predicate<T> criterio){
        //p -> p.getQntd() < 5
        //p -> p.getPreco() > 1000
        //p -> p.getCategoria().equals(x)
        Iterator<T> it = listaT.iterator();
        List<T> newLista = new ArrayList<>();
        while (it.hasNext()) {
            T item = it.next();
            if (criterio.test(item)) {
                newLista.add(item);
            }
        } 
        return newLista;
    }

    void ordenar(Comparator<T> criterio){
        
    }
}
