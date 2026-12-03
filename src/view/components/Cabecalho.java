package view.components;

import view.styles.Cores;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/** Cabeçalho visual da janela principal do Laboratório de Poções. */
public class Cabecalho extends JPanel {

    public Cabecalho() {
        super(new BorderLayout(12, 4));
        setOpaque(false);
        setBorder(new EmptyBorder(15, 19, 15, 19));

        JLabel simbolo = new JLabel("✦");
        simbolo.setForeground(Cores.DOURADO);
        simbolo.setFont(new Font("Serif", Font.BOLD, 36));

        JLabel titulo = new JLabel("LABORATÓRIO DE POÇÕES");
        titulo.setForeground(Cores.TEXTO);
        titulo.setFont(new Font("Serif", Font.BOLD, 25));

        JLabel subtitulo = new JLabel("ESCOLA DE MAGIA E BRUXARIA DE HOGWARTS  •  OFICINA DE ALQUIMIA");
        subtitulo.setForeground(Cores.TEXTO_SUAVE);
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 10));

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.add(titulo);
        textos.add(Box.createVerticalStrut(4));
        textos.add(subtitulo);

        JPanel esquerda = new JPanel(new BorderLayout(12, 0));
        esquerda.setOpaque(false);
        esquerda.add(simbolo, BorderLayout.WEST);
        esquerda.add(textos, BorderLayout.CENTER);

        JLabel selo = new JLabel("✧ AULA DE POÇÕES ✧");
        selo.setForeground(Cores.DOURADO);
        selo.setFont(new Font("Serif", Font.BOLD, 13));

        add(esquerda, BorderLayout.WEST);
        add(selo, BorderLayout.EAST);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setPaint(new GradientPaint(0, 0, new Color(53, 43, 105),
                getWidth(), getHeight(), new Color(27, 83, 119)));
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
        g2.dispose();
        super.paintComponent(g);
    }
}
