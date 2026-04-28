package shallow;

public class ViolaoClassico extends Violao {

    public ViolaoClassico() {
        super(
            "Violão Clássico",
            "Clássico",
            "Modelo acústico de seis cordas de nylon. Leve, macio e acessível.",
            new Especificacoes("Nylon", 6, false, "Ideal para iniciantes"),
            "Suave e delicado",
            "Iniciantes e músicos casuais",
            "Baixo"
        );
    }
}
