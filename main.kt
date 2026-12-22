// Базовый уровкень

// class Product(val calories: Double, val weight: Double)
// {
//     fun getInfo(): String
//     {
//         return "Калорийность 100 г: ${calories} ккал, Вес продукта: ${weight} г"
//     }

//     fun totalCalories(): Double
//     {
//         return (calories / 100.0) * weight
//     }
// }

// fun main()
// {
//     print("Калории: ")
//     val calories = readLine()!!.toDouble()
    
//     print("Вес: ")
//     val weight = readLine()!!.toDouble()
    
//     val product = Product(calories, weight)

//     println(product.getInfo())
//     println("Общая калорийность: ${product.totalCalories()} ккал")
// }



// Средний уровкень

class Time(var hours: Int = 0, var minutes: Int = 0, var seconds: Int = 0)
{
    fun getInfo(): String
    {
        return "${hours}:${minutes}:${seconds}"
    }

    fun totalSeconds(): Int
    {
        return hours * 3600 + minutes * 60 + seconds
    }

    fun addFiveSeconds()
    {
        seconds += 5
        if (seconds >= 60)
        {
            minutes += seconds / 60
            seconds %= 60
        }
        if (minutes >= 60)
        {
            hours += minutes / 60
            minutes %= 60
        }
        if (hours >= 24)
        {
            hours %= 24
        }
    }

    fun destroy()
    {
        println("Уничтожен")
    }
}

fun main()
{
    val defaultTime = Time()
    println("Объект по умолчанию: ${defaultTime.getInfo()}")
    defaultTime.destroy()
    println()

    val constTime = Time(12, 59, 58)
    println("Объект с константами: ${constTime.getInfo()}")
    println("Всего секунд: ${constTime.totalSeconds()}")
    constTime.addFiveSeconds()
    println("После увеличения на 5 секунд: ${constTime.getInfo()}")
    constTime.destroy()
    println()

    print("Часы: ")
    val hours = readLine()!!.toInt()

    print("Минуты: ")
    val minutes = readLine()!!.toInt()

    print("Секунды: ")
    val seconds = readLine()!!.toInt()

    val time = Time(hours, minutes, seconds)
    println(time.getInfo())
    println("Всего секунд: ${time.totalSeconds()}")
    time.addFiveSeconds()
    println("После увеличения на 5 секунд: ${time.getInfo()}")
    time.destroy()
}
