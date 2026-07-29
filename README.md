# Biblioteca OOP — Orientação a Objetos com Kotlin

Projeto didático que modela uma pequena **biblioteca** para demonstrar,
na prática, os conceitos de Programação Orientada a Objetos em Kotlin.

## Como rodar

Você **não precisa** instalar Kotlin nem Gradle. O *wrapper* cuida de tudo:

```bash
./gradlew run
```

Na primeira execução ele baixa o Gradle e o compilador Kotlin (precisa de
internet). Para só compilar sem executar: `./gradlew build`.

## Os 4 pilares da OOP (e onde vê-los no código)

| Pilar | O que é | Onde no projeto |
|-------|---------|-----------------|
| **Abstração** | Modelar só o essencial; esconder detalhes | `Emprestavel` (interface) e `ItemAcervo` (classe abstrata) |
| **Encapsulamento** | Proteger o estado interno; expor só o necessário | `disponivel` com `private set`; lista privada em `Membro` |
| **Herança** | Reaproveitar uma base comum ("é-um") | `Livro`, `Revista`, `Dvd` herdam de `ItemAcervo` |
| **Polimorfismo** | O mesmo método se comporta diferente por tipo | `detalhes()` e `prazoEmprestimoDias` em cada subclasse |

## Estrutura

```
src/main/kotlin/biblioteca/
├── Main.kt              → função main(); junta tudo e demonstra o uso
├── Biblioteca.kt        → COMPOSIÇÃO + regras de negócio; sealed class de resultado
└── modelo/
    ├── Emprestavel.kt   → INTERFACE (abstração / contrato)
    ├── ItemAcervo.kt    → CLASSE ABSTRATA (herança + encapsulamento)
    ├── Livro.kt         → subclasse concreta
    ├── Revista.kt       → subclasse concreta
    ├── Dvd.kt           → subclasse concreta
    ├── Membro.kt        → COMPOSIÇÃO (tem uma lista de empréstimos)
    ├── Emprestimo.kt    → data class + propriedade calculada
    └── Genero.kt        → enum class
```

## Recursos de Kotlin usados

- **classe abstrata** e **interface** — `ItemAcervo`, `Emprestavel`
- **herança** e **override** — subclasses de `ItemAcervo`
- **`val`/`var`** e visibilidade (`private`, `internal`) — encapsulamento
- **`data class`** — `Emprestimo` (equals/hashCode/toString/copy de graça)
- **`enum class`** — `Genero`
- **`sealed class`** + **`when`** exaustivo — `ResultadoEmprestimo`
- **`companion object`** e **`const val`** — `Biblioteca.LIMITE_POR_MEMBRO`
- **propriedade calculada** (`get()`) — `dataDevolucaoPrevista`

## Ideias para exercícios em aula

1. Criar um novo tipo `Audiolivro : ItemAcervo` com prazo próprio.
2. Impedir empréstimo de itens com `ano` no futuro.
3. Adicionar `multa por atraso` calculada a partir da data de devolução.
4. Cadastrar dois membros com o mesmo `id` e discutir como evitar.
