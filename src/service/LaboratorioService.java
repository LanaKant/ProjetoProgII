package service;

import model.dao.*;
import exceptions.*;
import model.entities.*;
import java.util.List;
import java.io.IOException;
import java.nio.file.Path;

public class LaboratorioService {
    private final IngredienteDAO ingredienteDAO;
    private final ReceitaDAO receitaDAO;
    private final PocaoDAO pocaoDAO;

    public LaboratorioService(IngredienteDAO i, ReceitaDAO r, PocaoDAO p) {
        ingredienteDAO = i;
        receitaDAO = r;
        pocaoDAO = p;
    }

    public List<Ingrediente> listarIngredientes() { return ingredienteDAO.listarTodos(); }
    public List<Receita> listarReceitas() { return receitaDAO.listarTodas(); }
    public List<Pocao> listarHistorico() { return pocaoDAO.listarTodas(); }
    public void exportarHistorico(Path arquivo) throws IOException { pocaoDAO.exportar(arquivo); }
    public void importarHistorico(Path arquivo) throws IOException { pocaoDAO.importar(arquivo); }

    public String consultarEfeito(String nomeIngrediente) {
        Ingrediente ingrediente = ingredienteDAO.buscarPorNome(nomeIngrediente);
        return ingrediente == null ? null : ingrediente.descreverEfeito();
    }

    public Pocao prepararMistura(List<String> sequencia) throws EstoqueInsuficienteException, ReceitaInvalidaException {
        if (sequencia == null || sequencia.isEmpty()) {
            throw new ReceitaInvalidaException("Adicione ingredientes ao caldeirão antes de misturar.");
        }

        Receita receita = receitaDAO.buscarPorSequencia(sequencia);
        if (receita == null) {
            throw new ReceitaInvalidaException("Essa combinação ou ordem não corresponde a nenhuma receita conhecida.\nTente outra mistura!");
        }

        // Confere todo o estoque antes de retirar qualquer ingrediente.
        for (var item : receita.getIngredientes().entrySet()) {
            Ingrediente ingrediente = ingredienteDAO.buscarPorNome(item.getKey());
            if (ingrediente == null || ingrediente.getQuantidade() < item.getValue()) {
                int disponivel = ingrediente == null ? 0 : ingrediente.getQuantidade();
                throw new EstoqueInsuficienteException("Estoque insuficiente de " + item.getKey()
                        + ". Necessário: " + item.getValue() + " | Disponível: " + disponivel);
            }
        }

        for (var item : receita.getIngredientes().entrySet()) {
            ingredienteDAO.buscarPorNome(item.getKey()).retirar(item.getValue());
        }

        Pocao pocao = new Pocao(receita);
        pocao.preparar();
        pocaoDAO.salvar(pocao);
        return pocao;
    }

    public void repor(String nome, int quantidade) throws QuantidadeInvalidaException {
        if (quantidade <= 0) throw new QuantidadeInvalidaException("Informe uma quantidade maior que zero.");
        Ingrediente ingrediente = ingredienteDAO.buscarPorNome(nome);
        if (ingrediente != null) ingrediente.adicionar(quantidade);
    }
}
