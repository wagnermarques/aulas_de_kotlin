package biblioteca.modelo

/**
 * COMPOSIÇÃO — um Membro TEM uma coleção de empréstimos ativos.
 * (relação "tem-um", diferente da "é-um" da herança).
 *
 * ENCAPSULAMENTO — a lista interna é privada. De fora ninguém adiciona
 * ou remove itens diretamente; só através dos métodos públicos, que
 * podem aplicar regras. Expomos apenas uma visão só-leitura.
 */
class Membro(
    val id: Int,
    val nome: String,
) {
    // Estado interno protegido: mutável só aqui dentro.
    private val emprestimosAtivos = mutableListOf<Emprestimo>()

    // Visão IMUTÁVEL para o mundo externo (uma cópia da lista).
    val itensEmMaos: List<Emprestimo>
        get() = emprestimosAtivos.toList()

    val quantidadeEmprestada: Int
        get() = emprestimosAtivos.size

    fun registrarEmprestimo(emprestimo: Emprestimo) {
        emprestimosAtivos.add(emprestimo)
    }

    fun registrarDevolucao(emprestimo: Emprestimo) {
        emprestimosAtivos.remove(emprestimo)
    }
}
