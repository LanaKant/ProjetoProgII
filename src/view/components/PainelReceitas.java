package view.components;

import view.styles.Cores;
import view.styles.EstilosComponentes;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** Interface da aba livro de receitas mágicas. */
public class PainelReceitas extends JPanel {
    private final DefaultTableModel modelo = criarModelo("Poção", "Dificuldade", "Ordem dos ingredientes");
    private final JTable tabelaReceitas = new JTable(modelo);

    public PainelReceitas() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Cores.PAINEL);
        setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        JLabel titulo = EstilosComponentes.criarRotulo("Livro de receitas mágicas");
        titulo.setFont(new Font("Serif", Font.BOLD, 22));
        JLabel subtitulo = EstilosComponentes.criarRotulo("Consulte a sequência exata para preparar cada poção.");
        subtitulo.setForeground(Cores.TEXTO_SUAVE);
        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 0, 4));
        cabecalho.setOpaque(false);
        cabecalho.add(titulo); cabecalho.add(subtitulo);
        add(cabecalho, BorderLayout.NORTH);
        EstilosComponentes.estilizarTabela(tabelaReceitas);
        add(EstilosComponentes.criarPainelTabela(tabelaReceitas), BorderLayout.CENTER);
        JLabel dica = EstilosComponentes.criarRotulo("Dica: a ordem dos ingredientes deve ser respeitada.");
        dica.setForeground(new Color(255, 215, 133));
        dica.setFont(new Font("SansSerif", Font.BOLD, 12));
        add(dica, BorderLayout.SOUTH);
    }

    private static DefaultTableModel criarModelo(String... colunas) {
        return new DefaultTableModel(colunas, 0) {
            @Override public boolean isCellEditable(int linha, int coluna) { return false; }
        };
    }


    public void atualizarReceitas(java.util.List<model.entities.Receita> receitas) {
        modelo.setRowCount(0);
        for (model.entities.Receita receita : receitas) {
            modelo.addRow(new Object[]{receita.getNomePocao(), receita.getDificuldade(),
                    String.join(" → ", receita.getSequenciaIngredientes())});
        }
    }
}
