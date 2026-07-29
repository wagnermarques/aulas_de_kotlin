package biblioteca

import biblioteca.modelo.Dvd
import biblioteca.modelo.Genero
import biblioteca.modelo.Livro
import biblioteca.modelo.Membro
import biblioteca.modelo.Revista
import java.time.LocalDate

/**
 * Ponto de entrada do programa. Aqui juntamos tudo e vemos os
 * conceitos de OOP funcionando na prática.
 */
fun main() {
    val bib = Biblioteca("Biblioteca Central")

    // Criando OBJETOS (instâncias) de diferentes subclasses de ItemAcervo.
    val livro = Livro(1, "Kotlin em Ação", 2017, "Dmitry Jemerov", 360, Genero.TECNICO)
    val revista = Revista(2, "Ciência Hoje", 2023, edicao = 415, periodicidade = "Mensal")
    val dvd = Dvd(3, "A Origem", 2010, diretor = "Christopher Nolan", duracaoMin = 148)

    // Apesar de tipos diferentes, todos são ItemAcervo (POLIMORFISMO):
    // cabem na mesma lista e no mesmo método adicionar().
    listOf(livro, revista, dvd).forEach(bib::adicionar)

    val ana = Membro(1, "Ana")
    val bruno = Membro(2, "Bruno")
    bib.cadastrar(ana)
    bib.cadastrar(bruno)

    println()
    bib.listarAcervo()

    println("\n--- Empréstimos ---")
    val hoje = LocalDate.of(2026, 7, 29)

    // O "when" sobre a sealed class obriga a tratar Sucesso E Falha.
    fun tentarEmprestar(idItem: Int, membro: Membro) {
        when (val resultado = bib.emprestar(idItem, membro, hoje)) {
            is ResultadoEmprestimo.Sucesso -> {
                val e = resultado.emprestimo
                println(
                    "✅ ${membro.nome} levou ${e.item.descricaoResumida()} " +
                        "— devolver até ${e.dataDevolucaoPrevista}",
                )
            }
            is ResultadoEmprestimo.Falha ->
                println("❌ ${resultado.motivo}")
        }
    }

    tentarEmprestar(1, ana)     // ok
    tentarEmprestar(1, bruno)   // falha: já emprestado
    tentarEmprestar(2, ana)     // ok
    tentarEmprestar(99, ana)    // falha: item inexistente

    println("\nAna está com ${ana.quantidadeEmprestada} item(ns) em mãos.")

    println()
    bib.listarAcervo()
}
