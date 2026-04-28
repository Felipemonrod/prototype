package deep;

/**
 * Objeto mutável aninhado dentro de Violao.
 * Possui construtor de cópia para suportar clonagem PROFUNDA.
 * Na clonagem profunda, cada clone recebe sua PRÓPRIA instância.
 */
public class Especificacoes {

    private String  tipoCorda;
    private int     numeroCordas;
    private boolean necessitaAmplificacao;
    private String  observacoes;

    public Especificacoes(String tipoCorda, int numeroCordas,
                          boolean necessitaAmplificacao, String observacoes) {
        this.tipoCorda             = tipoCorda;
        this.numeroCordas          = numeroCordas;
        this.necessitaAmplificacao = necessitaAmplificacao;
        this.observacoes           = observacoes;
    }

    /** Construtor de cópia — usado pelo clone() profundo em Violao. */
    public Especificacoes(Especificacoes outra) {
        this.tipoCorda             = outra.tipoCorda;
        this.numeroCordas          = outra.numeroCordas;
        this.necessitaAmplificacao = outra.necessitaAmplificacao;
        this.observacoes           = outra.observacoes;
    }

    public String  getTipoCorda()             { return tipoCorda; }
    public int     getNumeroCordas()          { return numeroCordas; }
    public boolean isNecessitaAmplificacao()  { return necessitaAmplificacao; }
    public String  getObservacoes()           { return observacoes; }

    public void setTipoCorda(String tipoCorda)         { this.tipoCorda = tipoCorda; }
    public void setNumeroCordas(int numeroCordas)      { this.numeroCordas = numeroCordas; }
    public void setNecessitaAmplificacao(boolean v)   { this.necessitaAmplificacao = v; }
    public void setObservacoes(String observacoes)     { this.observacoes = observacoes; }

    @Override
    public String toString() {
        return String.format(
            "%d cordas de %s | Amplificação: %s | %s",
            numeroCordas, tipoCorda,
            necessitaAmplificacao ? "necessária" : "não necessária",
            observacoes
        );
    }
}
