package Repository;
import Model.Projetor;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Hashtable;
import java.util.List;

public class EquipamentosRepository {
    private Hashtable<String, Projetor> inventario;

    public EquipamentosRepository() {
        inventario = new Hashtable<>();
        adicionarProjetor(new Projetor("Epson PowerLite X49",  "PAT-100231", true));
        adicionarProjetor(new Projetor("Epson PowerLite S41+", "PAT-100232", false));
        adicionarProjetor(new Projetor("BenQ MS550",           "PAT-100233", true));
        adicionarProjetor(new Projetor("BenQ MX808ST",         "PAT-100234", false));
        adicionarProjetor(new Projetor("Epson PowerLite E20",  "PAT-100235", true));
        adicionarProjetor(new Projetor("ViewSonic PA503S",     "PAT-100236", true));
        adicionarProjetor(new Projetor("Epson PowerLite X05",  "PAT-100237", true));
        adicionarProjetor(new Projetor("BenQ MW535",           "PAT-100240", false));

    }

    public List<Projetor> listarProjetores() {
        List<Projetor> lista = new ArrayList<>(inventario.values());
        lista.sort(Comparator.comparing(Projetor::getCodigo));
        return lista;
    }

    public void adicionarProjetor(Projetor p) {
        inventario.put(p.getCodigo(),p);
    }
    public Projetor getProjetor(String codigo){
        Projetor projetor;
        projetor = inventario.get(codigo);
        return projetor;
    }
    public void setProjetor(String codigo,String nome, String codigoNovo, boolean estado) {
        Projetor p =
                inventario.remove(codigo);

         if (p != null) {
             p.setNome(nome);
             p.setDisponivel(estado);
             p.setCodigo(codigoNovo);
             inventario.remove(codigo);
             inventario.put(codigoNovo, p);
         }
    }
    public void removerProjetor(String codigo) {
        inventario.remove(codigo);
    }









}