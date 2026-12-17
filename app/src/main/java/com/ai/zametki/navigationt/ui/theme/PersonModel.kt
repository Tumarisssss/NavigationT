package com.ai.zametki.navigationt.ui.theme

data class PersonModel(
    val name: String,
    val image: String,
    val id: Int
)

val personList = listOf(
    PersonModel(id = 0, name = "Tumaris", image = "https://picsum.photos/id/256/100/100"),
    PersonModel(id = 1, name = "Gozzall", image = "https://picsum.photos/id/354/100/100"),
    PersonModel(id = 2, name = "Shaxsanem", image = "https://picsum.photos/id/245/100/100")
)
