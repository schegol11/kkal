// ----- 11.1 -----




// Базовый уровень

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

// class Time(var hours: Int = 0, var minutes: Int = 0, var seconds: Int = 0)
// {
//     fun getInfo(): String
//     {
//         return "${hours}:${minutes}:${seconds}"
//     }

//     fun totalSeconds(): Int
//     {
//         return hours * 3600 + minutes * 60 + seconds
//     }

//     fun addFiveSeconds()
//     {
//         seconds += 5
//         if (seconds >= 60)
//         {
//             minutes += seconds / 60
//             seconds %= 60
//         }
//         if (minutes >= 60)
//         {
//             hours += minutes / 60
//             minutes %= 60
//         }
//         if (hours >= 24)
//         {
//             hours %= 24
//         }
//     }

//     fun destroy()
//     {
//         println("Уничтожен")
//     }
// }

// fun main()
// {
//     val defaultTime = Time()
//     println("Объект по умолчанию: ${defaultTime.getInfo()}")
//     defaultTime.destroy()
//     println()

//     val constTime = Time(12, 59, 58)
//     println("Объект с константами: ${constTime.getInfo()}")
//     println("Всего секунд: ${constTime.totalSeconds()}")
//     constTime.addFiveSeconds()
//     println("После увеличения на 5 секунд: ${constTime.getInfo()}")
//     constTime.destroy()
//     println()

//     print("Часы: ")
//     val hours = readLine()!!.toInt()

//     print("Минуты: ")
//     val minutes = readLine()!!.toInt()

//     print("Секунды: ")
//     val seconds = readLine()!!.toInt()

//     val time = Time(hours, minutes, seconds)
//     println(time.getInfo())
//     println("Всего секунд: ${time.totalSeconds()}")
//     time.addFiveSeconds()
//     println("После увеличения на 5 секунд: ${time.getInfo()}")
//     time.destroy()
// }





// ----- 11.2 -----





// Базовый уровень

// open class Product(val calories: Double, val weight: Double)
// {
//     open fun getInfo(): String
//     {
//         return "Калорийность 100 г: $calories ккал, Вес продукта: $weight г"
//     }

//     fun totalCalories(): Double
//     {
//         return (calories / 100.0) * weight
//     }
// }

// class VitaminProduct(calories: Double, weight: Double, val vitaminCPerGram: Double) : Product(calories, weight)
// {
//     override fun getInfo(): String
//     {
//         return "${super.getInfo()}, Витамин С в 1 г: $vitaminCPerGram мг"
//     }

//     fun totalVitaminC(): Double
//     {
//         return vitaminCPerGram * weight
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
//     println()

//     print("Калории (продукт с витамином): ")
//     val vitCalories = readLine()!!.toDouble()

//     print("Вес (продукт с витамином): ")
//     val vitWeight = readLine()!!.toDouble()

//     print("Витамин С в 1 грамме (мг): ")
//     val vitaminC = readLine()!!.toDouble()

//     val vitProduct = VitaminProduct(vitCalories, vitWeight, vitaminC)
//     println(vitProduct.getInfo())
//     println("Общая калорийность: ${vitProduct.totalCalories()} ккал")
//     println("Всего витамина С в продукте: ${vitProduct.totalVitaminC()} мг")
// }



// Средний уровень

// import java.util.Scanner

// open class Time(var hours: Int = 0, var minutes: Int = 0, var seconds: Int = 0)
// {
//     open fun getInfo(): String
//     {
//         return "${hours}:${minutes}:${seconds}"
//     }

//     fun totalSeconds(): Int
//     {
//         return hours * 3600 + minutes * 60 + seconds
//     }

//     fun addFiveSeconds()
//     {
//         seconds += 5
//         if (seconds >= 60)
//         {
//             minutes += seconds / 60
//             seconds %= 60
//         }
//         if (minutes >= 60)
//         {
//             hours += minutes / 60
//             minutes %= 60
//         }
//         if (hours >= 24)
//         {
//             hours %= 24
//         }
//     }

//     fun destroy()
//     {
//         println("Уничтожен")
//     }
// }

