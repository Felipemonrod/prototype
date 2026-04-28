package shallow;

public class ViolaoParlor extends Violao {

    private final TipoParlor tipoParlor;

    public ViolaoParlor(TipoParlor tipoParlor) {
        super(
            "Violão Parlor " + tipoParlor.getNome(),
            "Parlor (" + tipoParlor.getNome() + ")",
            tipoParlor.getDescricao(),
            new Especificacoes("Nylon ou Aço", 6, false, "Uso casual e não profissional"),
            "Suave e compacto",
            "Uso casual / iniciantes",
            "Baixo-Médio"
        );
        this.tipoParlor = tipoParlor;
    }

    public TipoParlor getTipoParlor() { return tipoParlor; }
}
