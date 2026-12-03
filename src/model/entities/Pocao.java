package model.entities;

import model.interfaces.Preparavel;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pocao implements Preparavel {
    private final Receita receita;
    private final LocalDateTime dataPreparacao;
    private boolean preparada;

    public Pocao(Receita receita) {
        this.receita = receita;
        this.dataPreparacao = LocalDateTime.now();
    }

    /** Reconstrói um registro de histórico importado de arquivo. */
    public Pocao(String nome, String descricao, LocalDateTime dataPreparacao) {
        this.receita = new Receita(nome, descricao, "Importada", java.util.Collections.emptyList());
        this.dataPreparacao = dataPreparacao;
        this.preparada = true;
    }

    public LocalDateTime getDataPreparacao() { return dataPreparacao; }
    @Override public void preparar() {
        preparada = true;
    }
    public boolean isPreparada() { return preparada; }
    public String getNome() { return receita.getNomePocao(); }
    public String getDescricao() { return receita.getDescricao(); }
    public String getDataFormatada() { return dataPreparacao.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")); }
}
