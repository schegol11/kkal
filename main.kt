class Product(val calories: Double, val weight: Double)
{
    fun getInfo(): String
    {
        return "Калорийность 100 г: ${calories} ккал, Вес продукта: ${weight} г"
    }

    fun totalCalories(): Double
    {
        return (calories / 100.0) * weight
    }
}

fun main()
{
    print("Калории: ")
    val calories = readLine()!!.toDouble()
    
    print("Вес: ")
    val weight = readLine()!!.toDouble()
    
    val product = Product(calories, weight)

    println(product.getInfo())
    println("Общая калорийность: ${product.totalCalories()} ккал")
}
