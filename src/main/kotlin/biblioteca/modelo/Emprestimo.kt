package biblioteca.modelo

import java.time.LocalDate

/**
 * data class — indicada para objetos que representam DADOS.
 *
 * O Kotlin gera automaticamente equals(), hashCode(), toString() e copy(),
 * poupando código repetitivo. Um empréstimo liga um item a um membro
 * numa determinada data.
 */
data class Emprestimo(
    val item: ItemAcervo,
    val membro: Membro,
    val dataRetirada: LocalDate,
) {
    // PROPRIEDADE CALCULADA: não guarda valor; é computada quando lida.
    // A data de devolução depende do prazo específico de cada item.
    val dataDevolucaoPrevista: LocalDate
        get() = dataRetirada.plusDays(item.prazoEmprestimoDias.toLong())
}
