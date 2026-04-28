package deep;

/**
 * Prototype abstrato com clonagem PROFUNDA.
 * clone() chama super.clone() e em seguida cria uma nova instância
 * de Especificacoes via construtor de cópia — garantindo independência total.
 */
public abstract class Violao implements Cloneable {

    protected String         nome;
    protected String         tipo;
    protected String         descricao;
    protected Especificacoes especificacoes;
    protected String         timbre;
    protected String         indicadoPara;
    protected String         custo;

    protected Violao(String nome, String tipo, String descricao,
                     Especificacoes especificacoes,
                     String timbre, String indicadoPara, String custo) {
        this.nome            = nome;
        this.tipo            = tipo;
        this.descricao       = descricao;
        this.especificacoes  = especificacoes;
        this.timbre          = timbre;
        this.indicadoPara    = indicadoPara;
        this.custo           = custo;
    }

    @Override
    public Violao clone() {
        try {
            Violao copia = (Violao) super.clone();
            // Clonagem PROFUNDA: nova instância independente de Especificacoes
            copia.especificacoes = new Especificacoes(this.especificacoes);
            return copia;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Falha ao clonar: " + e.getMessage());
        }
    }

    public void exibirInformacoes() {
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.printf( "║  Tipo:          %-33s║%n", tipo);
        System.out.printf( "║  Nome:          %-33s║%n", nome);
        System.out.printf( "║  Timbre:        %-33s║%n", timbre);
        System.out.printf( "║  Indicado para: %-33s║%n", indicadoPara);
        System.out.printf( "║  Custo:         %-33s║%n", custo);
        System.out.printf( "║  Especificações: %-32s║%n", especificacoes);
        System.out.printf( "║  Descrição: %-37s║%n", descricao.length() > 37
                ? descricao.substring(0, 34) + "..." : descricao);
        System.out.printf( "║  hashCode Espec: %-32s║%n",
                Integer.toHexString(System.identityHashCode(especificacoes)));
        System.out.println("╚══════════════════════════════════════════════════╝");
    }

    public Especificacoes getEspecificacoes() { return especificacoes; }
    public void setNome(String nome)          { this.nome = nome; }
    public String getNome()                   { return nome; }
    public String getTipo()                   { return tipo; }
}
