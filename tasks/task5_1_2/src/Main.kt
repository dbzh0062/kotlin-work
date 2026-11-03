// Task 5.1.2: main program
fun main(args: Array<String>)
{
    if(args.size < 1)
    {
        println("The number of arguments must be 1")
    }
    else
    {
        rollDie(args[0].toInt())
    }
}