package view;

import view.components.Cabecalho;
import view.components.PainelHistorico;
import view.components.PainelIngredientes;
import view.components.PainelPreparacao;
import view.components.PainelReceitas;
import view.styles.Cores;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import java.awt.*;
import java.io.File;
import java.nio.file.Path;

/** Janela principal: reúne os componentes visuais da aplicação. */
public class TelaPrincipal extends JFrame {
    private final PainelPreparacao painelPreparacao = new PainelPreparacao();
    private final PainelIngredientes painelIngredientes = new PainelIngredientes();
    private final PainelReceitas painelReceitas = new PainelReceitas();
    private final PainelHistorico painelHistorico = new PainelHistorico();
    private final JLabel status = new JLabel("  Bem-vindo! Escolha os ingredientes para começar sua experiência.");

    public TelaPrincipal() {
        configurarJanela();
        adicionarCabecalho();
        adicionarAbas();
        adicionarRodape();
    }

    private void configurarJanela() {
        setTitle("Laboratório de Poções | Hogwarts");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 680);
        setMinimumSize(new Dimension(820, 590));
        setLocationRelativeTo(null);
        getContentPane().setBackground(Cores.FUNDO);
        setLayout(new BorderLayout(12, 12));
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(14, 18, 12, 18));
    }

    private void adicionarCabecalho() {
        add(new Cabecalho(), BorderLayout.NORTH);
    }

    private void adicionarAbas() {
        JTabbedPane abas = new JTabbedPane();
        abas.setFont(new Font("SansSerif", Font.BOLD, 13));
        abas.setForeground(Cores.TEXTO);
        abas.setBackground(Cores.PAINEL);
        abas.setOpaque(true);
        abas.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        abas.setUI(new BasicTabbedPaneUI() {
            @Override protected void installDefaults() {
                super.installDefaults();
                tabAreaInsets = new Insets(5, 4, 0, 4);
                tabInsets = new Insets(11, 18, 11, 18);
            }
            @Override protected void paintTabBackground(Graphics g, int tabPlacement, int tabIndex,
                    int x, int y, int w, int h, boolean selecionada) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(selecionada ? Cores.ROXO : new Color(51, 62, 112));
                g2.fillRoundRect(x + 2, y + 2, w - 4, h + 5, 12, 12);
                if (selecionada) {
                    g2.setColor(Cores.CIANO);
                    g2.fillRoundRect(x + 8, y + h - 3, w - 16, 3, 3, 3);
                }
                g2.dispose();
            }
            @Override protected void paintContentBorder(Graphics g, int tabPlacement, int selectedIndex) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(new Color(73, 88, 145));
                int x = tabPane.getInsets().left;
                int y = calculateTabAreaHeight(tabPlacement, runCount, maxTabHeight);
                int w = tabPane.getWidth() - tabPane.getInsets().left - tabPane.getInsets().right;
                int h = tabPane.getHeight() - y - tabPane.getInsets().bottom;
                g2.drawRoundRect(x, y, w - 1, h - 1, 14, 14);
                g2.dispose();
            }
        });
        abas.addTab("  ✦ Preparar poção  ", painelPreparacao);
        abas.addTab("  ✧ Ingredientes  ", painelIngredientes);
        abas.addTab("  ✧ Livro de poções  ", painelReceitas);
        abas.addTab("  ✧ Histórico  ", painelHistorico);
        add(abas, BorderLayout.CENTER);
    }

    private void adicionarRodape() {
        status.setForeground(Cores.TEXTO_SUAVE);
        status.setFont(new Font("SansSerif", Font.PLAIN, 12));
        status.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(76, 88, 145)),
                BorderFactory.createEmptyBorder(9, 4, 2, 4)));
        add(status, BorderLayout.SOUTH);
    }


    // Fachada de apresentação: expõe intenções e dados, não componentes Swing.
    public void aoAdicionarIngrediente(Runnable acao) { painelPreparacao.aoAdicionar(acao); }
    public void aoRemoverIngrediente(Runnable acao) { painelPreparacao.aoRemover(acao); }
    public void aoLimparMistura(Runnable acao) { painelPreparacao.aoLimpar(acao); }
    public void aoMisturarIngredientes(Runnable acao) { painelPreparacao.aoMisturar(acao); }
    public void aoConsultarEfeito(Runnable acao) { painelIngredientes.aoConsultarEfeito(acao); }
    public void aoReporEstoque(Runnable acao) { painelIngredientes.aoReporEstoque(acao); }
    public void aoExportarHistorico(Runnable acao) { painelHistorico.aoExportar(acao); }
    public void aoImportarHistorico(Runnable acao) { painelHistorico.aoImportar(acao); }

    public Path solicitarArquivoParaSalvarHistorico() {
        JFileChooser seletor = criarSeletorTxt();
        seletor.setDialogTitle("Salvar histórico de poções");
        seletor.setSelectedFile(new File("historico_pocoes.txt"));
        if (seletor.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return null;
        File arquivo = seletor.getSelectedFile();
        if (!arquivo.getName().toLowerCase().endsWith(".txt")) {
            arquivo = new File(arquivo.getParentFile(), arquivo.getName() + ".txt");
        }
        if (arquivo.exists() && JOptionPane.showConfirmDialog(this,
                "Esse arquivo já existe. Deseja substituí-lo?", "Confirmar substituição",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) != JOptionPane.YES_OPTION) {
            return null;
        }
        return arquivo.toPath();
    }

    public Path solicitarArquivoParaImportarHistorico() {
        JFileChooser seletor = criarSeletorTxt();
        seletor.setDialogTitle("Importar histórico de poções");
        if (seletor.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return null;
        return seletor.getSelectedFile().toPath();
    }

    private JFileChooser criarSeletorTxt() {
        JFileChooser seletor = new JFileChooser();
        seletor.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Arquivos de texto (*.txt)", "txt"));
        return seletor;
    }

    public boolean confirmarImportacaoHistorico() {
        return JOptionPane.showConfirmDialog(this,
                "A importação substituirá o histórico que está aberto. Deseja continuar?",
                "Importar histórico", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE)
                == JOptionPane.YES_OPTION;
    }

    public void atualizarIngredientes(java.util.List<model.entities.Ingrediente> itens) {
        painelIngredientes.atualizarIngredientes(itens);
        painelPreparacao.atualizarIngredientesDisponiveis(itens);
    }
    public void atualizarReceitas(java.util.List<model.entities.Receita> receitas) {
        painelReceitas.atualizarReceitas(receitas);
    }
    public void atualizarHistorico(java.util.List<model.entities.Pocao> pocoes) {
        painelHistorico.atualizarHistorico(pocoes);
    }
    public String obterIngredienteDisponivelSelecionado() {
        return painelPreparacao.obterIngredienteSelecionado();
    }
    public void adicionarIngredienteNaMistura(String nome) { painelPreparacao.adicionarIngrediente(nome); }
    public String removerIngredienteSelecionado() { return painelPreparacao.removerIngredienteSelecionado(); }
    public void limparMistura() { painelPreparacao.limparMistura(); }
    public java.util.List<String> obterSequenciaMistura() { return painelPreparacao.obterSequenciaMistura(); }
    public String obterIngredienteDoEstoqueSelecionado() {
        return painelIngredientes.obterIngredienteSelecionado();
    }

    public String solicitarQuantidadeReposicao(String nome) {
        return JOptionPane.showInputDialog(this,
                "Quantas unidades deseja adicionar a " + nome + "?");
    }
    public void mostrarMensagem(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem);
    }
    public void mostrarAviso(String mensagem, String titulo) {
        JOptionPane.showMessageDialog(this, mensagem, titulo, JOptionPane.WARNING_MESSAGE);
    }
    public void mostrarErro(String mensagem, String titulo) {
        JOptionPane.showMessageDialog(this, mensagem, titulo, JOptionPane.ERROR_MESSAGE);
    }
    public void mostrarInformacao(String mensagem, String titulo) {
        JOptionPane.showMessageDialog(this, mensagem, titulo, JOptionPane.INFORMATION_MESSAGE);
    }
    public void mostrarPocaoPreparada(model.entities.Pocao pocao) {
        JOptionPane.showMessageDialog(this,
                "Parabéns! Você preparou: " + pocao.getNome() + "!\n\n" + pocao.getDescricao(),
                "Mistura bem-sucedida", JOptionPane.INFORMATION_MESSAGE);
    }

    public void atualizarStatus(String mensagem) {
        status.setText("  " + mensagem);
    }
}
