package model.entities;

public class IngredienteAnimal extends Ingrediente {
    public IngredienteAnimal(String nome, int quantidade, String raridade) { super(nome, quantidade, raridade); }
    @Override public String descreverEfeito() { return "Componente de origem mágica animal: intensifica o efeito."; }
}
