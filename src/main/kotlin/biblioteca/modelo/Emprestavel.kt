package biblioteca.modelo

/**
 * ABSTRAÇÃO por meio de uma INTERFACE.
 *
 * A interface descreve O QUE um item emprestável precisa oferecer,
 * sem dizer COMO cada tipo faz isso. É um "contrato": quem assinar
 * (implementar) esta interface é obrigado a fornecer estes membros.
 */
interface Emprestavel {
    /** Por quantos dias este item pode ficar emprestado. */
    val prazoEmprestimoDias: Int

    /** Uma descrição curta e padronizada do item. */
    fun descricaoResumida(): String
}
