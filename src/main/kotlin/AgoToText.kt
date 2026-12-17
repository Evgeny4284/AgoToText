fun main() {
    val seconds = 3600
    val result = agoToText(seconds)

    println(result)
}

fun agoToText(seconds: Int): String {
    return when {
        seconds <= 60 -> "был(а) только что"

        seconds < 60 * 60 -> {
            val minutes = seconds / 60
            "был(а) $minutes ${getMinutesWord(minutes)} назад"
        }

        seconds <= 24 * 60 * 60 -> {
            val hours = seconds / (60 * 60)
            "был(а) $hours ${getHoursWord(hours)} назад"
        }

        seconds <= 2 * 24 * 60 * 60 -> "был(а) вчера"

        seconds <= 3 * 24 * 60 * 60 -> "был(а) позавчера"

        else -> "был(а) давно"
    }
}

fun getMinutesWord(minutes: Int): String = when {
    minutes % 100 >= 11 && minutes % 100 <= 14 -> "минут"
    minutes % 10 == 1 -> "минуту"
    minutes % 10 >= 2 && minutes % 10 <= 4 -> "минуты"
    else -> "минут"
}

fun getHoursWord(hours: Int): String = when {
    hours % 100 >= 11 && hours % 100 <= 14 -> "часов"
    hours % 10 == 1 -> "час"
    hours % 10 >= 2 && hours % 10 <= 4 -> "часа"
    else -> "часов"
}
