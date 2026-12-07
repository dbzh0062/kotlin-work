// Task 7.7.1: statistics functions
fun median(list:List<Float>): Float{
    require(list.size > 0) { "List must not be empty" }
    val sortedList = list.sorted()
    if (sortedList.size % 2 == 0){
        val first_element = sortedList[(sortedList.size/2) - 1]
        val second_element = sortedList[sortedList.size/2]
        return (first_element + second_element) / 2
    }
    else{
        return sortedList[(sortedList.size/2).toInt()]
    }

}

fun displayStats(list:List<Float>){

    var total = 0f
    for (num in list){
        total = total + num
    }
    val mean = total / (list.size)

    val median = median(list)

    println("Minimum: ${list[0]}")
    println("Maximum: ${list[list.size-1]}")
    println("Mean: $mean")
    println("Median: $median")

}