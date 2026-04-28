# Padrão Prototype — Fábrica de Violões

Aplicação Java que demonstra o **Padrão de Projeto Prototype** (GoF) por meio de uma fábrica de violões com dois modos de clonagem: **superficial (shallow)** e **profunda (deep)**.

## Cenário

A fábrica produz 9 tipos de violão, cada um com características distintas:

| Tipo | Cordas | Timbre | Indicado para |
| --- | --- | --- | --- |
| Clássico | 6 Nylon | Suave | Iniciantes |
| Folk | 6 Aço | Encorpado | Pop e Rock |
| Flet | 6 Nylon | Suave/refinado | Profissionais |
| Jumbo | 6 Aço | Grave/encorpado | Country e Blues |
| 7 Cordas | 7 Nylon | Graves profundos | Choro e Samba |
| 12 Cordas | 12 Aço | Ressonância plena | Intermediários/Avançados |
| Parlor Zero | 6 | Suave/compacto | Uso casual |
| Parlor Duplo Zero | 6 | Suave/compacto | Fingerstyle |
| Parlor Triplo Zero | 6 | Suave/compacto | Uso casual |

## Estrutura do Projeto

```text
src/
├── shallow/          # Clonagem Superficial
│   ├── Especificacoes.java
│   ├── TipoParlor.java
│   ├── Violao.java           ← clone() usa super.clone() apenas
│   ├── ViolaoClassico.java
│   ├── ViolaoFolk.java
│   ├── ViolaoFlet.java
│   ├── ViolaoJumbo.java
│   ├── Violao7Cordas.java
│   ├── Violao12Cordas.java
│   ├── ViolaoParlor.java
│   ├── FabricaDeViolas.java  ← registro de protótipos
│   └── MainShallow.java
│
└── deep/             # Clonagem Profunda
    ├── Especificacoes.java   ← + construtor de cópia
    ├── TipoParlor.java
    ├── Violao.java           ← clone() cria nova Especificacoes
    ├── ViolaoClassico.java
    ├── ViolaoFolk.java
    ├── ViolaoFlet.java
    ├── ViolaoJumbo.java
    ├── Violao7Cordas.java
    ├── Violao12Cordas.java
    ├── ViolaoParlor.java
    ├── FabricaDeViolas.java
    └── MainDeep.java
```

## Diferença entre Shallow e Deep Clone

### Shallow (superficial)

`clone()` copia apenas as referências. O campo `Especificacoes` do clone aponta para o **mesmo objeto** do original.

```java
// shallow/Violao.java
return (Violao) super.clone(); // Especificacoes é compartilhada
```

**Consequência:** alterar `Especificacoes` no clone altera também no original.

### Deep (profunda)

`clone()` cria uma **nova instância** de `Especificacoes` via construtor de cópia.

```java
// deep/Violao.java
Violao copia = (Violao) super.clone();
copia.especificacoes = new Especificacoes(this.especificacoes); // independente
return copia;
```

**Consequência:** original e clone são completamente independentes.

## Como Executar

```bash
# Compilar
javac -d out src/shallow/*.java src/deep/*.java

# Clonagem Superficial
java -Dfile.encoding=UTF-8 -cp out shallow.MainShallow

# Clonagem Profunda
java -Dfile.encoding=UTF-8 -cp out deep.MainDeep
```

> **Requisito:** JDK 11 ou superior.
