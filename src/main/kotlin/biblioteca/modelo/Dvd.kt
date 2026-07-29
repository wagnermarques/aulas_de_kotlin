package biblioteca.modelo

/**
 * Terceira subclasse de ItemAcervo. Mídia física com prazo curto.
 * Prova de que dá para adicionar novos tipos ao acervo sem mexer
 * na Biblioteca — basta herdar de ItemAcervo (princípio Aberto/Fechado).
 */
class Dvd(
    id: Int,
    titulo: String,
    ano: Int,
    val diretor: String,
    val duracaoMin: Int,
) : ItemAcervo(id, titulo, ano) {

    override val tipo: String = "DVD"
    override val prazoEmprestimoDias: Int = 3

    override fun detalhes(): String =
        "💿 $titulo — dir. $diretor, $duracaoMin min"
}
