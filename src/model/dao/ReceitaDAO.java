package model.dao;

import model.entities.Receita;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReceitaDAO {
    private final List<Receita> receitas = new ArrayList<>();

    public ReceitaDAO() {
        receitas.add(criar("Poção de Cura", "Uma mistura restauradora para pequenas feridas.", "Fácil",
                "Erva lunar", "Asfódelo", "Erva lunar"));
        receitas.add(criar("Poção de Energia", "Ajuda a recuperar as energias.", "Fácil",
                "Mandrágora", "Cristal mágico", "Cristal mágico"));
        receitas.add(criar("Poção da Invisibilidade", "Uma poção experimental de camuflagem.", "Média",
                "Pena de fênix", "Pedra da lua", "Pedra da lua"));
        receitas.add(criar("Poção Polissuco", "Uma complexa poção de transformação.", "Difícil",
                "Presas de cobra", "Escama de dragão", "Mandrágora", "Presas de cobra"));
        receitas.add(criar("Felix Felicis", "A lendária poção da sorte líquida.", "Muito difícil",
                "Pedra da lua", "Pena de fênix", "Erva lunar", "Pedra da lua", "Erva lunar"));
    }

    private Receita criar(String nome, String desc, String dificuldade, String... sequencia) {
        return new Receita(nome, desc, dificuldade, Arrays.asList(sequencia));
    }

    public List<Receita> listarTodas() { return new ArrayList<>(receitas); }

    public Receita buscarPorSequencia(List<String> sequencia) {
        for (Receita receita : receitas) {
            if (receita.getSequenciaIngredientes().equals(sequencia)) return receita;
        }
        return null;
    }
}
