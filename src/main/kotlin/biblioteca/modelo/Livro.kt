package biblioteca.modelo

/**
 * HERANÇA — Livro É-UM ItemAcervo.
 *
 * Reaproveita id/titulo/ano/disponivel da classe-base e ACRESCENTA
 * atributos próprios (autor, páginas, gênero).
 *
 * POLIMORFISMO — sobrescreve (override) tipo, prazo e detalhes()
 * com o comportamento específico de um livro.
 */
class Livro(
    id: Int,
    titulo: String,
    ano: Int,
    val autor: String,
    val paginas: Int,
    val genero: Genero,
) : ItemAcervo(id, titulo, ano) {

    override val tipo: String = "Livro"
    override val prazoEmprestimoDias: Int = 14

    override fun detalhes(): String =
        "📖 $titulo — $autor, $paginas págs. [${genero.rotulo}]"
}
