package controller;

import exceptions.EstoqueInsuficienteException;
import exceptions.QuantidadeInvalidaException;
import exceptions.ReceitaInvalidaException;
import model.entities.Pocao;
import java.io.IOException;
import java.nio.file.Path;
import service.LaboratorioService;
import view.TelaPrincipal;

/** Coordena as ações da interface e delega as operações de negócio ao Service. */
public class LaboratorioController {
    private final LaboratorioService service;
    private final TelaPrincipal view;

    public LaboratorioController(LaboratorioService service, TelaPrincipal view) {
        this.service = service;
        this.view = view;
        configurarAcoes();
        atualizarTudo();
    }

    private void configurarAcoes() {
        view.aoAdicionarIngrediente(this::adicionarIngrediente);
        view.aoRemoverIngrediente(this::removerIngrediente);
        view.aoLimparMistura(this::limparMistura);
        view.aoMisturarIngredientes(this::misturarIngredientes);
        view.aoConsultarEfeito(this::mostrarEfeito);
        view.aoReporEstoque(this::reporEstoque);
        view.aoExportarHistorico(this::exportarHistorico);
        view.aoImportarHistorico(this::importarHistorico);
    }

    private void atualizarTudo() {
        atualizarIngredientes();
        view.atualizarReceitas(service.listarReceitas());
        view.atualizarHistorico(service.listarHistorico());
    }

    private void atualizarIngredientes() {
        view.atualizarIngredientes(service.listarIngredientes());
    }

    private void adicionarIngrediente() {
        String nome = view.obterIngredienteDisponivelSelecionado();
        if (nome == null) return;
        view.adicionarIngredienteNaMistura(nome);
        view.atualizarStatus(nome + " adicionado ao caldeirão.");
    }

    private void removerIngrediente() {
        String nome = view.removerIngredienteSelecionado();
        if (nome == null) {
            view.mostrarMensagem("Selecione um ingrediente da mistura para remover.");
            return;
        }
        view.atualizarStatus(nome + " removido do caldeirão.");
    }

    private void limparMistura() {
        view.limparMistura();
        view.atualizarStatus("O caldeirão foi esvaziado.");
    }

    private void misturarIngredientes() {
        try {
            Pocao pocao = service.prepararMistura(view.obterSequenciaMistura());
            view.limparMistura();
            atualizarTudo();
            view.atualizarStatus("✦ Poção preparada: " + pocao.getNome());
            view.mostrarPocaoPreparada(pocao);
        } catch (ReceitaInvalidaException ex) {
            view.mostrarAviso(ex.getMessage(), "Mistura não identificada");
            view.atualizarStatus("A mistura não resultou em uma poção conhecida. Tente novamente.");
        } catch (EstoqueInsuficienteException ex) {
            view.mostrarAviso(ex.getMessage(), "Estoque insuficiente");
            view.atualizarStatus("Não foi possível preparar: confira o estoque de ingredientes.");
        }
    }

    private void reporEstoque() {
        String nome = view.obterIngredienteDoEstoqueSelecionado();
        if (nome == null) {
            view.mostrarMensagem("Selecione um ingrediente na tabela.");
            return;
        }

        String entrada = view.solicitarQuantidadeReposicao(nome);
        if (entrada == null) return;

        try {
            int quantidade = Integer.parseInt(entrada.trim());
            service.repor(nome, quantidade);
            atualizarIngredientes();
            view.atualizarStatus("Estoque atualizado: " + nome + ".");
        } catch (NumberFormatException ex) {
            view.mostrarErro("Digite um número inteiro válido.", "Quantidade inválida");
        } catch (QuantidadeInvalidaException ex) {
            view.mostrarErro(ex.getMessage(), "Quantidade inválida");
        }
    }

    private void exportarHistorico() {
        Path arquivo = view.solicitarArquivoParaSalvarHistorico();
        if (arquivo == null) return;
        try {
            service.exportarHistorico(arquivo);
            view.atualizarStatus("Histórico salvo em: " + arquivo.getFileName());
            view.mostrarInformacao("Histórico exportado com sucesso!", "Exportação concluída");
        } catch (IOException ex) {
            view.mostrarErro("Não foi possível salvar o arquivo: " + ex.getMessage(), "Erro ao exportar");
        }
    }

    private void importarHistorico() {
        Path arquivo = view.solicitarArquivoParaImportarHistorico();
        if (arquivo == null || !view.confirmarImportacaoHistorico()) return;
        try {
            service.importarHistorico(arquivo);
            view.atualizarHistorico(service.listarHistorico());
            view.atualizarStatus("Histórico importado: " + arquivo.getFileName());
            view.mostrarInformacao("Histórico importado com sucesso!", "Importação concluída");
        } catch (IOException ex) {
            view.mostrarErro("Não foi possível importar o arquivo: " + ex.getMessage(), "Erro ao importar");
        }
    }

    private void mostrarEfeito() {
        String nome = view.obterIngredienteDoEstoqueSelecionado();
        if (nome == null) {
            view.mostrarMensagem("Selecione um ingrediente na tabela.");
            return;
        }
        String efeito = service.consultarEfeito(nome);
        if (efeito != null) view.mostrarInformacao(efeito, "Efeito de " + nome);
    }
}
