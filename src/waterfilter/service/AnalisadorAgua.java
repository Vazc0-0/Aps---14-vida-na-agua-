package waterfilter.service;

import waterfilter.enums.NivelPoluicao;
import waterfilter.model.AmostraAgua;

/**
 * Serviço responsável por analisar uma amostra e determinar
 * o tratamento necessário.
 *
 * Preparado para integração futura com API REST / front-end.
 */
public class AnalisadorAgua {

    /**
     * Ponto de entrada principal: analisa e retorna um DTO com
     * o resultado completo (nível + impacto + tratamento).
     */
    public ResultadoAnalise analisar(AmostraAgua amostra) {
        String impactoAmbiental = avaliarImpactoAmbiental(amostra.getNivel());
        String[] tratamentos    = definirTratamentos(amostra);
        return new ResultadoAnalise(amostra, impactoAmbiental, tratamentos);
    }

    // ------------------------------------------------------------------ //

    private String avaliarImpactoAmbiental(NivelPoluicao nivel) {
        return switch (nivel) {
            case LIMPA -> """
                    A água está dentro dos padrões adequados para a vida aquática.
                    Peixes, anfíbios e invertebrados podem sobreviver sem estresse.
                    A biodiversidade marinha e fluvial está preservada.""";

            case SEMI_POLUIDA -> """
                    Espécies sensíveis (trutas, salmões, larvas de insetos aquáticos)
                    começam a desaparecer. A redução do oxigênio dissolvido compromete
                    a respiração de peixes e crustáceos. Algas oportunistas ganham
                    espaço, iniciando um processo de eutrofização.""";

            case MUITO_POLUIDA -> """
                    Colapso do ecossistema aquático. Mortandade em massa de peixes
                    e invertebrados. Espécies de mamíferos como lontras e botos
                    perdem fonte de alimento. Aves aquáticas abandonam o habitat.
                    Toxinas acumulam-se na cadeia alimentar (bioacumulação),
                    afetando inclusive seres humanos.""";
        };
    }

    private String[] definirTratamentos(AmostraAgua a) {
        return switch (a.getNivel()) {

            case LIMPA -> new String[]{
                "Monitoramento periódico das métricas (recomendado: quinzenal)",
                "Manter vegetação ripária para proteção das margens",
                "Evitar despejo de resíduos agrícolas e urbanos no entorno",
                "Continuar controle de espécies invasoras"
            };

            case SEMI_POLUIDA -> construirTratamentoSemi(a);

            case MUITO_POLUIDA -> construirTratamentoCritico(a);
        };
    }

    private String[] construirTratamentoSemi(AmostraAgua a) {
        var lista = new java.util.ArrayList<String>();

        if (a.getTurbidez() > 1)
            lista.add("Filtração por coagulação/floculação para redução da turbidez");
        if (a.getPh() < 6.5 || a.getPh() > 8.5)
            lista.add("Correção de pH com cal hidratada (alcalinização) ou ácido cítrico");
        if (a.getOxigenioDissolvidoOD() < 6)
            lista.add("Aeração mecânica para elevar o oxigênio dissolvido");
        if (a.getDemandaBioquimicaOxigenioDBO() > 3)
            lista.add("Tratamento biológico secundário para redução da DBO");

        lista.add("Isolamento da fonte poluidora e notificação ao órgão ambiental");
        lista.add("Reavaliação em 15 dias após início do tratamento");

        return lista.toArray(new String[0]);
    }

    private String[] construirTratamentoCritico(AmostraAgua a) {
        var lista = new java.util.ArrayList<String>();

        lista.add("⚠️  AÇÃO IMEDIATA: Interdição do ponto de coleta");
        lista.add("Notificação urgente ao IBAMA e órgão estadual de meio ambiente");

        if (a.getTurbidez() > 10)
            lista.add("Tratamento físico-químico intensivo: coagulação, floculação e decantação");
        if (a.getOxigenioDissolvidoOD() < 2)
            lista.add("Aeração forçada emergencial + adição de peróxido de hidrogênio controlado");
        if (a.getDemandaBioquimicaOxigenioDBO() > 10)
            lista.add("Tratamento terciário: lodos ativados + desinfecção por UV ou cloro");
        if (a.getPh() < 5.5 || a.getPh() > 9.5)
            lista.add("Neutralização química urgente sob supervisão técnica");

        lista.add("Biorremediação: introdução de microorganismos degradadores");
        lista.add("Plano de recuperação ambiental (PRA) de longo prazo");
        lista.add("Reavaliação em 7 dias e monitoramento diário até normalização");

        return lista.toArray(new String[0]);
    }

    // ------------------------------------------------------------------ //
    //  DTO de resultado — fácil de serializar para JSON no futuro
    // ------------------------------------------------------------------ //

    public record ResultadoAnalise(
            AmostraAgua amostra,
            String impactoAmbiental,
            String[] tratamentos
    ) {}
}
