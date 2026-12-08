package com.example.mimicavp.data

data class WordCategory(val name: String, val words: List<String>)

object WordsData {

    val categories: List<WordCategory> = listOf(

        WordCategory(
            name = "Películas",
            words = listOf(
                "El Rey León", "Titanic", "Avatar", "Frozen", "Coco",
                "Spiderman", "Batman", "Shrek", "Toy Story", "Encanto",
                "Rapunzel", "La Sirenita", "Ratatouille", "Up", "Cars",
                "El Padrino", "Interstellar", "Inception", "Matrix", "Joker",
                "Alicia en el País de las Maravillas", "Mulan", "Aladdin",
                "El Señor de los Anillos", "Harry Potter"
            )
        ),

        WordCategory(
            name = "Música",
            words = listOf(
                "Bad Bunny", "J Balvin", "Shakira", "Carlos Vives", "Ozuna",
                "Daddy Yankee", "Maluma", "Karol G", "Rauw Alejandro", "Myke Towers",
                "Salsa", "Reggaeton", "Merengue", "Cumbia", "Bachata",
                "Macarena", "Despacito", "La Bamba", "Gasolina", "Mi Gente",
                "Beethoven", "Mozart", "Michael Jackson", "Elvis Presley", "The Beatles"
            )
        ),

        WordCategory(
            name = "Cultura",
            words = listOf(
                "Carnaval", "Día de los Muertos", "Semana Santa", "Navidad", "Halloween",
                "Fútbol", "Béisbol", "Olimpiadas", "Mundial", "Toros",
                "Piñata", "Parranda", "Joropo", "Marinera", "Festejo",
                "Misa de Gallo", "Año Nuevo", "Quince Años", "Boda", "Bautizo",
                "Telenovela", "Zamba", "Tango", "Flamenco", "Vals"
            )
        ),

        WordCategory(
            name = "Países",
            words = listOf(
                "Venezuela", "Perú", "Colombia", "Brasil", "Argentina",
                "México", "Chile", "Ecuador", "Bolivia", "Uruguay",
                "Estados Unidos", "España", "Francia", "Italia", "Alemania",
                "China", "Japón", "India", "Australia", "Canadá",
                "Caracas", "Lima", "Bogotá", "Buenos Aires", "Santiago"
            )
        ),

        WordCategory(
            name = "Comidas",
            words = listOf(
                "Pizza", "Hamburguesa", "Sushi", "Tacos", "Pasta",
                "Arroz con Pollo", "Paella", "Ceviche", "Arepa", "Empanada",
                "Hot Dog", "Nuggets", "Lasaña", "Ramen", "Curry",
                "Crepes", "Waffle", "Brownie", "Cheesecake", "Tiramisú",
                "Lomo Saltado", "Anticucho", "Hallaca", "Pabellón Criollo", "Tequeños"
            )
        ),

        WordCategory(
            name = "Venezuela",
            words = listOf(
                // Comidas venezolanas
                "Arepa", "Pabellón Criollo", "Hallaca", "Tequeños", "Cachapa",
                "Perico", "Mandoca", "Chicha", "Papelón con Limón", "Caraotas",
                "Asado Negro", "Mondongo", "Sancocho", "Tostones", "Yuca Frita",
                "Punta Trasera", "Pollo en Brasa", "Bollo Pelón", "Golfeado", "Bienmesabe",

                // Lugares de Venezuela
                "Salto Ángel", "Los Roques", "Roraima", "El Ávila", "Mochima",
                "Margarita", "Canaima", "Los Llanos", "Maracaibo", "Mérida",

                // Música y cultura venezolana
                "Joropo", "Gaita", "Alma Llanera", "Llanera", "Tamunangue",
                "Arpa", "Cuatro", "Maracas", "Bandola",

                // Personajes venezolanos
                "Simón Bolívar", "Andrés Bello", "Francisco Miranda", "Antonio José de Sucre",
                "Rómulo Gallegos", "Arturo Uslar Pietri", "Gustavo Dudamel",

                // Expresiones y gentilicio
                "Chamo", "Pana", "Coño", "Vaina", "Echando los kilos",
                "Chévere", "Arrecho", "Musiú", "Catire", "Beca"
            )
        ),

        WordCategory(
            name = "Perú",
            words = listOf(
                // Comidas peruanas
                "Ceviche", "Lomo Saltado", "Ají de Gallina", "Anticuchos", "Papa a la Huancaína",
                "Causa Limeña", "Arroz con Leche", "Picarones", "Chicha Morada", "Inca Kola",
                "Tiradito", "Leche de Tigre", "Rocoto Relleno", "Pachamanca", "Cuy",
                "Mazamorra Morada", "Suspiro Limeño", "Alfajores", "Tejas", "Chifa",

                // Lugares de Perú
                "Machu Picchu", "Cusco", "Lago Titicaca", "Nazca", "Amazonas",
                "Colca", "Paracas", "Huascarán", "Chan Chan", "Sipán",

                // Cultura e historia peruana
                "Inca", "Quechua", "Pachamama", "Inti Raymi", "Cajamarca",
                "Marinera", "Festejo", "Huayno", "Cajón Peruano", "Pisco",

                // Personajes peruanos
                "Mario Vargas Llosa", "Chabuca Granda", "Susana Baca", "Gastón Acurio",
                "Vallejo", "Ricardo Palma", "Micaela Bastidas",

                // Expresiones y gentilicio
                "Pata", "Causa", "Jato", "Al toque", "Pe",
                "Bacán", "Bravazo", "Chela", "Oe", "Compadre"
            )
        )
    )

    // Devuelve todas las palabras de las categorías seleccionadas, mezcladas
    fun getShuffledWords(selectedCategories: Set<String>): List<String> {
        return categories
            .filter { it.name in selectedCategories }
            .flatMap { it.words }
            .shuffled()
    }
}