// class TrainSchedule(val trainNumber: String, val destination: String, hours: Int, minutes: Int, seconds: Int) : Time(hours, minutes, seconds)
// {
//     override fun getInfo(): String
//     {
//         return "Поезд №$trainNumber ($destination), время отправления: ${super.getInfo()}"
//     }

//     fun minutesUntilDeparture(currentHours: Int, currentMinutes: Int, currentSeconds: Int): Int
//     {
//         val departureSeconds = totalSeconds()
//         val currentTotalSeconds = currentHours * 3600 + currentMinutes * 60 + currentSeconds
//         val differenceSeconds = if (departureSeconds >= currentTotalSeconds)
//         {
//             departureSeconds - currentTotalSeconds
//         }
//         else
//         {
//             (86400 - currentTotalSeconds) + departureSeconds
//         }
//         return differenceSeconds / 60
//     }
// }

// fun main()
// {
//     val scanner = Scanner(System.`in`, "CP866")

//     print("Часы: ")
//     val hours = scanner.nextLine().toInt()

//     print("Минуты: ")
//     val minutes = scanner.nextLine().toInt()

//     print("Секунды: ")
//     val seconds = scanner.nextLine().toInt()

//     val time = Time(hours, minutes, seconds)
//     println(time.getInfo())
//     println("Всего секунд: ${time.totalSeconds()}")
//     time.addFiveSeconds()
//     println("После увеличения на 5 секунд: ${time.getInfo()}")
//     println()

//     print("Номер поезда: ")
//     val trainNumber = scanner.nextLine()

//     print("Направление: ")
//     val destination = scanner.nextLine()

//     print("Часы отправления: ")
//     val departureHours = scanner.nextLine().toInt()

//     print("Минуты отправления: ")
//     val departureMinutes = scanner.nextLine().toInt()

//     print("Секунды отправления: ")
//     val departureSeconds = scanner.nextLine().toInt()

//     val train = TrainSchedule(trainNumber, destination, departureHours, departureMinutes, departureSeconds)
//     println(train.getInfo())
//     println()

//     print("Текущие часы: ")
//     val currentHours = scanner.nextLine().toInt()

//     print("Текущие минуты: ")
//     val currentMinutes = scanner.nextLine().toInt()

//     print("Текущие секунды: ")
//     val currentSeconds = scanner.nextLine().toInt()

//     println("Минут до отправления поезда №${train.trainNumber}: ${train.minutesUntilDeparture(currentHours, currentMinutes, currentSeconds)}")
// }





// 11.3



// Базовый уровень

open class Cable(val type: String, val coreCount: Int, val diameter: Double)
{
    open fun quality(): Double
    {
        return diameter / coreCount
    }

    open fun getInfo(): String
    {
        return "Тип кабеля: $type, Количество жил: $coreCount, Диаметр: $diameter, Качество: ${quality()}"
    }
}

class BraidedCable(type: String, coreCount: Int, diameter: Double, val hasBraid: Boolean) : Cable(type, coreCount, diameter)
{
    override fun quality(): Double
    {
        return if (hasBraid)
        {
            2.0 * super.quality()
        }
        else
        {
            0.7 * super.quality()
        }
    }

    override fun getInfo(): String
    {
        val braidText = if (hasBraid) "есть" else "нет"
        return "Тип кабеля: $type, Количество жил: $coreCount, Диаметр: $diameter, Наличие оплетки: $braidText, Качество: ${quality()}"
    }
}

fun main()
{
    print("Тип кабеля: ")
    val type = readLine()!!

    print("Количество жил: ")
    val coreCount = readLine()!!.toInt()

    print("Диаметр: ")
    val diameter = readLine()!!.toDouble()

    val cable = Cable(type, coreCount, diameter)
    println(cable.getInfo())
    println()

    print("Тип кабеля (с оплеткой): ")
    val braidedType = readLine()!!

    print("Количество жил: ")
    val braidedCoreCount = readLine()!!.toInt()

    print("Диаметр: ")
    val braidedDiameter = readLine()!!.toDouble()

    print("Наличие оплетки (Да/Нет): ")
    val hasBraid = readLine()!!.trim().equals("да", ignoreCase = true)

    val braidedCable = BraidedCable(braidedType, braidedCoreCount, braidedDiameter, hasBraid)
    println(braidedCable.getInfo())
}
