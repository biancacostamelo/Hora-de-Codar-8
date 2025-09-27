import BichoVirtual as BichoVirtual

fun main() {
    println("Bem-vindo ao Simulador de Animal de Estimação Virtual!")
    println("Digite o nome do seu animal de estimação:")

    val nomePet = readLine() ?: "Baltazar Guilherme Tenório"
    val pet = BichoVirtual()

    while (true) {
        println("\nEscolha uma ação:")
        println("1. Alimentar $nomePet")
        println("2. Brincar com $nomePet")
        println("3. Verificar o status de $nomePet")
        println("4. Descansar")
        println("5. Ir ao Banheiro")
        println("6. Sair")

        val escolha = readLine()?.toIntOrNull() ?: continue

        when (escolha) {
            1 -> pet.alimentar()
            2 -> pet.brincar()
            3 -> pet.verificarStatus()
            4 -> {
                print("por quanto tempo seu bichinho vai descansar (1 a 8 horas)?")
                val tempo = readLine()?.toIntOrNull()
                when (tempo) {
                    1 -> pet.nivelCansaco -= 1.25
                    2 -> pet.nivelCansaco -= 2.50
                    3 -> pet.nivelCansaco -= 3.75
                    4 -> pet.nivelCansaco -= 5
                    5 -> pet.nivelCansaco -= 6.25
                    6 -> pet.nivelCansaco -= 7.50
                    7 -> pet.nivelCansaco -= 8.75
                    8 -> pet.nivelCansaco -= 10.0
                    else -> print("escolha entre 1 a 8")
                }
                pet.descansar()
            }
            5 -> pet.irAoBanheiro()
            6 -> {
                pet.passarTempo()
                println("Saindo do Simulador de Animal de Estimação Virtual. Adeus!")
                return
            }
            else -> println("Escolha inválida. Tente novamente.")
        }

        // Simula o tempo que passa após cada ação

        if (pet.idade >= 50) {
            println("Voce venceu o jogo!")
        }

        if (((pet.nivelCansaco >= 100) && (pet.nivelDeFome >= 100)) || (pet.nivelDeFome <= 0) || (pet.nivelFelicidade <= 0)) {
            println("Voce perdeu")
            return
        }

        if (pet.sujeira >= 100 || pet.banheiro >= 100 ){
            println("Voce perdeu")
            return
        }
    }

}