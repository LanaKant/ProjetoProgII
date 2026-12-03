package view.components;

import view.styles.Cores;
import view.styles.EstilosComponentes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/** Interface da aba de montagem e preparação de misturas. */
public class PainelPreparacao extends JPanel {
    private final JComboBox<String> comboIngredientes = new JComboBox<>();
    private final DefaultListModel<String> misturaModel = new DefaultListModel<>();
    private final JList<String> listaMistura = new JList<>(misturaModel);
    private final JLabel contadorMistura = new JLabel("0 ingredientes no caldeirão");
    private final JButton botaoAdicionar = EstilosComponentes.criarBotao("＋  Adicionar ao caldeirão");
    private final JButton botaoRemover = EstilosComponentes.criarBotaoSecundario("Remover selecionado");
    private final JButton botaoLimpar = EstilosComponentes.criarBotaoTerciario("Limpar caldeirão");
    private final JButton botaoMisturar = EstilosComponentes.criarBotao("⚗  Misturar ingredientes");

    public PainelPreparacao() {
        setLayout(new BorderLayout(12, 12));
        setBackground(Cores.PAINEL);
        setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel titulo = EstilosComponentes.criarRotulo("Monte sua própria mistura");
        titulo.setFont(new Font("Serif", Font.BOLD, 23));
        JLabel instrucao = EstilosComponentes.criarRotulo("Escolha os ingredientes e adicione-os ao caldeirão na ordem desejada.");
        instrucao.setForeground(Cores.TEXTO_SUAVE);
        instrucao.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JPanel topo = new JPanel(new GridLayout(2, 1, 0, 5));
        topo.setOpaque(false); topo.add(titulo); topo.add(instrucao);
        add(topo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(1, 2, 14, 0));
        centro.setOpaque(false);
        centro.add(criarPainelSelecao());
        centro.add(criarPainelCaldeirao());
        add(centro, BorderLayout.CENTER);

        JPanel rodape = new JPanel(new BorderLayout(8, 0));
        rodape.setOpaque(false);
        JLabel aviso = EstilosComponentes.criarRotulo("✦  A sequência dos ingredientes define o resultado da mistura.");
        aviso.setForeground(Cores.DOURADO);
        aviso.setFont(new Font("SansSerif", Font.BOLD, 12));
        rodape.add(aviso, BorderLayout.CENTER);
        rodape.add(botaoMisturar, BorderLayout.EAST);
        add(rodape, BorderLayout.SOUTH);
    }

