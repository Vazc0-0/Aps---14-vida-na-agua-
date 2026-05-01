package waterfilter.enums;

public enum NivelPoluicao {

    LIMPA("Limpa", "✅"),
    SEMI_POLUIDA("Semipoluída", "⚠️"),
    MUITO_POLUIDA("Muito Poluída", "🚨");

    private final String descricao;
    private final String icone;

    NivelPoluicao(String descricao, String icone) {
        this.descricao = descricao;
        this.icone = icone;
    }

    public String getDescricao() { return descricao; }
    public String getIcone()     { return icone; }

    @Override
    public String toString() {
        return icone + " " + descricao;
    }
}
