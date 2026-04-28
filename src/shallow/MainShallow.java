package shallow;

/**
 * Cliente — demonstra clonagem SUPERFICIAL (Shallow Clone).
 *
 * Ponto-chave: original e clone compartilham o MESMO objeto Especificacoes.
 * Alterar o objeto aninhado no clone altera também no original.
 */
public class MainShallow {

    public static void main(String[] args) {

        FabricaDeViolas fabrica = new FabricaDeViolas();

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║       PADRÃO PROTOTYPE — CLONAGEM SUPERFICIAL    ║");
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

        // ── Demonstração do comportamento shallow ─────────────────────────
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
        System.out.println("  *** PROBLEMA: ambos apontam para o MESMO objeto! ***");
        System.out.println("  *** Mudar o clone afetou o original também.       ***");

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