    private JPanel criarPainelSelecao() {
        JPanel selecao = EstilosComponentes.criarCartao();
        selecao.setLayout(new BorderLayout(8, 12));
        JLabel titulo = EstilosComponentes.criarRotulo("✿  Ingredientes disponíveis");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 15));
        selecao.add(titulo, BorderLayout.NORTH);

        comboIngredientes.setFont(new Font("SansSerif", Font.PLAIN, 14));
        comboIngredientes.setBackground(new Color(250, 249, 255));
        comboIngredientes.setForeground(new Color(34, 34, 65));
        comboIngredientes.setBorder(BorderFactory.createEmptyBorder(5, 7, 5, 7));
        JPanel linha = new JPanel(new BorderLayout(6, 9));
        linha.setOpaque(false);
        linha.add(comboIngredientes, BorderLayout.CENTER);
        linha.add(botaoAdicionar, BorderLayout.SOUTH);

        JLabel dica = EstilosComponentes.criarRotulo("<html>Escolha os ingredientes com atenção.<br>Você pode repetir um ingrediente e a ordem faz diferença!</html>");
        dica.setForeground(new Color(186, 211, 244));
        dica.setFont(new Font("SansSerif", Font.PLAIN, 11));
        JPanel conteudo = new JPanel(new BorderLayout(0, 12));
        conteudo.setOpaque(false); conteudo.add(linha, BorderLayout.NORTH); conteudo.add(dica, BorderLayout.SOUTH);
        selecao.add(conteudo, BorderLayout.CENTER);
        return selecao;
    }

    private JPanel criarPainelCaldeirao() {
        JPanel caldeirao = EstilosComponentes.criarCartao();
        caldeirao.setLayout(new BorderLayout(8, 10));
        JPanel titulo = new JPanel(new BorderLayout()); titulo.setOpaque(false);
        JLabel label = EstilosComponentes.criarRotulo("⚗  No caldeirão");
        label.setFont(new Font("SansSerif", Font.BOLD, 15));
        contadorMistura.setForeground(new Color(120, 225, 225));
        contadorMistura.setFont(new Font("SansSerif", Font.BOLD, 11));
        titulo.add(label, BorderLayout.WEST); titulo.add(contadorMistura, BorderLayout.EAST);
        caldeirao.add(titulo, BorderLayout.NORTH);

        listaMistura.setFont(new Font("SansSerif", Font.PLAIN, 14));
        listaMistura.setForeground(new Color(35, 29, 65));
        listaMistura.setBackground(new Color(247, 246, 255));
        listaMistura.setSelectionBackground(new Color(126, 77, 218));
        listaMistura.setSelectionForeground(Color.WHITE);
        listaMistura.setFixedCellHeight(32);
        listaMistura.setBorder(new EmptyBorder(5, 8, 5, 8));
        JScrollPane scroll = new JScrollPane(listaMistura);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(119, 105, 205), 2));
        scroll.getViewport().setBackground(new Color(247, 246, 255));
        caldeirao.add(scroll, BorderLayout.CENTER);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 0)); acoes.setOpaque(false);
        acoes.add(botaoRemover); acoes.add(botaoLimpar);
        caldeirao.add(acoes, BorderLayout.SOUTH);
        return caldeirao;
    }


    // API de apresentação: o Controller não precisa conhecer os componentes Swing.
    public void aoAdicionar(Runnable acao) { botaoAdicionar.addActionListener(e -> acao.run()); }
    public void aoRemover(Runnable acao) { botaoRemover.addActionListener(e -> acao.run()); }
    public void aoLimpar(Runnable acao) { botaoLimpar.addActionListener(e -> acao.run()); }
    public void aoMisturar(Runnable acao) { botaoMisturar.addActionListener(e -> acao.run()); }

    public void atualizarIngredientesDisponiveis(java.util.List<model.entities.Ingrediente> ingredientes) {
        String selecionado = obterIngredienteSelecionado();
        comboIngredientes.removeAllItems();
        for (model.entities.Ingrediente ingrediente : ingredientes) {
            comboIngredientes.addItem(ingrediente.getNome() + "  (disponível: " + ingrediente.getQuantidade() + ")");
        }
        if (selecionado != null) {
            for (int i = 0; i < comboIngredientes.getItemCount(); i++) {
                if (comboIngredientes.getItemAt(i).startsWith(selecionado)) {
                    comboIngredientes.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    public String obterIngredienteSelecionado() {
        Object item = comboIngredientes.getSelectedItem();
        if (item == null) return null;
        return item.toString().split("  \\(")[0];
    }

    public void adicionarIngrediente(String nome) {
        misturaModel.addElement(nome);
        atualizarContador();
    }

    public String removerIngredienteSelecionado() {
        int indice = listaMistura.getSelectedIndex();
        if (indice < 0) return null;
        String nome = misturaModel.remove(indice);
        atualizarContador();
        return nome;
    }

    public void limparMistura() {
        misturaModel.clear();
        atualizarContador();
    }

    public java.util.List<String> obterSequenciaMistura() {
        java.util.List<String> sequencia = new java.util.ArrayList<>();
        for (int i = 0; i < misturaModel.size(); i++) sequencia.add(misturaModel.get(i));
        return sequencia;
    }

    private void atualizarContador() {
        int quantidade = misturaModel.size();
        contadorMistura.setText(quantidade + (quantidade == 1
                ? " ingrediente no caldeirão" : " ingredientes no caldeirão"));
    }
}
