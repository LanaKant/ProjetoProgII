package model.entities;

public abstract class Ingrediente {
    private final String nome;
    private int quantidade;
    private final String raridade;

    public Ingrediente(String nome, int quantidade, String raridade) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.raridade = raridade;
    }

    public abstract String descreverEfeito();

    public String getNome() { return nome; }
    public int getQuantidade() { return quantidade; }
    public String getRaridade() { return raridade; }
    public void adicionar(int qtd) { quantidade += qtd; }
    public void retirar(int qtd) { quantidade -= qtd; }
}
