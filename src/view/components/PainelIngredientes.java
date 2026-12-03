package view.components;

import view.styles.Cores;
import view.styles.EstilosComponentes;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** Interface da aba estoque de ingredientes. */
public class PainelIngredientes extends JPanel {
    private final DefaultTableModel modelo = criarModelo("Ingrediente", "Categoria", "Quantidade", "Raridade");
    private final JTable tabelaIngredientes = new JTable(modelo);
    private final JButton botaoEfeito = EstilosComponentes.criarBotaoSecundario("Ver efeito do ingrediente");
    private final JButton botaoRepor = EstilosComponentes.criarBotao("＋  Repor estoque");

    public PainelIngredientes() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Cores.PAINEL);
        setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        JLabel titulo = EstilosComponentes.criarRotulo("Estoque de ingredientes");
        titulo.setFont(new Font("Serif", Font.BOLD, 22));
        JLabel subtitulo = EstilosComponentes.criarRotulo("Acompanhe os materiais disponíveis no laboratório.");
        subtitulo.setForeground(Cores.TEXTO_SUAVE);
        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 0, 4));
        cabecalho.setOpaque(false);
        cabecalho.add(titulo); cabecalho.add(subtitulo);
        add(cabecalho, BorderLayout.NORTH);
        EstilosComponentes.estilizarTabela(tabelaIngredientes);
        add(EstilosComponentes.criarPainelTabela(tabelaIngredientes), BorderLayout.CENTER);
        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        acoes.setOpaque(false);
        acoes.add(botaoEfeito);
        acoes.add(botaoRepor);
        add(acoes, BorderLayout.SOUTH);
    }

    private static DefaultTableModel criarModelo(String... colunas) {
        return new DefaultTableModel(colunas, 0) {
            @Override public boolean isCellEditable(int linha, int coluna) { return false; }
        };
    }


    public void aoConsultarEfeito(Runnable acao) { botaoEfeito.addActionListener(e -> acao.run()); }
    public void aoReporEstoque(Runnable acao) { botaoRepor.addActionListener(e -> acao.run()); }

    public void atualizarIngredientes(java.util.List<model.entities.Ingrediente> ingredientes) {
        modelo.setRowCount(0);
        for (model.entities.Ingrediente ingrediente : ingredientes) {
            String categoria = ingrediente instanceof model.entities.IngredienteVegetal ? "Vegetal"
                    : ingrediente instanceof model.entities.IngredienteAnimal ? "Animal" : "Mineral";
            modelo.addRow(new Object[]{ingrediente.getNome(), categoria,
                    ingrediente.getQuantidade(), ingrediente.getRaridade()});
        }
    }

    public String obterIngredienteSelecionado() {
        int linha = tabelaIngredientes.getSelectedRow();
        if (linha < 0) return null;
        return tabelaIngredientes.getValueAt(linha, 0).toString();
    }
}
