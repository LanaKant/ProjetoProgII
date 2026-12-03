package model.entities;

public class IngredienteMineral extends Ingrediente {
    public IngredienteMineral(String nome, int quantidade, String raridade) { super(nome, quantidade, raridade); }
    @Override public String descreverEfeito() { return "Componente mineral: estabiliza a mistura."; }
}
