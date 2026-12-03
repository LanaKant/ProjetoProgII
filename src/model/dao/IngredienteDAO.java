package model.dao;

import model.entities.*;
import java.util.ArrayList;
import java.util.List;

public class IngredienteDAO {
    private final List<Ingrediente> ingredientes = new ArrayList<>();
    public IngredienteDAO() {
        ingredientes.add(new IngredienteVegetal("Erva lunar", 8, "Comum"));
        ingredientes.add(new IngredienteVegetal("Mandrágora", 5, "Rara"));
        ingredientes.add(new IngredienteVegetal("Asfódelo", 7, "Comum"));
        ingredientes.add(new IngredienteAnimal("Presas de cobra", 6, "Comum"));
        ingredientes.add(new IngredienteAnimal("Pena de fênix", 3, "Muito rara"));
        ingredientes.add(new IngredienteAnimal("Escama de dragão", 4, "Rara"));
        ingredientes.add(new IngredienteMineral("Cristal mágico", 8, "Comum"));
        ingredientes.add(new IngredienteMineral("Pedra da lua", 5, "Rara"));
    }
    public List<Ingrediente> listarTodos() { return new ArrayList<>(ingredientes); }
    public Ingrediente buscarPorNome(String nome) {
        for (Ingrediente i : ingredientes) if (i.getNome().equals(nome)) return i;
        return null;
    }
}
