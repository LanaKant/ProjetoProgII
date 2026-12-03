package model.entities;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Receita {
    private final String nomePocao;
    private final String descricao;
    private final String dificuldade;
    private final List<String> sequenciaIngredientes;
    private final Map<String, Integer> ingredientes;

    public Receita(String nomePocao, String descricao, String dificuldade, List<String> sequenciaIngredientes) {
        this.nomePocao = nomePocao;
        this.descricao = descricao;
        this.dificuldade = dificuldade;
        this.sequenciaIngredientes = new ArrayList<>(sequenciaIngredientes);
        this.ingredientes = new LinkedHashMap<>();
        for (String nome : sequenciaIngredientes) {
            this.ingredientes.put(nome, this.ingredientes.getOrDefault(nome, 0) + 1);
        }
    }

    public String getNomePocao() { return nomePocao; }
    public String getDescricao() { return descricao; }
    public String getDificuldade() { return dificuldade; }
    public Map<String, Integer> getIngredientes() { return new LinkedHashMap<>(ingredientes); }
    public List<String> getSequenciaIngredientes() { return new ArrayList<>(sequenciaIngredientes); }
    @Override public String toString() { return nomePocao; }
}
