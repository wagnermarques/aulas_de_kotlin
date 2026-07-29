package biblioteca

import biblioteca.modelo.Emprestimo
import biblioteca.modelo.ItemAcervo
import biblioteca.modelo.Membro
import java.time.LocalDate

/**
 * sealed class — uma hierarquia FECHADA de resultados possíveis.
 *
 * Só existem estes dois subtipos. Combinada com "when", o compilador
 * garante em tempo de compilação que TODOS os casos foram tratados.
 * Ótimo para representar "deu certo" x "deu errado" sem exceções.
 */
sealed class ResultadoEmprestimo {
    data class Sucesso(val emprestimo: Emprestimo) : ResultadoEmprestimo()
    data class Falha(val motivo: String) : ResultadoEmprestimo()
}

/**
 * COMPOSIÇÃO / AGREGAÇÃO — a Biblioteca é formada por um acervo de itens
 * e por membros cadastrados. É ela quem guarda as REGRAS DE NEGÓCIO
 * (limite de empréstimos, disponibilidade etc.).
 */
class Biblioteca(val nome: String) {

    private val acervo = mutableListOf<ItemAcervo>()
    private val membros = mutableListOf<Membro>()

    fun adicionar(item: ItemAcervo) {
        acervo.add(item)
    }

    fun cadastrar(membro: Membro) {
        membros.add(membro)
    }

    /**
     * POLIMORFISMO em ação: percorremos qualquer ItemAcervo de forma
     * uniforme, mas cada objeto imprime seus PRÓPRIOS detalhes().
     */
    fun listarAcervo() {
        println("=== Acervo de $nome ===")
        for (item in acervo) {
            val status = if (item.disponivel) "disponível" else "emprestado"
            println("  ${item.detalhes()}  ($status)")
        }
    }

    fun emprestar(
        idItem: Int,
        membro: Membro,
        hoje: LocalDate = LocalDate.now(),
    ): ResultadoEmprestimo {
        val item = acervo.find { it.id == idItem }
            ?: return ResultadoEmprestimo.Falha("Item #$idItem não existe no acervo.")

        if (!item.disponivel) {
            return ResultadoEmprestimo.Falha("\"${item.titulo}\" já está emprestado.")
        }
        if (membro.quantidadeEmprestada >= LIMITE_POR_MEMBRO) {
            return ResultadoEmprestimo.Falha(
                "${membro.nome} atingiu o limite de $LIMITE_POR_MEMBRO itens.",
            )
        }

        item.marcarComoEmprestado()
        val emprestimo = Emprestimo(item, membro, hoje)
        membro.registrarEmprestimo(emprestimo)
        return ResultadoEmprestimo.Sucesso(emprestimo)
    }

    fun devolver(emprestimo: Emprestimo) {
        emprestimo.item.marcarComoDevolvido()
        emprestimo.membro.registrarDevolucao(emprestimo)
    }

    companion object {
        // companion object — membro "estático" ligado à CLASSE, não à instância.
        // const val é uma constante conhecida em tempo de compilação.
        const val LIMITE_POR_MEMBRO = 3
    }
}
