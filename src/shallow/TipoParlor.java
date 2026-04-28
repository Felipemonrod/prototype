package shallow;

public enum TipoParlor {

    ZERO(
        "Zero",
        "O menor dos parlors — estrutura confortável para tocar por bastante tempo"
    ),
    DUPLO_ZERO(
        "Duplo Zero",
        "Um pouco maior que o Zero, boa sonoridade, indicado para técnicas de fingerstyle"
    ),
    TRIPLO_ZERO(
        "Triplo Zero",
        "Tamanho intermediário entre o Duplo Zero e violões de corpo completo, timbre mais peculiar"
    );

    private final String nome;
    private final String descricao;

    TipoParlor(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome()     { return nome; }
    public String getDescricao() { return descricao; }
}
