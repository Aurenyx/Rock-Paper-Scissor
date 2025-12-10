package com.mrgogu.rockpaperscissor

fun main(){
    while (true) {
        var computerchoice = ""
        var Playerschoice = ""
        println("Rock, Paper or Scissor? \n Enter your choice:")
        val randomnum = (1..3).random()
        while (true) {
            Playerschoice = readln().lowercase()
            if (Playerschoice == "rock" || Playerschoice == "scissor" || Playerschoice == "paper") {
                break
            } else {
                println("Invalid input, please enter a correct input to continue the game")
            }
        }
        when (randomnum) {
            1 -> {
                computerchoice = "rock"
            }

            2 -> {
                computerchoice = "paper"
            }

            else -> {
                computerchoice = "scissor"
            }
        }

        println(computerchoice)
        val winner = when {
            Playerschoice == computerchoice -> {
                "Tie"
            }

            Playerschoice == "rock" && computerchoice == "scissor" -> {
                "Player wins"
            }

            Playerschoice == "paper" && computerchoice == "rock" -> {
                "Player wins"
            }

            Playerschoice == "scissor" && computerchoice == "paper" -> {
                "Player wins"
            }

            else -> {
                "Computer wins"
            }
        }
        if (winner == "Tie") {
            println("Tie")
        } else {
            println(winner)
        }
    }
}