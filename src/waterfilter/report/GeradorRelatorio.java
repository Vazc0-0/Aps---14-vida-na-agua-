package waterfilter.report;

import waterfilter.model.AmostraAgua;
import waterfilter.service.AnalisadorAgua.ResultadoAnalise;

/**
 * Gera relatórios em texto formatado.
 * No futuro, pode ser estendido para PDF, JSON ou HTML.
 */
public class GeradorRelatorio {

    private static final String LINHA = "─".repeat(56);
    private static final String LINHA_DUPLA = "═".repeat(56);

    public String gerar(ResultadoAnalise resultado) {
        AmostraAgua a = resultado.amostra();
        StringBuilder sb = new StringBuilder();

        sb.append("\n").append(LINHA_DUPLA).append("\n");
        sb.append("  RELATÓRIO DE QUALIDADE DA ÁGUA\n");
        sb.append(LINHA_DUPLA).append("\n\n");

        // Identificação
        sb.append("  ID da Amostra  : ").append(a.getId()).append("\n");
        sb.append("  Local de Coleta: ").append(a.getLocalColeta()).append("\n");
        sb.append("\n").append(LINHA).append("\n");

        // Métricas
        sb.append("  PARÂMETROS MEDIDOS\n").append(LINHA).append("\n");
        sb.append(String.format("  pH                      : %.2f%s%n",
                a.getPh(), faixaPh(a.getPh())));
        sb.append(String.format("  Turbidez (NTU)          : %.2f%s%n",
                a.getTurbidez(), faixaTurbidez(a.getTurbidez())));
        sb.append(String.format("  Oxigênio Dissolvido (OD): %.2f mg/L%s%n",
                a.getOxigenioDissolvidoOD(), faixaOD(a.getOxigenioDissolvidoOD())));
        sb.append(String.format("  DBO                     : %.2f mg/L%s%n",
                a.getDemandaBioquimicaOxigenioDBO(), faixaDBO(a.getDemandaBioquimicaOxigenioDBO())));

        // Score e nível
        sb.append("\n").append(LINHA).append("\n");
        sb.append("  CLASSIFICAÇÃO\n").append(LINHA).append("\n");
        sb.append(String.format("  Score de Qualidade: %d / 100%n", a.getScore()));
        sb.append(String.format("  Nível de Poluição : %s%n", a.getNivel()));

        // Impacto ambiental
        sb.append("\n").append(LINHA).append("\n");
        sb.append("  IMPACTO NA VIDA AQUÁTICA E MARINHA\n").append(LINHA).append("\n");
        for (String linha : resultado.impactoAmbiental().split("\n")) {
            sb.append("  ").append(linha.trim()).append("\n");
        }

        // Tratamentos
        sb.append("\n").append(LINHA).append("\n");
        sb.append("  AÇÕES RECOMENDADAS\n").append(LINHA).append("\n");
        int i = 1;
        for (String t : resultado.tratamentos()) {
            sb.append(String.format("  %d. %s%n", i++, t));
        }

        sb.append("\n").append(LINHA_DUPLA).append("\n");
        return sb.toString();
    }

    // ---- helpers de faixa ---- //

    private String faixaPh(double v) {
        if (v >= 6.5 && v <= 8.5) return "  ✅ ideal";
        if ((v >= 5.5 && v < 6.5) || (v > 8.5 && v <= 9.5)) return "  ⚠️  atenção";
        return "  🚨 crítico";
    }

    private String faixaTurbidez(double v) {
        if (v <= 1)  return "  ✅ ideal";
        if (v <= 10) return "  ⚠️  atenção";
        return "  🚨 crítico";
    }

    private String faixaOD(double v) {
        if (v >= 6)  return "  ✅ ideal";
        if (v >= 2)  return "  ⚠️  atenção";
        return "  🚨 crítico";
    }

    private String faixaDBO(double v) {
        if (v <= 3)  return "  ✅ ideal";
        if (v <= 10) return "  ⚠️  atenção";
        return "  🚨 crítico";
    }
}
