package view.styles;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

/** Métodos reutilizáveis de apresentação dos componentes Swing. */
public final class EstilosComponentes {
    private EstilosComponentes() {}

    public static JPanel criarPainelBase() {
        JPanel painel = new JPanel();
        painel.setBackground(Cores.PAINEL);
        painel.setBorder(new EmptyBorder(18, 18, 18, 18));
        return painel;
    }

    public static JPanel criarCartao() {
        JPanel painel = new JPanel();
        painel.setBackground(Cores.CARTAO);
        painel.setBorder(new CompoundBorder(
                new LineBorder(new Color(75, 91, 151), 1, true),
                new EmptyBorder(15, 15, 15, 15)));
        return painel;
    }

    public static JLabel criarRotulo(String texto) {
        JLabel rotulo = new JLabel(texto);
        rotulo.setForeground(Cores.TEXTO);
        return rotulo;
    }

    public static JButton criarBotao(String texto) {
        return configurarBotao(new JButton(texto), Cores.ROXO, Cores.ROXO_HOVER);
    }

    public static JButton criarBotaoSecundario(String texto) {
        return configurarBotao(new JButton(texto), Cores.AZUL, new Color(23, 119, 180));
    }

    public static JButton criarBotaoTerciario(String texto) {
        return configurarBotao(new JButton(texto), new Color(91, 105, 145), new Color(70, 82, 120));
    }

    private static JButton configurarBotao(JButton botao, Color normal, Color hover) {
        botao.setBackground(normal);
        botao.setForeground(Color.WHITE);
        botao.setOpaque(true);
        botao.setContentAreaFilled(true);
        botao.setBorderPainted(false);
        botao.setFocusPainted(false);
        botao.setFont(new Font("SansSerif", Font.BOLD, 12));
        botao.setBorder(new EmptyBorder(10, 14, 10, 14));
        botao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { botao.setBackground(hover); }
            @Override public void mouseExited(java.awt.event.MouseEvent e) { botao.setBackground(normal); }
        });
        return botao;
    }

    public static JPanel criarPainelTabela(JTable tabela) {
        JPanel cartao = criarCartao();
        cartao.setLayout(new BorderLayout());
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(91, 105, 166), 1));
        scroll.getViewport().setBackground(new Color(249, 248, 255));
        cartao.add(scroll, BorderLayout.CENTER);
        return cartao;
    }

    public static void estilizarTabela(JTable tabela) {
        tabela.setRowHeight(34);
        tabela.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabela.setForeground(new Color(38, 34, 68));
        tabela.setBackground(new Color(249, 248, 255));
        tabela.setSelectionForeground(Color.WHITE);
        tabela.setSelectionBackground(new Color(126, 77, 218));
        tabela.setGridColor(new Color(220, 216, 238));
        tabela.setFillsViewportHeight(true);
        tabela.setShowVerticalLines(false);
        tabela.setIntercellSpacing(new Dimension(0, 1));
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tabela.getTableHeader().setBackground(new Color(105, 63, 190));
        tabela.getTableHeader().setForeground(Color.WHITE);
        tabela.getTableHeader().setOpaque(true);
        tabela.getTableHeader().setPreferredSize(new Dimension(0, 40));
        tabela.getTableHeader().setBorder(BorderFactory.createEmptyBorder());

        DefaultTableCellRenderer cabecalho = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tabela, Object valor,
                    boolean selecionado, boolean foco, int linha, int coluna) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(
                        tabela, valor, selecionado, foco, linha, coluna);
                label.setOpaque(true);
                label.setBackground(new Color(105, 63, 190));
                label.setForeground(Color.WHITE);
                label.setFont(new Font("SansSerif", Font.BOLD, 13));
                label.setHorizontalAlignment(SwingConstants.LEFT);
                label.setBorder(new CompoundBorder(
                        new MatteBorder(0, 0, 3, 0, new Color(48, 204, 207)),
                        new EmptyBorder(0, 12, 0, 8)));
                return label;
            }
        };
        tabela.getTableHeader().setDefaultRenderer(cabecalho);
    }
}
