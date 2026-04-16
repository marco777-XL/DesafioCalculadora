import javax.script.ScriptEngineManager

fun main() {

    // Cria um interpretador de scripts JavaScript
    // Ele será usado para calcular a expressão matemática digitada
    val engine = ScriptEngineManager().getEngineByName("JavaScript")

    println("===== CALCULADORA INTELIGENTE =====")
    println("Digite uma expressão matemática com no mínimo 9 caracteres.")
    println("Exemplo: 5 + 7 * 9 / 2 * (5 - 4) * 2")

    // Lê a expressão digitada pelo usuário no console
    val expressao = readLine() ?: ""

    // Verifica se a expressão possui pelo menos 9 caracteres
    if (expressao.length < 9) {
        println("Erro: A expressão precisa ter no mínimo 9 caracteres.")
        return
    }

    try {
        // O interpretador JavaScript resolve a expressão matemática
        val resultado = engine.eval(expressao)

        // Exibe a expressão e o resultado
        println("\nExpressão digitada: $expressao")
        println("Resultado: $resultado")

    } catch (e: Exception) {

        // Caso a expressão tenha erro de sintaxe
        println("Erro ao calcular a expressão. Verifique os operadores ou parênteses.")
    }
}