package com.example.mimicavp.data

data class WordCategory(val name: String, val words: List<String>)

object WordsData {
    val categories: List<WordCategory> = listOf(
        WordCategory("Películas", listOf("El Rey León", "Titanic", "Avatar", "Frozen", "Coco", "Spiderman", "Batman", "Shrek", "Toy Story", "Encanto", "Rapunzel", "La Sirenita", "Ratatouille", "Up", "Cars", "El Padrino", "Interstellar", "Inception", "Matrix", "Joker", "Alicia en el País de las Maravillas", "Mulan", "Aladdin", "El Señor de los Anillos", "Harry Potter")),
        WordCategory("Música", listOf("Bad Bunny", "J Balvin", "Shakira", "Carlos Vives", "Ozuna", "Daddy Yankee", "Maluma", "Karol G", "Rauw Alejandro", "Myke Towers", "Salsa", "Reggaeton", "Merengue", "Cumbia", "Bachata", "Macarena", "Despacito", "La Bamba", "Gasolina", "Mi Gente", "Beethoven", "Mozart", "Michael Jackson", "Elvis Presley", "The Beatles")),
        WordCategory("Cultura", listOf("Carnaval", "Día de los Muertos", "Semana Santa", "Navidad", "Halloween", "Fútbol", "Béisbol", "Olimpiadas", "Mundial", "Toros", "Piñata", "Parranda", "Joropo", "Marinera", "Festejo", "Misa de Gallo", "Año Nuevo", "Quince Años", "Boda", "Bautizo", "Telenovela", "Zamba", "Tango", "Flamenco", "Vals")),
        WordCategory("Países", listOf("Venezuela", "Colombia", "Brasil", "Argentina", "México", "Chile", "Ecuador", "Bolivia", "Uruguay", "Estados Unidos", "España", "Francia", "Italia", "Alemania", "China", "Japón", "India", "Australia", "Canadá", "Caracas", "Bogotá", "Buenos Aires", "Santiago")),
        WordCategory("Comidas", listOf("Pizza", "Hamburguesa", "Sushi", "Tacos", "Pasta", "Arroz con Pollo", "Paella", "Ceviche", "Arepa", "Empanada", "Hot Dog", "Nuggets", "Lasaña", "Ramen", "Curry", "Crepes", "Waffle", "Brownie", "Cheesecake", "Tiramisú", "Anticucho", "Hallaca", "Pabellón Criollo", "Tequeños")),
        WordCategory("Venezuela", listOf("Arepa", "Pabellón Criollo", "Hallaca", "Tequeños", "Cachapa", "Perico", "Mandoca", "Chicha", "Papelón con Limón", "Caraotas", "Asado Negro", "Mondongo", "Sancocho", "Tostones", "Yuca Frita", "Punta Trasera", "Pollo en Brasa", "Bollo Pelón", "Golfeado", "Bienmesabe", "Salto Ángel", "Los Roques", "Roraima", "El Ávila", "Mochima", "Margarita", "Canaima", "Los Llanos", "Maracaibo", "Mérida", "Joropo", "Gaita", "Alma Llanera", "Llanera", "Tamunangue", "Arpa", "Cuatro", "Maracas", "Bandola", "Simón Bolívar", "Andrés Bello", "Francisco Miranda", "Antonio José de Sucre", "Rómulo Gallegos", "Arturo Uslar Pietri", "Gustavo Dudamel", "Chamo", "Pana", "Coño", "Vaina", "Echando los kilos", "Chévere", "Arrecho", "Musiú", "Catire", "Beca"))
    )
    fun getShuffledWords(selectedCategories: Set<String>): List<String> =
        categories.filter { it.name in selectedCategories }.flatMap { it.words }.shuffled()
}