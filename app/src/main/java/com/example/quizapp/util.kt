package com.example.quizapp

import com.example.quizapp.model.Question

object Constants {
    const val USER_NAME: String = "user_name"
    const val TOTAL_QUESTIONS: String = "total_questions"
    const val CORRECT_ANSWERS: String = "correct_answers"

    fun getQuestions(): MutableList<Question> {
        val questions = mutableListOf<Question>()

        val ques1 = Question(1, "Guess the Pokémon.", R.drawable.cubone,
            "Rhyhorn", "Phanpy", "Cubone", "Marowak", 3)
        questions.add(ques1)

        val ques2 = Question(2, "Guess the Pokémon.", R.drawable.vulpix,
            "Ninetales", "Flareon", "Growlithe", "Vulpix", 4)
        questions.add(ques2)

        val ques3 = Question(3, "Guess the Pokémon.", R.drawable.psyduck,
            "Slowpoke", "Golduck", "Psyduck", "Starmie", 3)
        questions.add(ques3)

        val ques4 = Question(4, "Guess the Pokémon.", R.drawable.pikachu,
            "Raichu", "Dedenne", "Pikachu", "Plusle", 3)
        questions.add(ques4)

        val ques5 = Question(5, "Guess the Pokémon.", R.drawable.snorlax,
            "Slaking", "Snorlax", "Guzzlord", "Wailord", 2)
        questions.add(ques5)

        val ques6 = Question(6, "Guess the Pokémon.", R.drawable.mewtwo,
            "Alakazam", "Deoxys", "Mewtwo", "Ditto", 3)
        questions.add(ques6)

        val ques7 = Question(7, "Guess the Pokémon.", R.drawable.mew,
            "Mewtwo", "Clefairy", "Arceus", "Mew", 4)
        questions.add(ques7)

        val ques8 = Question(8, "Guess the Pokémon.", R.drawable.charmeleon,
            "Charizard", "Quilava", "Charmeleon", "Monferno", 3)
        questions.add(ques8)

        val ques9 = Question(9, "Guess the Pokémon.", R.drawable.squirtle,
            "Wartortle", "Squirtle", "Turtwig", "Blastoise", 2)
        questions.add(ques9)

        val ques10 = Question(10, "Guess the Pokémon.", R.drawable.bulbasaur,
            "Venusaur", "Chikorita", "Bulbasaur", "Oddish", 3)
        questions.add(ques10)

        val ques11 = Question(11, "Guess the Pokémon.", R.drawable.dragonite,
            "Gyarados", "Salamence", "Dragonite", "Charizard", 3)
        questions.add(ques11)

        val ques12 = Question(12, "Guess the Pokémon.", R.drawable.lapras,
            "Walrein", "Lapras", "Cloyster", "Kingdra", 2)
        questions.add(ques12)

        val ques13 = Question(13, "Guess the Pokémon.", R.drawable.feraligatr,
            "Croconaw", "Krookodile", "Gyarados", "Feraligatr", 4)
        questions.add(ques13)

        val ques14 = Question(14, "Guess the Pokémon.", R.drawable.alakazam,
            "Kadabra", "Mewtwo", "Alakazam", "Hypno", 3)
        questions.add(ques14)

        val ques15 = Question(15, "Guess the Pokémon.", R.drawable.primeape,
            "Machoke", "Primeape", "Mankey", "Hitmonlee", 2)
        questions.add(ques15)

        val ques16 = Question(16, "Guess the Pokémon.", R.drawable.gyarados,
            "Dragonite", "Seadra", "Gyarados", "Kingler", 3)
        questions.add(ques16)

        val ques17 = Question(17, "Guess the Pokémon.", R.drawable.gengar,
            "Haunter", "Banette", "Sableye", "Gengar", 4)
        questions.add(ques17)

        val ques18 = Question(18, "Guess the Pokémon.", R.drawable.jigglypuff,
            "Clefable", "Igglybuff", "Wigglytuff", "Jigglypuff", 4)
        questions.add(ques18)

        val ques19 = Question(19, "Guess the Pokémon.", R.drawable.dugtrio,
            "Dodrio", "Dugtrio", "Graveler", "Moleman", 2)
        questions.add(ques19)

        val ques20 = Question(20, "Guess the Pokémon.", R.drawable.graveler,
            "Golem", "Rhydon", "Graveler", "Geodude", 3)
        questions.add(ques20)

        val ques21 = Question(21, "Guess the Pokémon.", R.drawable.onix,
            "Steelix", "Gyarados", "Onix", "Rayquaza", 3)
        questions.add(ques21)

        val ques22 = Question(22, "Guess the Pokémon.", R.drawable.pidgeotto,
            "Pidgeot", "Fearow", "Pidgeotto", "Pidgey", 3)
        questions.add(ques22)

        return questions
    }
}
