package deep;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Registro de protótipos — armazena uma instância de cada violão
 * e entrega clones profundos sob demanda.
 */
public class FabricaDeViolas {

    private final Map<String, Violao> prototipos = new HashMap<>();

    public FabricaDeViolas() {
        registrarPrototipos();
    }

    private void registrarPrototipos() {
        prototipos.put("classico",    new ViolaoClassico());
        prototipos.put("folk",        new ViolaoFolk());
        prototipos.put("flet",        new ViolaoFlet());
        prototipos.put("jumbo",       new ViolaoJumbo());
        prototipos.put("7cordas",     new Violao7Cordas());
        prototipos.put("12cordas",    new Violao12Cordas());
        prototipos.put("zero",        new ViolaoParlor(TipoParlor.ZERO));
        prototipos.put("duplozero",   new ViolaoParlor(TipoParlor.DUPLO_ZERO));
        prototipos.put("triplozero",  new ViolaoParlor(TipoParlor.TRIPLO_ZERO));
    }

    public Violao getViolao(String tipo) {
        Violao prototipo = prototipos.get(tipo.toLowerCase());
        if (prototipo == null) {
            throw new IllegalArgumentException("Tipo não cadastrado: " + tipo
                    + ". Disponíveis: " + prototipos.keySet());
        }
        return prototipo.clone();
    }

    public Set<String> listarTipos() { return prototipos.keySet(); }
}
