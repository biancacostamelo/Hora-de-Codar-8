class BichoVirtual {

    var nome = ""
    var nivelDeFome = 50
    var nivelFelicidade = 50
    var perdeu = false
    var nivelCansaco = 50.0
    var idade = 1
    var banheiro = 50
    var sujeira = 10

    fun alimentar() {
        nivelDeFome -= 10
        banheiro += 5
        println("$nome foi alimentado. O nível de fome diminuiu.")
    }

    fun brincar() {
        nivelFelicidade += 10
        nivelCansaco += 10.0
        nivelDeFome += 10
        sujeira += 10
        banheiro += 10
        println("$nome está brincando e se sentindo mais feliz.")
    }

    fun irAoBanheiro(){
        banheiro = 0
        sujeira = 0
    }

    fun descansar(){
        nivelDeFome += 10
    }

    fun verificarStatus() {
        println("Status atual de $nome:")
        println("Nível de fome: $nivelDeFome")
        println("Nível de felicidade: $nivelFelicidade")
        println("Nivel de4 cansaço: $nivelCansaco")
        println("Nivel de sujeira: $sujeira")
        println("Vontade de ir ao banheiro: $banheiro")
        println("Idade do $nome: $idade")
    }

    fun passarTempo() {
        nivelDeFome += 3
        idade += 1
        nivelFelicidade -= 30
        nivelCansaco += 10.0
        println("$nome está ficando mais velho.")
    }
}

