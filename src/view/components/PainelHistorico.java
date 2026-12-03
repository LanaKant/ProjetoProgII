package view.components;

import view.styles.Cores;
import view.styles.EstilosComponentes;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** Interface da aba histórico de preparações. */
public class PainelHistorico extends JPanel {
    private final DefaultTableModel modelo = criarModelo("Poção preparada", "Data e hora", "Descrição");
    private final JTable tabelaHistorico = new JTable(modelo);
    private final JButton botaoExportar = new JButton("Salvar histórico (.txt)");
    private final JButton botaoImportar = new JButton("Importar histórico (.txt)");

    public PainelHistorico() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Cores.PAINEL);
        setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        JLabel titulo = EstilosComponentes.criarRotulo("Histórico de preparações");
        titulo.setFont(new Font("Serif", Font.BOLD, 22));
        JLabel subtitulo = EstilosComponentes.criarRotulo("Todas as poções produzidas nesta sessão aparecem aqui.");
        subtitulo.setForeground(Cores.TEXTO_SUAVE);
        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 0, 4));
        cabecalho.setOpaque(false);
        cabecalho.add(titulo); cabecalho.add(subtitulo);
        add(cabecalho, BorderLayout.NORTH);
        EstilosComponentes.estilizarTabela(tabelaHistorico);
        add(EstilosComponentes.criarPainelTabela(tabelaHistorico), BorderLayout.CENTER);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        acoes.setOpaque(false);
        botaoExportar.setToolTipText("Salva o histórico atual em um arquivo de texto.");
        botaoImportar.setToolTipText("Carrega um histórico salvo anteriormente.");
        acoes.add(botaoImportar);
        acoes.add(botaoExportar);
        add(acoes, BorderLayout.SOUTH);
    }

    private static DefaultTableModel criarModelo(String... colunas) {
        return new DefaultTableModel(colunas, 0) {
            @Override public boolean isCellEditable(int linha, int coluna) { return false; }
        };
    }


    public void aoExportar(Runnable acao) { botaoExportar.addActionListener(e -> acao.run()); }
    public void aoImportar(Runnable acao) { botaoImportar.addActionListener(e -> acao.run()); }

    public void atualizarHistorico(java.util.List<model.entities.Pocao> pocoes) {
        modelo.setRowCount(0);
        for (model.entities.Pocao pocao : pocoes) {
            modelo.addRow(new Object[]{pocao.getNome(), pocao.getDataFormatada(), pocao.getDescricao()});
        }
    }
}
