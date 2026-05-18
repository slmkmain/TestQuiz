package com.example.testquiz

public  object qestData {
    var niceAnswer = 0

    val qests = listOf(
        qest("Сколько часов в году?", listOf("8760", "9256", "8114", "7860"),
            "8760"),
        qest("Чему равно 6+6*6-6*6+6?", listOf("0", "6", "12", "36"),
            "12"),
        qest("Сколько памяти занимает тип данных int?", listOf("2 байта", "4 байта", "8 байт", "16 байт"),
            "4 байта"),
        qest("Сколько грамм сахара в 1 кг бамбука?", listOf("10", "30", "100", "нету"),
            "30")
    )
}