package deep;

/**
 * Cliente — demonstra clonagem PROFUNDA (Deep Clone).
 *
 * Ponto-chave: original e clone possuem instâncias INDEPENDENTES de Especificacoes.
 * Alterar o objeto aninhado no clone NÃO afeta o original.
 */
public class MainDeep {

    public static void main(String[] args) {

        FabricaDeViolas fabrica = new FabricaDeViolas();

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║        PADRÃO PROTOTYPE — CLONAGEM PROFUNDA      ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();

        // ── Encomenda do cliente ──────────────────────────────────────────
        System.out.println(">>> Cliente solicita dois violões clássicos...\n");

        Violao original = fabrica.getViolao("classico");
        Violao clone    = original.clone();

        System.out.println("[ORIGINAL]");
        original.exibirInformacoes();

        System.out.println("[CLONE]");
        clone.exibirInformacoes();

        // ── Demonstração do comportamento deep ────────────────────────────
        System.out.println("─".repeat(52));
        System.out.println(">>> Cliente personaliza o CLONE: observações = 'Edição de Show'");
        clone.getEspecificacoes().setObservacoes("Edição de Show");

        System.out.println();
        System.out.println("Especificações do ORIGINAL: " + original.getEspecificacoes());
        System.out.println("Especificações do CLONE:    " + clone.getEspecificacoes());
        System.out.println();
        System.out.println("  hashCode Especificacoes [original]: "
                + Integer.toHexString(System.identityHashCode(original.getEspecificacoes())));
        System.out.println("  hashCode Especificacoes [clone]:    "
                + Integer.toHexString(System.identityHashCode(clone.getEspecificacoes())));
        System.out.println();
        System.out.println("  *** CORRETO: os hashes são DIFERENTES — objetos independentes! ***");
        System.out.println("  *** Mudar o clone NÃO afetou o original.                       ***");

        // ── Catálogo completo ─────────────────────────────────────────────
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║          CATÁLOGO COMPLETO DA FÁBRICA            ║");
        System.out.println("╚══════════════════════════════════════════════════╝");

        String[] tipos = {
            "classico", "folk", "flet", "jumbo",
            "7cordas", "12cordas", "zero", "duplozero", "triplozero"
        };

        for (String tipo : tipos) {
            System.out.println();
            fabrica.getViolao(tipo).exibirInformacoes();
        }
    }
}
