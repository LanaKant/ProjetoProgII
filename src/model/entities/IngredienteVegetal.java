package model.entities;

public class IngredienteVegetal extends Ingrediente {
    public IngredienteVegetal(String nome, int quantidade, String raridade) { super(nome, quantidade, raridade); }
    @Override public String descreverEfeito() { return "Componente vegetal: fornece propriedades naturais à poção."; }
}
