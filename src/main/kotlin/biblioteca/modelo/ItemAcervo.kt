package biblioteca.modelo

/**
 * Reúne três pilares de OOP:
 *
 *  • ABSTRAÇÃO    — é uma classe ABSTRATA: não existe um "item genérico"
 *                   solto, então ela não pode ser instanciada diretamente.
 *                   Serve de base comum para Livro, Revista e Dvd.
 *  • HERANÇA      — as subclasses herdam id, titulo, ano e disponibilidade.
 *  • ENCAPSULAMENTO — o estado "disponivel" só pode ser alterado por
 *                   dentro da própria classe (private set).
 *
 * Além disso, implementa a interface Emprestavel: todo item do acervo
 * é, por definição, emprestável.
 */
abstract class ItemAcervo(
    val id: Int,
    val titulo: String,
    val ano: Int,
) : Emprestavel {

    // ENCAPSULAMENTO: qualquer um pode LER "disponivel",
    // mas só esta classe (e suas funções) pode ALTERAR o valor.
    var disponivel: Boolean = true
        private set

    // Membros ABSTRATOS: cada subclasse é OBRIGADA a fornecer.
    abstract val tipo: String
    abstract fun detalhes(): String

    // Funções concretas compartilhadas por todas as subclasses.
    // "internal" = visível dentro deste módulo (a Biblioteca usa),
    // mas escondido de quem só consome a biblioteca de fora.
    internal fun marcarComoEmprestado() {
        disponivel = false
    }

    internal fun marcarComoDevolvido() {
        disponivel = true
    }

    // Implementação padrão do contrato Emprestavel, reaproveitada por todos.
    override fun descricaoResumida(): String =
        "[$tipo #$id] \"$titulo\" ($ano)"
}
