package biblioteca.modelo

/**
 * Outra subclasse de ItemAcervo. Repare que cada tipo escolhe um
 * prazo de empréstimo diferente — isso é POLIMORFISMO: o mesmo
 * "prazoEmprestimoDias" responde de forma distinta em cada classe.
 */
class Revista(
    id: Int,
    titulo: String,
    ano: Int,
    val edicao: Int,
    val periodicidade: String,
) : ItemAcervo(id, titulo, ano) {

    override val tipo: String = "Revista"
    override val prazoEmprestimoDias: Int = 7

    override fun detalhes(): String =
        "📰 $titulo — edição $edicao ($periodicidade)"
}
