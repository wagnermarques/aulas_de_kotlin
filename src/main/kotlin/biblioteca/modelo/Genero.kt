package biblioteca.modelo

/**
 * enum class — um tipo com um conjunto FIXO e conhecido de valores.
 *
 * Cada constante pode carregar dados próprios: aqui, um rótulo amigável
 * para exibição. Use enums quando as opções são poucas e não mudam
 * (dias da semana, naipes, status, gêneros...).
 */
enum class Genero(val rotulo: String) {
    FICCAO("Ficção"),
    TECNICO("Técnico"),
    BIOGRAFIA("Biografia"),
    INFANTIL("Infantil"),
    OUTRO("Outro"),
}
