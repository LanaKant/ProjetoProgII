package model.dao;

import model.entities.Pocao;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Acesso aos registros do histórico, inclusive sua importação e exportação. */
public class PocaoDAO {
    private final List<Pocao> historico = new ArrayList<>();

    public void salvar(Pocao pocao) { historico.add(pocao); }
    public List<Pocao> listarTodas() { return new ArrayList<>(historico); }

    public void exportar(Path arquivo) throws IOException {
        List<String> linhas = new ArrayList<>();
        linhas.add("# HISTORICO_LABORATORIO_Pocoes_V1");
        linhas.add("# Data/hora (ISO-8601) | Nome da poção | Descrição");
        for (Pocao pocao : historico) {
            linhas.add(escapar(pocao.getDataPreparacao().toString()) + "|"
                    + escapar(pocao.getNome()) + "|" + escapar(pocao.getDescricao()));
        }
        Files.write(arquivo, linhas, StandardCharsets.UTF_8);
    }

    /** Substitui o histórico atual pelos registros válidos do arquivo selecionado. */
    public void importar(Path arquivo) throws IOException {
        List<String> linhas = Files.readAllLines(arquivo, StandardCharsets.UTF_8);
        if (linhas.isEmpty() || !linhas.get(0).equals("# HISTORICO_LABORATORIO_Pocoes_V1")) {
            throw new IOException("O arquivo não possui o formato de histórico do Laboratório de Poções.");
        }
        List<Pocao> importadas = new ArrayList<>();
        for (int i = 0; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            if (linha.isBlank() || linha.startsWith("#")) continue;
            List<String> campos = separar(linha);
            if (campos.size() != 3) {
                throw new IOException("Formato inválido na linha " + (i + 1) + ".");
            }
            try {
                LocalDateTime data = LocalDateTime.parse(campos.get(0));
                importadas.add(new Pocao(campos.get(1), campos.get(2), data));
            } catch (RuntimeException ex) {
                throw new IOException("Não foi possível interpretar a linha " + (i + 1) + ".", ex);
            }
        }
        historico.clear();
        historico.addAll(importadas);
    }

    private String escapar(String valor) {
        return valor.replace("\\", "\\\\").replace("|", "\\|")
                .replace("\r", "\\r").replace("\n", "\\n");
    }

    private List<String> separar(String linha) throws IOException {
        List<String> campos = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean escape = false;
        for (int i = 0; i < linha.length(); i++) {
            char caractere = linha.charAt(i);
            if (escape) {
                switch (caractere) {
                    case 'n': campo.append('\n'); break;
                    case 'r': campo.append('\r'); break;
                    case '|': campo.append('|'); break;
                    case '\\': campo.append('\\'); break;
                    default: throw new IOException("Sequência de escape inválida.");
                }
                escape = false;
            } else if (caractere == '\\') {
                escape = true;
            } else if (caractere == '|') {
                campos.add(campo.toString());
                campo.setLength(0);
            } else {
                campo.append(caractere);
            }
        }
        if (escape) throw new IOException("Arquivo termina com uma sequência de escape incompleta.");
        campos.add(campo.toString());
        return campos;
    }
}
