package waterfilter.model;

import waterfilter.enums.NivelPoluicao;

/**
 * Representa uma amostra de água com suas métricas de qualidade.
 *
 * Métricas utilizadas (escala 0–100):
 *  - pH            : 6.5–8.5 = ideal | fora dessa faixa indica contaminação
 *  - Turbidez (NTU): 0–1 = limpa | 1–10 = semi | >10 = muito poluída
 *  - OD (mg/L)     : >6 = limpa | 2–6 = semi | <2 = muito poluída
 *  - DBO (mg/L)    : <3 = limpa | 3–10 = semi | >10 = muito poluída
 *
 * Score final classifica o nível de poluição automaticamente.
 */
public class AmostraAgua {

    private final String id;
    private final String localColeta;
    private final double ph;
    private final double turbidez;   // NTU
    private final double oxigenioDissolvidoOD;  // mg/L
    private final double demandaBioquimicaOxigenioDBO; // mg/L

    // calculados internamente
    private final int score;
    private final NivelPoluicao nivel;

    public AmostraAgua(String id, String localColeta,
                       double ph, double turbidez,
                       double oxigenioDissolvidoOD,
                       double demandaBioquimicaOxigenioDBO) {

        this.id = id;
        this.localColeta = localColeta;
        this.ph = ph;
        this.turbidez = turbidez;
        this.oxigenioDissolvidoOD = oxigenioDissolvidoOD;
        this.demandaBioquimicaOxigenioDBO = demandaBioquimicaOxigenioDBO;

        this.score = calcularScore();
        this.nivel = classificar();
    }

    // ------------------------------------------------------------------ //
    //  Lógica de classificação
    // ------------------------------------------------------------------ //

    /**
     * Gera uma pontuação de 0 (péssima) a 100 (ótima) com base nas métricas.
     * Cada parâmetro contribui com até 25 pontos.
     */
    private int calcularScore() {
        int total = 0;

        // pH  (ideal 6.5–8.5)
        if (ph >= 6.5 && ph <= 8.5)              total += 25;
        else if ((ph >= 5.5 && ph < 6.5) ||
                 (ph > 8.5 && ph <= 9.5))         total += 12;
        // fora de 5.5–9.5 → 0 pts

        // Turbidez
        if (turbidez <= 1)                         total += 25;
        else if (turbidez <= 10)                   total += 12;

        // Oxigênio Dissolvido
        if (oxigenioDissolvidoOD >= 6)             total += 25;
        else if (oxigenioDissolvidoOD >= 2)        total += 12;

        // DBO
        if (demandaBioquimicaOxigenioDBO <= 3)     total += 25;
        else if (demandaBioquimicaOxigenioDBO <= 10) total += 12;

        return total;
    }

    private NivelPoluicao classificar() {
        if (score >= 75) return NivelPoluicao.LIMPA;
        if (score >= 40) return NivelPoluicao.SEMI_POLUIDA;
        return NivelPoluicao.MUITO_POLUIDA;
    }

    // ------------------------------------------------------------------ //
    //  Getters
    // ------------------------------------------------------------------ //

    public String getId()                   { return id; }
    public String getLocalColeta()          { return localColeta; }
    public double getPh()                   { return ph; }
    public double getTurbidez()             { return turbidez; }
    public double getOxigenioDissolvidoOD() { return oxigenioDissolvidoOD; }
    public double getDemandaBioquimicaOxigenioDBO() { return demandaBioquimicaOxigenioDBO; }
    public int    getScore()                { return score; }
    public NivelPoluicao getNivel()         { return nivel; }
}
